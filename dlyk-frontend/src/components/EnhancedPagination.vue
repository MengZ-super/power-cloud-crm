<!-- src/components/EnhancedPagination/index.vue -->
<template>
  <div class="enhanced-pagination" :class="customClass">
    <el-pagination
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :page-sizes="pageSizes"
        :layout="computedLayout"
        :total="total"
        :background="background"
        :disabled="disabled"
        :hide-on-single-page="hideOnSinglePage"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        @prev-click="handlePrevClick"
        @next-click="handleNextClick"
    >
      <template v-if="showTotal" #total>
        <slot name="total" :total="total" :range="[startItem, endItem]">
          <span class="total-text">
            共 {{ total }} 条，当前显示 {{ startItem }}-{{ endItem }} 条
          </span>
        </slot>
      </template>

      <template v-if="showJumper" #jumper>
        <slot name="jumper">
          <span class="jumper-text">跳至</span>
          <el-input-number
              v-model="jumperPage"
              :min="1"
              :max="totalPages"
              :controls="false"
              @change="handleJumperChange"
              @keyup.enter="handleJumperEnter"
          />
          <span class="jumper-text">页</span>
        </slot>
      </template>
    </el-pagination>
  </div>
</template>

<script lang="ts" setup>
import { computed, ref, watch } from 'vue'
import type { PaginationProps } from 'element-plus'

const props = withDefaults(defineProps<{
  modelValue: number // 当前页码
  pageSize: number // 每页条数
  total: number // 总条数
  pageSizes?: number[] // 每页条数选项
  layout?: string // 布局
  background?: boolean // 是否有背景色
  disabled?: boolean // 是否禁用
  hideOnSinglePage?: boolean // 只有一页时是否隐藏
  showTotal?: boolean // 是否显示总数
  showJumper?: boolean // 是否显示跳转
  customClass?: string // 自定义类名
}>(), {
  pageSizes: () => [10, 20, 50, 100],
  layout: 'total, sizes, prev, pager, next, jumper',
  background: true,
  disabled: false,
  hideOnSinglePage: false,
  showTotal: true,
  showJumper: true,
  customClass: ''
})

const emit = defineEmits<{
  (e: 'update:modelValue', page: number): void
  (e: 'update:pageSize', size: number): void
  (e: 'page-change', { page, size }: { page: number; size: number }): void
}>()

const currentPage = ref(props.modelValue)
const pageSize = ref(props.pageSize)
const jumperPage = ref(props.modelValue)

// 计算总页数
const totalPages = computed(() => Math.ceil(props.total / pageSize.value))

// 计算当前显示的项目范围
const startItem = computed(() => (currentPage.value - 1) * pageSize.value + 1)
const endItem = computed(() => Math.min(currentPage.value * pageSize.value, props.total))

// 处理布局
const computedLayout = computed(() => {
  let layout = props.layout
  if (!props.showTotal) layout = layout.replace('total,', '').replace('total', '')
  if (!props.showJumper) layout = layout.replace('jumper', '')
  return layout
})

// 处理页码变化
const handleCurrentChange = (page: number) => {
  currentPage.value = page
  jumperPage.value = page
  emit('update:modelValue', page)
  emitPageChange()
}

// 处理每页条数变化
const handleSizeChange = (size: number) => {
  pageSize.value = size
  emit('update:pageSize', size)
  emitPageChange()
}

// 处理上一页点击
const handlePrevClick = (page: number) => {
  emitPageChange()
}

// 处理下一页点击
const handleNextClick = (page: number) => {
  emitPageChange()
}

// 处理跳转输入框变化
const handleJumperChange = (value: number) => {
  if (value && value >= 1 && value <= totalPages.value) {
    handleCurrentChange(value)
  }
}

// 处理跳转输入框回车
const handleJumperEnter = (event: KeyboardEvent) => {
  const input = event.target as HTMLInputElement
  const value = parseInt(input.value)
  if (!isNaN(value) && value >= 1 && value <= totalPages.value) {
    handleCurrentChange(value)
  }
}

// 触发页面变化事件
const emitPageChange = () => {
  emit('page-change', {
    page: currentPage.value,
    size: pageSize.value
  })
}

// 监听props变化
watch(() => props.modelValue, (val) => {
  if (val !== currentPage.value) {
    currentPage.value = val
    jumperPage.value = val
  }
})

watch(() => props.pageSize, (val) => {
  if (val !== pageSize.value) {
    pageSize.value = val
  }
})
</script>

<style scoped>
.enhanced-pagination {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}

.total-text {
  margin-right: 10px;
  font-size: 14px;
  color: var(--el-text-color-regular);
}

.jumper-text {
  margin: 0 5px;
  font-size: 14px;
  color: var(--el-text-color-regular);
}

:deep(.el-pagination) {
  padding: 0;
}

:deep(.el-pagination .el-input__inner) {
  text-align: center;
}
</style>