<script setup lang="ts">
import {onMounted, ref} from 'vue'
import {getDicTypeName, getDicValueByTypeCodePage} from "@/api/dic/dic.ts";

interface DictItem {
  id: number
  typeCode: string
  typeName: string
}

interface DictData {
  typeCode: string
  typeValue: string
  order: number
}

const page = ref<number>(1)
const pageSize = ref<number>(10)


// 当前选中的字典
const activeDict = ref('')
const currentDictName = ref('')

// 字典项列表数据
const dictList = ref<DictItem[]>([])

// 表格数据
const tableData = ref<DictData[]>([])

// 处理字典选择
const handleDictSelect = (type: string) => {
  activeDict.value = type
  // console.log('当前选中的字典', type)
  const selectedDict = dictList.value.find(item => item.typeCode === type)
  currentDictName.value = selectedDict?.typeName || ''
  fetchDicValueData(type, page.value)
}

// 获取表格数据
const fetchDicValueData = async (typeCode: string, page: number) => {
  const resp = await getDicValueByTypeCodePage(typeCode, page, pageSize.value)
  if (resp.code === 200) {
    tableData.value = resp.data.records
  }
}

// 获取左侧字典项
const fetchDicTypeName = async () => {
  const resp = await getDicTypeName();
  if (resp.code === 200) {
    dictList.value = resp.data
  }
}
onMounted(() => {
  fetchDicTypeName()
})
</script>

<template>
  <div class="dict-container">
    <!-- 左侧字典卡片 -->
    <el-card class="dict-card">
      <template #header>
        <div class="card-header">
          <span>字典分类</span>
        </div>
      </template>
      <el-menu
          :default-active="activeDict"
          @select="handleDictSelect"
      >
        <el-menu-item
            v-for="dict in dictList"
            :key="dict.typeCode"
            :index="dict.typeCode"
        >
          <span>{{ dict.typeName }}</span>
        </el-menu-item>
      </el-menu>
    </el-card>

    <!-- 右侧表格卡片 -->
    <el-card class="table-card">
      <template #header>
        <div class="card-header">
          <span>{{ currentDictName }}数据</span>
          <el-button type="primary" size="small">新增</el-button>
        </div>
      </template>
      <el-table :data="tableData" border size="large">
        <el-table-column prop="typeCode" label="字典类型代码" width="150"/>
        <el-table-column prop="typeValue" label="字典值" width="150"/>
        <el-table-column prop="order" label="字典值排序" width="150"/>
        <el-table-column label="操作">
          <template #default>
            <el-button size="large" type="primary" plain>修改</el-button>
            <el-button size="large" type="danger" plain>删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>


<style scoped lang="scss">
.dict-container {
  display: flex;
  height: calc(100vh - 40px);
  padding: 20px;
  gap: 20px;
}

.dict-card {
  flex: 1;
  position: fixed;
  width: 280px;
  height: 100%;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.table-card {
  flex: 1;
  position: fixed;
  margin-left: 300px;
  width: calc(100% - 280px);
  height: 100%;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}

/* 美化菜单项 */
:deep(.el-menu) {
  border-right: none;
}

:deep(.el-menu-item) {
  height: 46px;
  line-height: 46px;
  font-size: 14px;
}

:deep(.el-menu-item.is-active) {
  background-color: #f0f7ff;
  color: #409eff;
  font-weight: bold;
}

/* 卡片内边距调整 */
:deep(.el-card__body) {
  padding: 15px;
  height: calc(100% - 60px);
  overflow-y: auto;
}

/* 表格样式调整 */
:deep(.el-table) {
  margin-top: 10px;
}
</style>