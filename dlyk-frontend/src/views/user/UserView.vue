<script setup lang="ts">
import {onMounted} from "vue";
import {addUser, batchDeleteUser, deleteUser, editUser, getUserById, getUserList} from "@/api/user/user.ts";
import router from "@/router";
import type {FormInstance, FormRules} from "element-plus";
import type {User} from "@/type/user/userType.ts";
import {messageConfirm, messageTip} from "@/utils/message.ts";
import {Check, Close, Delete, Edit, Plus, View} from "@element-plus/icons-vue";
import type {Pagination} from "@/type/pageType.ts";
// 用户列表表格
const tableData = ref<Partial<User[]>>([])
// 分页参数模型
const pagination = ref<Pagination>({
  page: 1,
  pageSize: 10,
  total: 0
})
// 表单引用对象
const userFormRef = ref<FormInstance>()
// 增删改查对话框
const dialogVisible = ref(false)
// 用户表单模型
const userForm = ref<Partial<User>>({
  id: 0,
  name: '',
  loginAct: '',
  loginPwd: '',
  phone: '',
  email: '',
  accountNoExpired: 1,
  credentialsNoExpired: 1,
  accountNoLocked: 1,
  accountEnabled: 1,
})
// 表单校验规则
const userRules = ref<FormRules<User>>({
  name: [
    {required: true, message: '请输入姓名', trigger: 'blur'},
    {pattern: /^[\u4E00-\u9FA5]{1,5}$/, message: '仅支持中文', trigger: 'blur'}
  ],
  loginAct: [
    {required: true, message: '请输入账号', trigger: 'blur'},
  ],
  loginPwd: [
    {required: true, message: '请输入密码', trigger: 'blur'},
    {min: 6, max: 16, message: '密码长度在 6 到 16位', trigger: 'blur'}
  ],
  phone: [
    {required: true, message: '请输入手机', trigger: 'blur'},
    {pattern: /^1[3456789]\d{9}$/, message: '手机格式不正确', trigger: 'blur'}
  ],
  email: [
    {required: true, message: '请输入邮箱', trigger: 'blur'},
    {pattern: /^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\.[a-zA-Z0-9_-]+)+$/, message: '邮箱格式不正确', trigger: 'blur'}
  ],
  accountNoExpired: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
  ],
  credentialsNoExpired: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
  ],
  accountNoLocked: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
  ],
  accountEnabled: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
  ]
})
// 用于表单的Selector选择器模型
const selectOptions = ref([
  {
    label: '否',
    value: 1
  },
  {
    label: '是',
    value: 0
  }
])
// 账号是否启用-下拉选择器
const ACCOUNT_STATUS_OPTIONS = ref([
  {
    label: '是',
    value: 1
  },
  {
    label: '否',
    value: 0
  }
])
// 接收reload函数 新增用户成功后刷新页面
const reload = inject<Function>('reload');
const userIds = ref<number[]>([])
/**
 * 获取用户列表
 * @param page
 * @param pageSize
 */
const fetchData = async (page: number, pageSize?: number) => {
  const response = await getUserList(page, pageSize);
  tableData.value = response.data.records || []
  pagination.value = {
    page: response.data.currentPage || page,
    pageSize: response.data.pageSize || pageSize,
    total: response.data.total || 0
  }
}
/**
 * 分页查询 分页函数(current这个参数是ele-plus组件传过来，就是传的当前页)
 * @param page
 */
const handlePageChange = (page: number) => {
  fetchData(page)
}
/**
 * 用户详情
 * @param id
 */
const detail = (id: number) => {
  router.push('/dashboard/user/' + id)
}
/**
 * 跳转到新增用户表单页面
 */
const handleAdd = (userFormRef: FormInstance | undefined) => {
  nextTick(() => {
    /*
     Element UI/Element Plus 中，resetFields()
     是表单组件提供的一个内置方法，用于重置表单字段为初始值
     */
    userFormRef?.resetFields();
  })
  dialogVisible.value = true
}
/**
 * 跳转到编辑用户表单页面
 * @param id
 * @param userFormRef
 */
const handleEdit = async (id: number, userFormRef: FormInstance | undefined) => {
  // 清空校验状态
  userFormRef?.clearValidate()
  dialogVisible.value = true
  const resp = await getUserById(id);
  userForm.value = resp.data
}
/**
 * 新增用户 或者 编辑用户
 */
const submitUserForm = async (userFormRef: FormInstance | undefined) => {
  if (!userFormRef) return

  await userFormRef.validate(async (valid: boolean, fields: any) => {
    // 表单校验通过则处理业务逻辑
    if (valid) {
      // resp已经是后端的响应了 code、data、msg
      if (userForm.value.id ?? 0 > 0) {
        const resp = await editUser(userForm.value)
        if (resp.code == 200) {
          messageTip(resp.data, "success")
        }
      } else {
        const resp = await addUser(userForm.value);
        if (resp.code == 200) {
          messageTip(resp.data, "success")
        }
      }
      // 路由页面刷新
      reload?.()
      dialogVisible.value = false
    } else {
      console.log('表单校验失败', fields)
    }
  })
}
/**
 * 删除用户
 * @param id
 */
const handleDel = async (id: number) => {
  const userToDelete = tableData.value.find(user => user!.id == id);
  if (!userToDelete || !userToDelete.id || !userToDelete.name) {
    messageTip('未找到该用户', 'error')
    return
  }
  // 消息弹出html代码
  const htmlContent = `
    <div style="line-height: 1.6;">
      <p style="margin-bottom: 10px; font-weight: bold; font-size: 19px; text-align: center">确定删除用户 <span style="color: #f56c6c;">${userToDelete.name}</span> 吗？</p>
      <p style="color: #999; font-size: 19px;">⚠️ 删除后将无法恢复，请谨慎操作！</p>
    </div>
  `
  // await messageConfirm(`确定删除用户${userToDelete.name}`,"warning",'删除成功','取消删除')
  messageConfirm(htmlContent).then(async () => {
    const resp = await deleteUser(id)
    if (resp.code == 200) {
      messageTip(resp.data, "success")
    } else {
      messageTip("删除失败", "error")
    }
    reload?.()
  }).catch(() => { //用户点击“取消”按钮就会触发catch函数
    messageTip("取消删除", "warning");
  })
}
/**
 * 批量删除用户
 */
const handleBatchDel = async () => {
  if (userIds.value.length <= 0) {
    messageTip('请选择要删除的用户', "warning")
    return
  }
  const resp = await batchDeleteUser(userIds.value);
  if (resp.code == 200) {
    console.log('code', resp.code)
    messageTip('批量删除成功', "success")
  } else {
    messageTip(resp.msg, "error")
  }
  // 从当前页面重新获取数据 用户体验良好
  await fetchData(pagination.value.page)
}
/**
 * 用户列表表格多选
 * @param selection
 */
const handleSelectionChange = (selection: any[]) => {
  userIds.value = []
  selection.forEach(data => {
    userIds.value.push(data.id)
  })
  // alert(userIds.value)

}
onMounted(async () => {
  await fetchData(1, 10)
})
</script>
<template>
  <!-- 按钮 -->
  <div class="user-list-container">
    <div class="action-buttons">
      <el-button type="primary" @click="handleAdd(userFormRef)" size="large" class="action-btn">
        <el-icon>
          <Plus/>
        </el-icon>
        添加用户
      </el-button>
      <el-button type="danger" @click="handleBatchDel" size="large" class="action-btn">
        <el-icon>
          <Delete/>
        </el-icon>
        批量删除
      </el-button>
    </div>

    <!--用户列表 表格-->
    <el-card class="table-card">
      <el-table :data="tableData" stripe style="width: 100%"
                @selection-change="handleSelectionChange" size="small"
                class="custom-table">
        <el-table-column type="selection" width="55" align="center"/>
        <el-table-column type="index" label="序号" width="60" align="center"/>
        <el-table-column prop="loginAct" label="账号"/>
        <el-table-column prop="name" label="姓名" show-overflow-tooltip />
        <el-table-column prop="accountEnabled" label="账号状态" show-overflow-tooltip>
          <template #default="{ row }">
            <el-tag
                :type="row.accountEnabled == '1' ? 'primary' : 'danger'"
                class="status-tag"
            >
              {{ row.accountEnabled == '1' ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="phone" label="手机" show-overflow-tooltip />
        <el-table-column prop="email" label="邮箱" show-overflow-tooltip/>
        <el-table-column prop="createTime" label="创建时间" show-overflow-tooltip />
        <el-table-column prop="operation" label="操作" width="220" >
          <template #default="scope">
            <el-button link type="primary" size="default" @click="detail(scope.row.id)" class="table-action-btn">
              <el-icon>
                <View/>
              </el-icon>
              详情
            </el-button>
            <el-button link type="warning" size="default" @click="handleEdit(scope.row.id,userFormRef)"
                       class="table-action-btn">
              <el-icon>
                <Edit/>
              </el-icon>
              修改
            </el-button>
            <el-button link type="danger" size="default" @click="handleDel(scope.row.id)" class="table-action-btn">
              <el-icon>
                <Delete/>
              </el-icon>
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!--  用户分页  -->
    <div class="pagination-container">
      <el-pagination
          class="custom-pagination"
          background
          size="large"
          layout="prev, pager, next, jumper, total"
          :total="pagination.total"
          :page-size="pagination.pageSize"
          :current-page="pagination.page"
          @prev-click="handlePageChange"
          @next-click="handlePageChange"
          @current-change="handlePageChange"/>
    </div>
  </div>

  <!--
  新增或编辑用户-可拖拽对话框
  (userForm.id ?? 0) > 0 空值合并运算符提供默认值，因为Id是Partial可选的 万一没有Id 是无法进行比较的;
  userForm.id>0说明要编辑当前Id的用户，所以是“编辑用户”
  -->
  <el-dialog v-model="dialogVisible"
             :title="(userForm.id ?? 0) > 0 ? '编辑用户' : '新增用户'"
             width="55%"
             center
             draggable
             class="custom-dialog">
    <!--  新增用户表单  -->
    <el-form ref="userFormRef"
             :model="userForm"
             :rules="userRules"
             label-width="110px"
             size="large"
             label-position="left"
    >
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="姓名" prop="name">
            <el-input v-model="userForm.name" placeholder="请输入姓名"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="账号" prop="loginAct">
            <el-input v-model="userForm.loginAct" placeholder="请输入账号"/>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12" v-show="(userForm.id??0)==0">
          <el-form-item label="密码" prop="loginPwd">
            <el-input v-model="userForm.loginPwd" type="password" placeholder="请输入密码" show-password/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="手机" prop="phone">
            <el-input v-model="userForm.phone" placeholder="请输入手机号"/>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="userForm.email" placeholder="请输入邮箱"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="账号是否锁定" prop="accountNoLocked">
            <el-select v-model="userForm.accountNoLocked" placeholder="请选择" style="width: 100%">
              <el-option
                  v-for="item in selectOptions"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="账号是否过期" prop="accountNoExpired">
            <el-select v-model="userForm.accountNoExpired" placeholder="请选择" style="width: 100%">
              <el-option
                  v-for="item in selectOptions"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="密码是否过期" prop="credentialsNoExpired">
            <el-select v-model="userForm.credentialsNoExpired" placeholder="请选择" style="width: 100%">
              <el-option
                  v-for="item in selectOptions"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <el-form-item label="账号是否启用" prop="accountEnabled">
        <el-select v-model="userForm.accountEnabled" placeholder="请选择" style="width: 100%">
          <el-option
              v-for="item in ACCOUNT_STATUS_OPTIONS"
              :key="item.value"
              :label="item.label"
              :value="item.value"
          />
        </el-select>
      </el-form-item>
    </el-form>

    <!--  提交 取消按钮  -->
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="submitUserForm(userFormRef)" type="primary" size="large" class="submit-btn">
          <el-icon>
            <Check/>
          </el-icon>
          提交
        </el-button>
        <el-button type="info" @click="dialogVisible = false" size="large" class="cancel-btn">
          <el-icon>
            <Close/>
          </el-icon>
          取消
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<style scoped lang="scss">
.user-list-container {
  padding: 20px;
  background-color: #f5f7fa;
  min-height: calc(100vh - 60px);

}

.action-buttons {
  margin-bottom: 20px;
  display: flex;
  gap: 12px;

  .action-btn {
    padding: 12px 20px;
    font-weight: 500;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);

    .el-icon {
      margin-right: 6px;
    }
  }
}

.table-card {
  border-radius: 6px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);

  :deep(.el-card__body) {
    padding: 0;
  }
}

.custom-table {
  font-size: 14px;

  :deep(.el-table__header) {
    th {
      background-color: #f8fafc;
      color: #333;
      font-weight: 500;
      padding: 8px 0;
    }
  }

  :deep(.el-table__cell) {
    padding: 10px 0;
  }

  .table-action-btn {
    display: inline-flex;
    align-items: center;
    margin: 0 2px;
    padding: 4px 6px;
    border-radius: 4px;

    .el-icon {
      margin-right: 4px;
      font-size: 16px;
    }

    &:hover {
      background-color: rgba(64, 158, 255, 0.1);
    }
  }
}

.pagination-container {
  display: flex;
  justify-content: center;
  margin-top: 24px;
}

.custom-pagination {
  :deep(.number),
  :deep(.btn-prev),
  :deep(.btn-next) {
    font-size: 16px;
    min-width: 36px;
    height: 36px;
    line-height: 36px;
    border-radius: 6px;
    margin: 0 4px;
  }

  :deep(.el-pagination__jump) {
    margin-left: 12px;
  }
}

.custom-dialog {
  border-radius: 12px;

  :deep(.el-dialog__header) {
    border-bottom: 1px solid #eee;
    margin-right: 0;
    padding: 16px 20px;

    .el-dialog__title {
      font-size: 18px;
      font-weight: 600;
      color: #333;
    }
  }

  :deep(.el-dialog__body) {
    padding: 20px 30px;
  }

  .el-form-item {
    margin-bottom: 18px;
  }

  .el-input, .el-select {
    :deep(.el-input__inner) {
      border-radius: 6px;
      height: 40px;
      line-height: 40px;
    }
  }

  .dialog-footer {
    display: flex;
    justify-content: center;
    gap: 20px;
    padding-top: 20px;
    border-top: 1px solid #eee;

    .el-button {
      padding: 10px 24px;
      border-radius: 6px;
      font-weight: 500;

      .el-icon {
        margin-right: 3px;
      }
    }

    .submit-btn {
      background-color: #409eff;
      border-color: #409eff;

      &:hover {
        background-color: #66b1ff;
        border-color: #66b1ff;
      }
    }

    .cancel-btn {
      background-color: #f4f4f5;
      border-color: #f4f4f5;
      color: #909399;

      &:hover {
        background-color: #e9e9eb;
        border-color: #e9e9eb;
      }
    }
  }
}
</style>
