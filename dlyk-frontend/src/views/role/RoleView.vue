<script setup lang="ts">

import {addRole, getRoleList} from "@/api/role/role.ts";
import type {Role} from "@/type/role/roleType.ts";
import type {FormInstance, FormRules} from "element-plus";
import {getPermissionTree} from "@/api/permission/permission.ts";
import {Minus, Plus} from "@element-plus/icons-vue";
import {messageTip} from "@/utils/message.ts";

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
const roleForm = reactive({
  roleName: '',
  role: '',
  description: ''
})
// 表单引用
const ruleFormRef = ref<FormInstance>()
// 表单校验规则
const rules = reactive<FormRules<Role>>({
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
  ]
})
// 权限树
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
  // 清空存储的权限Id
  selectedPermissionIds.value = []
  // 清空“角色添加”的数据
  addRoleData.value = {
    roleName: '',
    role: '',
    description: '',
    permissionIds: []
  }
  dialogVisible.value = true
}
/**
 * 新增角色请求
 */
const toAdd = async () => {
  // if (selectedPermissionIds.value.length == 0) {
  //   messageTip('请选择权限', 'warning')
  //   return
  // }
  addRoleData.value = {
    roleName: roleForm.roleName,
    role: roleForm.role,
    description: roleForm.description,
    permissionIds: selectedPermissionIds.value
  }
  const res = await addRole(addRoleData.value)
  if (res.code == 200) {
    messageTip('添加成功', 'success')
  } else {
    messageTip('添加失败,请询问管理员', 'error')
  }
  dialogVisible.value = false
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

onMounted(() => {
  fetchTableData(pagination.page)
  fetchPermissionTree()

})
</script>

<template>
  <div>
    <div class="header-button">
      <el-button type="primary" @click="handleAdd" icon="Plus">添加角色</el-button>
    </div>
    <div class="table-data">
      <el-table :data="tableData" size="large" style="width: 100%">
        <el-table-column type="index" label="#"/>
        <el-table-column prop="roleName" label="角色名称"/>
        <el-table-column prop="role" label="角色标识"/>
        <el-table-column prop="description" label="角色描述"/>
        <el-table-column label="操作">
          <template v-slot="scope">
            <el-button type="primary" @click="handlePermission(scope.row.id)">授权</el-button>
            <el-button type="warning" @click="handleEdit(scope.row.id)">修改</el-button>
            <el-button type="danger" @click="handleDel(scope.row.id)">删除</el-button>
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
      <el-dialog v-model="dialogVisible" title="新增角色" draggable>
        <template #footer>
          <div class="dialog-footer">
            <el-form label-width="80px" :model="roleForm" ref="ruleFormRef" :rules="rules">
              <el-form-item label="角色名称" prop="roleName">
                <el-input v-model="roleForm.roleName"/>
              </el-form-item>
              <el-form-item label="角色标识" prop="role">
                <el-input v-model="roleForm.role"/>
              </el-form-item>
              <el-form-item label="角色描述">
                <el-input type="textarea" v-model="roleForm.description"/>
              </el-form-item>
              <el-form-item label="数据权限">
                <div class="tree-actions">
                  <el-button type="primary" plain size="small" @click="toExpandAll">
                    <el-icon>
                      <Plus/>
                    </el-icon>
                    全部展开
                  </el-button>
                  <el-button type="primary" plain size="small" @click="toCollapse">
                    <el-icon>
                      <Minus/>
                    </el-icon>
                    全部收起
                  </el-button>
                </div>
                <div>
                  <el-tree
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
            <el-button type="primary" @click="toAdd">确 定</el-button>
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