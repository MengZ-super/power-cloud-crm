<script setup lang="ts">
import type {Pagination} from "@/type/pageType.ts";
import {getCustomerList} from "@/api/customer/customer.ts";
import {useTokenStore} from "@/store/userStore.ts";
import type {CustomerExcel} from "@/type/customer/customerExcel.ts";
import {messageTip} from "@/utils/message.ts";
import router from "@/router";

const token = useTokenStore().token;
const tableData = ref<CustomerExcel[]>([])
// 存放勾选的客户的id
const customerIdArray = ref<number[]>([])

// 分页参数
const pagination = reactive<Pagination>({
  page: 1,
  pageSize: 10,
  total: 0,
})
/**
 * 分页切换
 * @param page
 */
const handlePageChange = (page: number) => {
  fetchCustomerDataList(page)
}
/**
 * 客户列表表格勾选
 */
const handleSelectChange = (selection: any[]) => {
  customerIdArray.value = []
  selection.forEach(item => {
    // 注意这里的Id是嵌套了customer对象，因为后端返回如此
    customerIdArray.value.push(item.customer.id)
  })
  // 也可以使用map方法
  // const selectedIds = selection.map(row => row.customer?.id);
  // alert(customerIdArray.value)

}
/**
 * 获取客户列表
 * @param page
 */
const fetchCustomerDataList = async (page: number) => {
  const resp = await getCustomerList(page, pagination.pageSize);
  if (resp.code === 200) {
    tableData.value = resp.data.records
    pagination.total = resp.data.total
    pagination.page = resp.data.currentPage
    pagination.pageSize = resp.data.pageSize

  }
}
/**
 * 导出客户信息为Excel文件业务逻辑
 * @param ids 1,2,3
 */
const exportExcel = (ids: string) => {
  if (!token) {
    throw new Error('未获取到授权令牌，请先登录');
  }
  let url: string;
  if (ids) {
    // 选择性导出
    url = `${import.meta.env.VITE_API_BASE_URL}/customer/exportExcel?Authorization=${token}&ids=${ids}`;
  } else {
    // 批量导出
    url = `${import.meta.env.VITE_API_BASE_URL}/customer/exportExcel?Authorization=${token}`;
  }
  // 创建隐藏的iframe进行下载
  const iframe = document.createElement('iframe');
  iframe.style.display = 'none';
  iframe.src = url;
  document.body.appendChild(iframe);

  // 可选：一段时间后移除iframe
  setTimeout(() => {
    document.body.removeChild(iframe);
  }, 5000);
}
/**
 * 批量导出Excel
 */
const batchExportExcel = () => {
  exportExcel('')
}
/**
 * 选择性导出Excel
 */
const downSelectExport = () => {
  if (customerIdArray.value.length > 0) {
    // console.log('导出客户id', customerIdArray.value)
    // join() 函数用于将数组中的所有元素连接成一个字符串 1,2,3 => "1,2,3"
    let ids = customerIdArray.value.join(',')
    exportExcel(ids)
    return
  }
  messageTip('请选择需要导出的客户', 'warning')
}


/**
 * 详情
 */
const detail = (id: number) => {
  // 客户的线索信息
  const clueObj = tableData.value.find(item => item.customer.id === id)
  console.log('客户详情', clueObj?.clue.fullName)
  router.push({
    name: 'CustomerDetailsView',
    params: {
      id: id,
      fullName: clueObj?.clue.fullName
    }
  })
}

onMounted(() => {
  fetchCustomerDataList(pagination.page)
})
</script>

<template>
  <el-button type="primary" size="large" @click="batchExportExcel">批量导出(Excel)</el-button>
  <el-button type="success" size="large" @click="downSelectExport">选择导出(Excel)</el-button>

  <el-card shadow="always" class="table-card">
    <el-table :data="tableData" @selection-change="handleSelectChange">
      <el-table-column type="selection"></el-table-column>
      <el-table-column label="序号" type="index" prop="customer.id"></el-table-column>
      <el-table-column label="负责人" prop="user.name"></el-table-column>
      <el-table-column label="所属活动" prop="activity.name"></el-table-column>
      <el-table-column label="客户姓名">
        <template #default="scope">
          <a href="javascript:" @click="detail(scope.row.customer.id)">{{ scope.row.clue.fullName }}</a>
        </template>
      </el-table-column>
      <el-table-column label="手机" prop="clue.phone"></el-table-column>
      <el-table-column label="微信" prop="clue.weixin"></el-table-column>
      <el-table-column label="是否贷款" prop="needLoan.typeValue"></el-table-column>
      <el-table-column label="意向状态" prop="intentionState.typeValue"></el-table-column>
      <el-table-column label="线索状态" prop="state.typeValue"></el-table-column>
      <el-table-column label="意向产品" prop="product.name"></el-table-column>
      <el-table-column label="下次联系时间" prop="customer.nextContactTime"></el-table-column>
      <el-table-column label="操作">
        <template #default="scope">
          <el-button type="primary" size="small" @click="detail(scope.row.customer.id)">详情</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!--活动列表分页-->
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
  </el-card>
</template>

<style scoped lang="scss">
.table-card {
  margin-top: 16px;
  border-radius: 6px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);

  :deep(.el-card__body) {
    padding: 0;
  }
}

/* 分页样式 */
.pagination-container {
  display: flex;
  justify-content: center;
  margin-top: 24px;
  padding: 16px 0;
}

.custom-pagination {
  :deep(.number),
  :deep(.btn-prev),
  :deep(.btn-next) {
    font-size: 14px;
    min-width: 36px;
    height: 36px;
    line-height: 36px;
    border-radius: 6px;
    margin: 0 4px;
    font-weight: 500;
    color: #606266;

    &:hover {
      color: #409eff;
    }
  }

  :deep(.active) {
    background-color: #409eff !important;
    color: white !important;
  }

  :deep(.el-pagination__jump) {
    .el-input {
      width: 60px;

      .el-input__wrapper {
        border-radius: 6px;
      }
    }
  }

  :deep(.el-pagination__total) {
    font-size: 13px;
    color: #606266;
  }
}
</style>