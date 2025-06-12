<script setup lang="ts">

import {addRole, deleteRole, getRoleById, getRoleList, updateRole} from "@/api/role/role.ts";
import type {Role} from "@/type/role/roleType.ts";
import type {FormInstance, FormRules} from "element-plus";
import {getPermissionTree} from "@/api/permission/permission.ts";
import {messageConfirm, messageTip} from "@/utils/message.ts";
import type {ElTree} from 'element-plus';


// 分页数据
const pagination = reactive({
  page: 1,
  pageSize: 10,
  total: 0
})
// 表格数据
const tableData = ref<Role[]>([])
const dialogVisible = ref(false)
// 表单数据
let roleForm = ref({
  id: 0,
  roleName: '',
  role: '',
  description: ''
})
// 表单引用
const ruleFormRef = ref<FormInstance>()
// 表单校验规则
const rules = ref<FormRules<Role>>({
  roleName: [
    {
      required: true,
      message: '请输入角色名称',
      trigger: 'blur'
    }
  ],
  role: [
    {
      required: true,
      message: '请输入角色标识',
      trigger: 'blur'
    }
  ],
  description: [
    {
      required: false,
      message: '请输入角色描述',
      trigger: 'blur',
    },
    {
      min: 3,
      max: 255,
      message: '角色描述长度为3-255个字符',
      trigger: 'blur'
    }
  ]
})
// 权限树数据
const permissionTree = ref([])
// 权限Id数组
const selectedPermissionIds = ref<number[]>([])
let addRoleData = ref<Role>({
  id: 0,
  roleName: '',
  role: '',
  description: '',
  permissionIds: [],
})
// 获取树实例
const treeRef = ref<InstanceType<typeof ElTree>>();
// 权限树是否展开
const isExpand = ref(false)
const reload = inject<Function>('reload');


/**
 * 获取表格数据
 */
const fetchTableData = async (page: number) => {
  const res = await getRoleList(page, pagination.pageSize)
  if (res.code == 200) {
    tableData.value = res.data.records
    pagination.total = res.data.total
  }
}
/**
 * 获取权限树
 */
const fetchPermissionTree = async () => {
  const res = await getPermissionTree()
  if (res.code == 200) {
    permissionTree.value = res.data
  }
}
/**
 * 分页切换
 */
const handlePageChange = (page: number) => {
  fetchTableData(page)
}
/**
 * 新增角色对话框
 */
const handleAdd = () => {
  // 默认不展开
  isExpand.value = false
  // 清空存储的权限Id
  selectedPermissionIds.value = []
  roleForm.value = {
    id: 0,
    roleName: '',
    role: '',
    description: ''
  }
  ruleFormRef.value?.resetFields()
  // 清空“角色添加”的数据
  addRoleData.value = {
    id: 0,
    roleName: '',
    role: '',
    description: '',
    permissionIds: []
  }
  dialogVisible.value = true
}
/**
 * 编辑对话框
 */
const handleEdit = async (id: number) => {
  const res = await getRoleById(id)
  roleForm.value = res.data
  dialogVisible.value = true
}
/**
 * 新增角色请求
 */
const addOrUpdate = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  await formEl.validate(async (valid, fields) => {
    if (valid) {
      // 修改角色
      if (roleForm.value.id > 0) {
        await update();
        return
      }
      // 新增角色
      await add()
    } else {
      console.log('error submit!', fields)
    }
  })

}

const add = async () => {
  addRoleData.value = {
    id: 0,
    roleName: roleForm.value.roleName,
    role: roleForm.value.role,
    description: roleForm.value.description,
    permissionIds: selectedPermissionIds.value
  }
  const res = await addRole(addRoleData.value)
  if (res.code == 200) {
    messageTip('添加成功', 'success')
  } else {
    messageTip('添加失败,请询问管理员', 'error')
  }
  dialogVisible.value = false
  reload?.()
}
const update = async () => {
  //   编辑请求
  const res = await updateRole(roleForm.value)
  if (res.code == 200) {
    messageTip('修改成功', 'success')
  } else {
    messageTip('修改失败', 'error')
  }
  dialogVisible.value = false
  reload?.()
}

/**
 * 权限书复选框选中
 * @param currentNode 当前节点
 * @param {checkedKeys} 选中的权限Id
 */
const handleCheck = (currentNode: any, {checkedKeys}: any) => {
  console.log('当前节点', currentNode)
  selectedPermissionIds.value = checkedKeys
  // alert(selectedPermissionIds.value)
}

/**
 * 收起或展开所有
 */
const toggleExpand = () => {
  const tree = treeRef.value;
  if (!tree) return;

  tree.store._getAllNodes().forEach(node => {
    node.expanded = !isExpand.value;
  });
  isExpand.value = !isExpand.value
}
/**
 * 删除角色
 */
const handleDel = async (id:number) => {
  const theRole = await getRoleById(id)
  // 消息弹出html代码
  const htmlContent = `
    <div style="line-height: 1.6;">
      <p style="margin-bottom: 10px; font-weight: bold; font-size: 19px; text-align: center">确定删除角色 <span style="color: #f56c6c;">${theRole.data.roleName || '无法获取'}</span> 吗？</p>
      <p style="color: #999; font-size: 19px;">⚠️ 删除后将无法恢复，请谨慎操作！</p>
    </div>
  `
  messageConfirm(htmlContent).then(async () => {
    const res = await deleteRole(id);
    if (res.code == 200) {
      messageTip('删除成功', 'success')
    } else {
      messageTip('删除失败', 'error')
    }
    // 刷新路由页面
    reload?.()
  }).catch(() => { //用户点击“取消”按钮就会触发catch函数
    messageTip("取消删除", "warning");
  })



}

/**
 * 授权
 */
const handlePermission = (id:number) => {
// todo 2025年6月9日
}

onMounted(() => {
  fetchTableData(pagination.page)
  fetchPermissionTree()

})
</script>

<template>
  <div>
    <div class="header-button">
      <el-button type="primary" size="default" round @click="handleAdd" icon="Plus">添加角色</el-button>
    </div>
    <div class="table-data">
      <el-table :data="tableData" size="large" style="width: 100%">
        <el-table-column type="index" label="#"/>
        <el-table-column prop="roleName" label="角色名称"/>
        <el-table-column prop="role" label="角色标识"/>
        <el-table-column prop="description" label="角色描述"/>
        <el-table-column label="操作">
          <template v-slot="scope">
            <el-button type="primary" plain @click="handlePermission(scope.row.id)">授权</el-button>
            <el-button type="primary" plain @click="handleEdit(scope.row.id)">修改</el-button>
            <el-button type="danger" plain @click="handleDel(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="pagination-customer">
      <el-pagination
          v-if="pagination.total > 10"
          size="large"
          background
          layout="prev, pager, next,jumper"
          @prev-click="handlePageChange"
          @next-click="handlePageChange"
          @current-change="handlePageChange"
          :total="pagination.total"
      />
    </div>
    <div class="dialog">
      <el-dialog
          v-model="dialogVisible"
          :title=" (roleForm.id ?? 0) > 0 ? '编辑角色' : '新增角色'"
          draggable>
        <template #footer>
          <div class="dialog-footer">
            <el-form label-width="80px" :model="roleForm" ref="ruleFormRef" :rules="rules" size="large">
              <el-form-item label="角色名称" prop="roleName">
                <el-input v-model="roleForm.roleName"/>
              </el-form-item>
              <el-form-item label="角色标识" prop="role">
                <el-input v-model="roleForm.role"/>
              </el-form-item>
              <el-form-item label="角色描述" prop="description">
                <el-input type="textarea" v-model="roleForm.description"/>
              </el-form-item>
              <!--新增角色时显示，编辑角色时不显示-->
              <el-form-item label="数据权限" v-if="roleForm.id <= 0">
                <div class="tree-actions">
                  <el-button type="primary" plain size="small" @click="toggleExpand"
                             :icon="isExpand ? 'Minus' : 'Plus'"
                  >
                    {{ isExpand ? '收起所有' : '展开所有' }}
                  </el-button>
                </div>
                <div>
                  <el-tree
                      ref="treeRef"
                      style="max-width: 600px"
                      :data="permissionTree"
                      show-checkbox
                      node-key="id"
                      @check="handleCheck"
                      :props="{
                        label: 'name',
                        children: 'children',
                      }"
                  />
                </div>
              </el-form-item>
            </el-form>
            <el-button @click="dialogVisible = false">取 消</el-button>
            <el-button type="primary" @click="addOrUpdate(ruleFormRef)">确 定</el-button>
          </div>
        </template>
      </el-dialog>
    </div>
  </div>
</template>

<style scoped>

.tree-actions {
  margin-top: 30px;
  position: absolute;
  right: 0;
  top: -40px; /* 调整这个值使按钮与表单项对齐 */
}
</style>