<script lang="ts" setup>
import {ref} from 'vue'
import type {FormInstance, FormRules} from 'element-plus'
import type {IPassword, User} from "@/type/user/userType.ts";
import {editUser, getUserInfo, updatePwdFunc} from "@/api/user/user.ts";
import {messageAlert, messageTip} from "@/utils/message.ts";
import {useTokenStore} from "@/store/userStore.ts";
import {cloneDeep} from "lodash";

// ========================我的资料======================
const activeName = ref('myInfo')
// 使用Pick挑选少数字段
type validatableUserFields = Pick<User, 'loginAct' | 'name' | 'phone' | 'email'>;
const myInfoForm = ref<Partial<validatableUserFields>>({})
const ruleFormRef = ref<FormInstance>()
const router = useRouter()

const rule = ref<FormRules<validatableUserFields>>({
  loginAct: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
    {min: 3, max: 10, message: '长度在 3 到 10 个字符', trigger: 'blur'}
  ],
  name: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
    {min: 2, max: 10, message: '长度在 2 到 10 个字符', trigger: 'blur'}
  ],
  phone: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
    {pattern: /^(?:(?:\+|00)86)?1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur'}
  ],
  email: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
    {pattern: /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/, message: '请输入正确的邮箱地址', trigger: 'blur'}
  ]
})
// 脏状态检查 用于监听表单是否被修改
const isDirty = ref<boolean>(false)
// 我的资料 副本
const initialContent = ref()
// 首次加载时候让isDirty为false
let isFirstLoad = true;
/**
 * 获取用户信息
 */
const fetchUserInfo = async () => {
  const res = await getUserInfo();
  if (res.code == 200) {
    myInfoForm.value = res.data
  }
}
/**
 * 更新信息-表单提交
 */
const submit = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  await formEl.validate(async (valid, fields) => {
    if (valid) {
      if (!isDirty.value) {
        messageAlert('内容未作任何修改', "温馨提示")
        return
      }
      const res = await editUser(myInfoForm.value)
      if (res.code == 200) {
        messageTip("已更新", "success")
        initialContent.value = cloneDeep(myInfoForm.value)
        isDirty.value = false
      } else if (res.code == 201) {
        messageTip(res.msg, "warning")
        useTokenStore().removeToken()
        // 重新登录前清除token 防止免登录
        await router.replace({path: '/'})
      }
    } else {
      console.log('error submit!', fields)
    }
  })
}
/*
监听表单数据变化
 1. isEqual 函数是 Lodash 提供的一个用于深度比较两个值是否相等的函数。
 它可以递归地比较对象的属性和值，确保它们完全相同，包括嵌套对象和数组的比较。
 2. JSON.stringify可以深度比较
*/
watch(() => myInfoForm.value, (newValue) => {
  if (isFirstLoad) {
    isFirstLoad = false;
    return;
  }
  isDirty.value = JSON.stringify(newValue) !== JSON.stringify(initialContent.value)
}, {deep: true})

// ========================修改密码======================

const pwdFormRef = ref<FormInstance>()
const pwdForm = ref<IPassword>({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})
/**
 * 表单规则
 */
const pwdRule = ref<FormRules<IPassword>>({
  oldPassword: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
    {min: 4, max: 10, message: '', trigger: 'blur'},
    {
      pattern: /^(?=.*[0-9])(?=.*[a-zA-Z])[0-9a-zA-Z]+$/,
      message: '密码由数字和字母组成,长度在 4 到 10 个字符',
      trigger: 'blur'
    }
  ],
  newPassword: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
    {min: 4, max: 10, message: '长度在 4 到 10 个字符', trigger: 'blur'},
    {
      pattern: /^(?=.*[0-9])(?=.*[a-zA-Z])[0-9a-zA-Z]+$/,
      message: '密码由数字和字母组成,长度在 4 到 10 个字符',
      trigger: 'blur'
    }
  ],
  confirmPassword: []
})
/**
 * 重置表单
 */
const resetForm = () => {
  pwdFormRef.value?.resetFields()
}
/**
 * 更新密码
 */
const updatePwd = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  await formEl.validate(async (valid, fields) => {
    if (valid) {
      const res = await updatePwdFunc(pwdForm.value)
      if (res.code == 200) {
        messageTip("已更新密码，需要重新登录", "warning")
        useTokenStore().removeToken()
        // 重新登录前清除token 防止免登录
        await router.replace({path: '/'})
        return
      }
      messageTip(res.msg, "danger")
    } else {
      console.log('error submit!', fields)
    }
  })
}
onMounted(() => {
  fetchUserInfo()
})
</script>
<template>
  <div class="profile-container">
    <!-- 我的资料 -->
    <el-tabs
        v-model="activeName"
        class="custom-tabs"
        stretch
    >
      <!-- 个人信息 -->
      <el-tab-pane label="我的资料" name="myInfo">
        <div class="form-card">
          <el-form
              :model="myInfoForm"
              :rules="rule"
              size="large"
              ref="ruleFormRef"
              label-width="120px"
              v-if="myInfoForm"
          >
            <el-form-item label="账号" prop="loginAct">
              <el-input
                  v-model="myInfoForm.loginAct"
                  placeholder="请输入您的账号"
                  clearable
              />
            </el-form-item>

            <el-form-item label="姓名" prop="name">
              <el-input
                  v-model="myInfoForm.name"
                  placeholder="请输入您的姓名"
                  clearable
              />
            </el-form-item>

            <el-form-item label="手机号码" prop="phone">
              <el-input
                  v-model="myInfoForm.phone"
                  placeholder="请输入您的手机号"
                  clearable
              />
            </el-form-item>

            <el-form-item label="电子邮箱" prop="email">
              <el-input
                  v-model="myInfoForm.email"
                  placeholder="请输入您的邮箱"
                  clearable
              />
            </el-form-item>

            <div class="form-actions">
              <el-button
                  type="primary"
                  size="large"
                  @click="submit(ruleFormRef)"
              >
                <i class="el-icon-upload"></i>
                更新资料
              </el-button>
            </div>
          </el-form>
          <div v-else class="empty-state">
            <el-empty description="无法加载数据"></el-empty>
          </div>
        </div>
      </el-tab-pane>

      <!-- 修改密码 -->
      <el-tab-pane label="修改密码" name="password">
        <div class="form-card">
          <el-form
              size="large"
              :model="pwdForm"
              ref="pwdFormRef"
              :rules="pwdRule"
              label-width="120px"
          >
            <el-form-item label="旧密码" prop="oldPassword">
              <el-input
                  v-model="pwdForm.oldPassword"
                  placeholder="请输入旧密码"
                  show-password
                  clearable
              />
            </el-form-item>

            <el-form-item label="新密码" prop="newPassword">
              <el-input
                  v-model="pwdForm.newPassword"
                  placeholder="请输入新密码"
                  show-password
                  clearable
              />
            </el-form-item>

            <el-form-item label="确认密码" prop="confirmPassword">
              <el-input
                  v-model="pwdForm.confirmPassword"
                  placeholder="请再次输入新密码"
                  show-password
                  clearable
              />
            </el-form-item>

            <div class="form-actions">
              <el-button
                  type="primary"
                  size="large"
                  @click="updatePwd(pwdFormRef)"
              >
                <i class="el-icon-refresh"></i>
                更新密码
              </el-button>

              <el-button
                  type="info"
                  size="large"
                  @click="resetForm"
                  plain
              >
                <i class="el-icon-delete"></i>
                重置表单
              </el-button>
            </div>
          </el-form>
        </div>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<style scoped>
.profile-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}

.custom-tabs {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.form-card {
  padding: 30px;
}

.el-form-item {
  margin-bottom: 22px;
}

.form-actions {
  margin-top: 40px;
  text-align: center;
}

.el-button {
  margin: 0 10px;
  padding: 12px 24px;
}

.empty-state {
  padding: 50px 0;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .profile-container {
    padding: 10px;
  }

  .form-card {
    padding: 20px 15px;
  }

  .el-form-item {
    margin-bottom: 18px;
  }
}
</style>
