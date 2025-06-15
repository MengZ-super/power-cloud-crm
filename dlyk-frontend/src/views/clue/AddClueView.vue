<script lang="ts" setup>
import {reactive, ref} from 'vue'
import {useRouter} from 'vue-router'
import {type FormInstance, type FormRules} from 'element-plus'
import type {Clue} from "@/type/clue/clueType.ts";
import {addClue, getDicValueByTypeCode, getProductOps, phoneExist} from "@/api/clue/clue.ts";
import {getActivityNameOps} from "@/api/actvity/activity.ts";
import {getUserInfo} from "@/api/user/user.ts";
import {messageTip} from "@/utils/message.ts";

// ==================== 1. 类型定义 ====================

// 路由对象
const router = useRouter()
// 表单引用
const clueAddFormRef = ref<FormInstance>()

// ==================== 2. 状态管理 ====================

// 录入线索表单
const clueAddForm = reactive<Clue>({})
// 下拉选项数据
const createOptions = () => ref([
  {
    id: 0,
    typeValue: ''
  }
])
// 字典下拉选项对应数据库表t_dic_type
const dicOptions = reactive({
  needLoad: createOptions(),
  appellation: createOptions(),
  product: createOptions(),
  intentionState: createOptions(),
  clueState: createOptions(),
  source: createOptions(),
})
// 负责人
const owner = ref({id: 0, name: ''})
// 活动列表下拉选择器
const activityOptions = ref([
  {id: 0, name: ""}
])
// 意向产品下拉选择器
const productOptions = ref([{id: 0, name: ''}])
/**
 * 自定义手机号验证规则
 * @param rule 校验规则
 * @param value 校验的值
 * @param callback 回调函数
 */
const checkPhone = async (rule: any, value: string, callback: any) => {
  console.log(rule)
  if (!value) {
    return callback(new Error('请输入手机号'))
  }
  const resp = await phoneExist(value);
  // 发送请求查询手机号是否存在
  resp.code === 200 ? callback() : callback(new Error(resp.msg))
}
/**
 * 下次联系时间-日期时间选择器 禁掉过去的时间
 * @param time
 */
const disabledDate = (time: Date) => {
  const today = new Date();
  today.setHours(0, 0, 0, 0);
  return time.getTime() < today.getTime()
}
// 表单验证规则
const clueRules = ref<FormRules<Clue>>({
  phone: [
    {required: true, message: '请输入手机号码', trigger: 'blur'},
    {pattern: /^1[3-9]\d{9}$/, message: '手机号码格式有误', trigger: 'blur'},
    {validator: checkPhone as any, trigger: 'blur'}
  ],
  fullName: [
    {min: 2, message: '姓名至少2个汉字', trigger: 'blur'},
    {pattern: /^[\u4e00-\u9fa5]{0,}$/, message: '姓名必须为中文汉字', trigger: 'blur'},
  ],
  qq: [
    {min: 5, message: 'QQ号至少为5位', trigger: 'blur'},
    {pattern: /^\d+$/, message: 'QQ号码必须为数字', trigger: 'blur'},
  ],
  email: [
    {pattern: /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/, message: '邮箱格式有误', trigger: 'blur'},
  ],
  age: [
    {pattern: /^\d+$/, message: '年龄必须为数字', trigger: 'blur'},
  ],
  yearIncome: [
    {pattern: /^[0-9]+(\.[0-9]{2})?$/, message: '年收入必须是整数或者两位小数', trigger: 'blur'}
  ],
  description: [
    {min: 5, max: 255, message: '线索描述长度为5-255个字符', trigger: 'blur'},
  ],
})

// ==================== 3. 业务逻辑 ====================

/**
 * 重置表单
 */
const resetForm = (clueAddFormRef: FormInstance | undefined) => {
  if (!clueAddFormRef) return
  clueAddFormRef.resetFields()
}
/**
 * 返回上一页
 */
const goBack = () => {
  router.back()
}
/**
 * 加载下拉选择器数据
 * @param typeCode
 */
const loadDicValue = async (typeCode: string) => {
  const resp = await getDicValueByTypeCode(typeCode);
  if (resp.code != 200) {
    return
  }
  if (typeCode == 'appellation') {
    dicOptions.appellation = resp.data
  }
  if (typeCode == 'needLoan') {
    dicOptions.needLoad = resp.data
  }
  if (typeCode == 'intentionState') {
    dicOptions.intentionState = resp.data
  }
  if (typeCode == 'clueState') {
    dicOptions.clueState = resp.data
  }
  if (typeCode == 'source') {
    dicOptions.source = resp.data
  }
  if (typeCode == 'product') {
    dicOptions.product = resp.data
  }
}
/**
 * 加载负责人列表
 */
const loadOwner = async () => {
  const resp = await getUserInfo()
  owner.value = resp.data
}
/**
 * 加载活动列表
 */
const loadActivity = async () => {
  const resp = await getActivityNameOps();
  activityOptions.value = resp.data
}
/**
 * 加载意向产品数据
 */
const loadProduct = async () => {
  const res = await getProductOps();
  productOptions.value = res.data
}
/**
 * 表单提交
 */
const submitClueForm = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  await formEl?.validate(async (valid: boolean) => {
    if (valid) {
      const resp = await addClue(clueAddForm);
      if (resp.code == 200) {
        messageTip('添加成功', 'success')
        resetForm(formEl)
      } else {
        messageTip(resp.msg, 'error')
      }
    }
  })
}
onMounted(() => {
  loadDicValue('appellation')
  loadDicValue('needLoan')
  loadDicValue('intentionState')
  loadDicValue('clueState')
  loadDicValue('source')
  loadDicValue('product')
  loadOwner()
  loadActivity()
  loadProduct()
})
</script>
<template>
  <div class="form-container">
    <el-page-header @back="goBack" title="返回" class="page-header">
      <template #content>
        <span class="text-large font-600 mr-3">录入线索</span>
      </template>
    </el-page-header>

    <el-card shadow="never" class="form-card">
      <el-form
          ref="clueAddFormRef"
          :model="clueAddForm"
          :rules="clueRules"
          label-width="120px"
          label-position="right"
          status-icon
      >
        <!-- 基本信息 -->
        <el-divider content-position="left"><span class="section-title">基本信息</span></el-divider>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="姓名" prop="fullName" class="form-item">
              <el-input
                  v-model="clueAddForm.fullName"
                  placeholder="请输入姓名"
                  clearable
                  class="input-with-shadow"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="线索负责人" prop="owner" class="form-item">
              <!--              <el-select-->
              <!--                  v-model="clueAddForm.ownerId"-->
              <!--                  class="input-with-shadow"-->
              <!--                  placeholder="请选择负责人"-->
              <!--                  disabled-->
              <!--              >-->
              <!--                <el-option-->
              <!--                    v-for="item in ownerOptions"-->
              <!--                    :key="item.id"-->
              <!--                    :label="item.name"-->
              <!--                    :value="item.id"-->
              <!--                />-->
              <!--              </el-select>-->
              <el-tag size="large">{{ owner.name }}</el-tag>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="年龄" prop="age" class="form-item">
              <el-input
                  v-model="clueAddForm.age"
                  placeholder="请输入年龄"
                  clearable
                  class="input-with-shadow"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="称呼" prop="appellation" class="form-item">
              <el-select
                  v-model="clueAddForm.appellation"
                  placeholder="请选择称呼"
                  class="input-with-shadow"
              >
                <el-option
                    v-for="item in dicOptions.appellation"
                    :key="item.id"
                    :label="item.typeValue"
                    :value="item.id"
                >
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="所属活动" prop="activityId" class="form-item">
              <el-select
                  v-model="clueAddForm.activityId"
                  placeholder="请选择所属活动"
                  style="width: 100%"
                  clearable>
                <el-option
                    v-for="item in activityOptions"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"/>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 工作信息 -->
        <el-divider content-position="left"><span class="section-title">工作信息</span></el-divider>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="职业" class="form-item" prop="job">
              <el-input
                  v-model="clueAddForm.job"
                  placeholder="请输入职业"
                  clearable
                  class="input-with-shadow"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="年收入" prop="yearIncome" class="form-item">
              <el-input
                  v-model="clueAddForm.yearIncome"
                  placeholder="请输入年收入"
                  clearable
                  class="input-with-shadow"
              >
                <template #append>万元</template>
              </el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 联系方式 -->
        <el-divider content-position="left"><span class="section-title">联系方式</span></el-divider>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="手机号" prop="phone" class="form-item">
              <el-input
                  v-model="clueAddForm.phone"
                  placeholder="请输入手机号"
                  clearable
                  class="input-with-shadow"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="微信" class="form-item" prop="weixin">
              <el-input
                  v-model="clueAddForm.weixin"
                  placeholder="请输入微信"
                  clearable
                  class="input-with-shadow"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="QQ" prop="qq" class="form-item">
              <el-input
                  v-model="clueAddForm.qq"
                  placeholder="请输入QQ号"
                  clearable
                  class="input-with-shadow"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="邮箱" prop="email" class="form-item">
              <el-input
                  v-model="clueAddForm.email"
                  placeholder="请输入邮箱"
                  clearable
                  class="input-with-shadow"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 地址信息 -->
        <el-divider content-position="left"><span class="section-title">地址信息</span></el-divider>
        <el-row :gutter="20">
          <el-col :span="16">
            <el-form-item label="详细地址" prop="address" class="form-item">
              <el-input
                  v-model="clueAddForm.address"
                  placeholder="请输入详细地址"
                  clearable
                  class="input-with-shadow"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 市场信息 -->
        <el-divider content-position="left"><span class="section-title">市场信息</span></el-divider>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="意向产品" prop="intentionProduct">
              <el-select
                  v-model="clueAddForm.intentionProduct"
                  placeholder="请选择意向产品"
                  style="width: 100%"
                  clearable>
                <el-option
                    v-for="item in productOptions"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"/>
              </el-select>
            </el-form-item>
            <el-form-item label="贷款意向" prop="needLoan" class="form-item">
              <el-select
                  v-model="clueAddForm.needLoan"
                  placeholder="请选择是否需要贷款"
                  class="input-with-shadow"
              >
                <el-option
                    v-for="item in dicOptions.needLoad"
                    :key="item.id"
                    :label="item.typeValue"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="意向状态" prop="intentionState" class="form-item">
              <el-select
                  v-model="clueAddForm.intentionState"
                  placeholder="请选择意向状态"
                  class="input-with-shadow"
              >
                <el-option
                    v-for="item in dicOptions.intentionState"
                    :key="item.id"
                    :label="item.typeValue"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="线索状态" prop="state" class="form-item">
              <el-select
                  v-model="clueAddForm.state"
                  placeholder="请选择线索状态"
                  class="input-with-shadow"
              >
                <el-option
                    v-for="item in dicOptions.clueState"
                    :key="item.id"
                    :label="item.typeValue"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="线索来源" prop="source" class="form-item">
              <el-select
                  v-model="clueAddForm.source"
                  placeholder="请选择线索来源"
                  class="input-with-shadow"
              >
                <el-option
                    v-for="item in dicOptions.source"
                    :key="item.id"
                    :label="item.typeValue"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="下次联系时间" prop="nextContactTime" class="form-item">
              <el-date-picker
                  v-model="clueAddForm.nextContactTime"
                  type="datetime"
                  :disabled-date="disabledDate"
                  placeholder="请选择下次联系时间"
                  clearable
                  value-format="YYYY-MM-DD h:m:s"
                  class="form-input-enhanced"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="线索备注" prop="description" class="form-item">
              <el-input
                  v-model="clueAddForm.description"
                  type="textarea"
                  placeholder="请输入备注信息"
                  :rows="4"
                  class="textarea-with-shadow"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item class="form-footer">
          <el-button type="primary" class="submit-btn" @click="submitClueForm(clueAddFormRef)">提交</el-button>
          <el-button class="reset-btn" @click="resetForm(clueAddFormRef)">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<style scoped>
.form-container {
  padding: 20px;
  background-color: #f5f7fa;
  min-height: 100vh;
}

.page-header {
  margin-bottom: 20px;
  padding: 16px;
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
}

.form-card {
  margin-top: 20px;
  border-radius: 8px;
  border: none;
}

.section-title {
  font-size: 16px;
  font-weight: 600;
  color: #409eff;
}

.form-item {
  margin-bottom: 22px;
}

.input-with-shadow {
  box-shadow: 0 0 0 1px #dcdfe6 inset;
  transition: all 0.3s;
}

.input-with-shadow:hover {
  box-shadow: 0 0 0 1px #c0c4cc inset;
}

.input-with-shadow:focus {
  box-shadow: 0 0 0 2px #409eff inset;
}

.textarea-with-shadow {
  box-shadow: 0 0 0 1px #dcdfe6 inset;
  transition: all 0.3s;
}

.textarea-with-shadow:hover {
  box-shadow: 0 0 0 1px #c0c4cc inset;
}

.textarea-with-shadow:focus {
  box-shadow: 0 0 0 2px #409eff inset;
}

.form-footer {
  display: flex !important;
  margin-top: 40px;
  margin-left: 400px;
  justify-content: center !important;
}

.submit-btn {
  padding: 12px 24px;
  font-size: 14px;
  background: linear-gradient(90deg, #409eff, #66b1ff);
  border: none;
  box-shadow: 0 2px 6px rgba(64, 158, 255, 0.3);
  transition: all 0.3s;
}

.submit-btn:hover {
  background: linear-gradient(90deg, #66b1ff, #409eff);
  box-shadow: 0 4px 12px rgba(64, 158, 255, 0.4);
}

.reset-btn {
  padding: 12px 24px;
  font-size: 14px;
  background-color: #fff;
  border: 1px solid #dcdfe6;
  transition: all 0.3s;
}

.reset-btn:hover {
  color: #409eff;
  border-color: #c6e2ff;
  background-color: #ecf5ff;
}

.el-divider--horizontal {
  margin: 24px 0;
  border-top: 1px solid #409eff;
}

.el-divider__text {
  color: #409eff;
  font-size: 16px;
  font-weight: 500;
  padding: 0 16px;
  background-color: #fff;
}
</style>