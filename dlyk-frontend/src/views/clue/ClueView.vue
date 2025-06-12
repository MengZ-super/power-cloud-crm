<script lang="ts" setup>
import {Delete, Edit, UploadFilled, View} from "@element-plus/icons-vue";
import type {Pagination} from "@/type/pageType.ts";

import type {Clue} from "@/type/clue/clueType.ts";
import {deleteClue, getClueList, uploadClue} from "@/api/clue/clue.ts";
import type {UploadInstance, UploadRequestOptions} from "element-plus";
import {messageTip} from "@/utils/message.ts";
import {usePaginationStore} from "@/store/paginationStore.ts";

import router from "@/router";

// ==================== 1. 类型定义 ====================


// ==================== 2. 状态管理 ====================

// 分页信息store
const paginationStore = usePaginationStore();
// 分页参数模型
const pagination = ref<Pagination>({
  page: 1,
  pageSize: 10,
  total: 0,
})
const reload = inject<Function>('reload');
// 录入线索(excel)对话框
const importExcelDialogFormVisible = ref(false)
// 线索表格数据模型
const clueTableData = ref<Clue[]>()
// 文件上传引用对象
const uploadRef = ref<UploadInstance>()

// ==================== 3. 业务逻辑 ====================
/**
 * 导入线索Excel按钮
 */
const importExcel = () => {
  importExcelDialogFormVisible.value = true
}
/**
 * 录入线索按钮
 */
const addClue = () => {
  router.push('/dashboard/clue/add')
}
/**
 * 分页组件处理
 */
const handlePageChange = (page: number) => {
  fetchClueListData(page, pagination.value.pageSize)
}
/**
 * 分页查询线索数据
 */
const fetchClueListData = async (page: number, pageSize: number) => {
  const resp = await getClueList(page, pageSize);
  pagination.value = {
    page: resp.data.currentPage || page,
    pageSize: resp.data.pageSize || pageSize,
    total: resp.data.total || 0
  }
  clueTableData.value = resp.data.records
}
/**
 * 提交文件(对应导入按钮)
 */
const submitUpload = () => {
  uploadRef.value!.submit()
}
/**
 * 真正的上传文件业务逻辑
 */
const uploadFile = async (param: UploadRequestOptions) => {
  // console.group('param', param)
  const fileObj = param.file;
  // FormData 仍然是文件上传最通用和推荐的方式
  const formData = new FormData();
  formData.append('file', fileObj);
  const resp = await uploadClue(formData);
  if (resp.code === 200) {
    messageTip("导入成功", "success");
  } else {
    messageTip(resp.msg, "error");
  }
  uploadRef.value!.clearFiles();
  reload?.()
}
/**
 * 线索详情
 * @param id
 */
const view = (id: number) => {
  router.push("/dashboard/clue/details/" + id)
}
const batchDelClue = () => {
  console.log("批量删除")
}
const handleEdit = (id: number) => {
  console.log("编辑", id)
}
const handleDel = async (id: number) => {
  paginationStore.setPage(pagination.value.page)

  const res = await deleteClue(id);
  if (res.code === 200) {
    messageTip("删除线索成功", "success");
  } else {
    messageTip(res.msg, "error");
  }
  // 回到之前删除所在的页码 用户体验良好
  handlePageChange(paginationStore.getPage())
}
/**
 * 页面加载时获取数据
 */
onMounted(async () => {
  await fetchClueListData(1, 10)
})
</script>

<template>
  <el-button-group class="action-buttons">
    <el-button type="primary" size="large" class="action-btn" @click="addClue" v-has-permission="'clue:add'">录入线索
    </el-button>
    <el-button type="success" size="large" class="action-btn" @click="importExcel" v-has-permission="'clue:import'">
      导入线索(Excel)
    </el-button>
    <el-button type="danger" size="large" class="action-btn" @click="batchDelClue" v-has-permission="'clue:delete'">
      批量删除
    </el-button>
  </el-button-group>

  <el-table
      highlight-current-row
      :data="clueTableData"
      stripe
      style="width: 100%">
    <el-table-column type="selection"/>
    <el-table-column type="index" label="序号" fixed="left" width="60" align="center"/>
    <el-table-column property="owner" label="负责人"/>
    <el-table-column property="activityName" label="所属活动" width="120"/>
    <el-table-column label="姓名">
      <template #default="scope">
        <a href="javascript:" @click="view(scope.row.id)">{{ scope.row.fullName }}</a>
      </template>
    </el-table-column>
    <el-table-column property="appellationName" label="称呼"/>
    <el-table-column property="phone" label="手机"/>
    <el-table-column property="weixin" label="微信"/>
    <el-table-column property="needLoanName" label="是否贷款" width="100"/>
    <el-table-column property="intentionStateName" label="意向状态" width="100"/>
    <el-table-column property="intentionProductName" label="意向产品" width="100"/>
    <el-table-column property="stateName" label="线索状态" width="100"/>
    <el-table-column property="sourceName" label="线索来源" width="100"/>
    <el-table-column property="nextContactTime" label="下次联系时间" width="120" show-overflow-tooltip/>
    <el-table-column label="操作" width="240" align="center" fixed="right">
      <template #default="scope">
        <el-button type="primary" link @click="view(scope.row.id)">
          <el-icon>
            <View/>
          </el-icon>
          详情
        </el-button>
        <el-button type="warning" link @click="handleEdit(scope.row.id)">
          <el-icon>
            <Edit/>
          </el-icon>
          编辑
        </el-button>
        <el-button type="danger" link @click="handleDel(scope.row.id)" v-has-permission="'clue:delete'">
          <el-icon>
            <Delete/>
          </el-icon>
          删除
        </el-button>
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

  <el-dialog v-model="importExcelDialogFormVisible"
             title="导入线索(Excel)"
             width="60%"
             draggable
             center>
    <el-upload
        class="upload-demo"
        ref="uploadRef"
        drag
        multiple
        accept=".xls,.xlsx"
        :limit="1"
        :auto-upload="false"
        :http-request="uploadFile"
    >
      <el-icon class="el-icon--upload">
        <upload-filled/>
      </el-icon>
      <div class="el-upload__text">
        拖拽文件到此处，或 <em>点击上传</em>
      </div>
      <template #tip>
        <div class="el-upload__tip">
          <el-card shadow="hover" style="border-radius: 8px;">
            <div style="padding: 15px;">
        <span>
          重要提示
        </span>
              <ul class="ul-tip">
                <li style="color: red">上传仅支持后缀名为
                  <code class="li-code">.xls</code>或 <code class="li-code">.xlsx</code>的文件
                </li>
                <li>给定 Excel 文件的第一行将视为字段名</li>
                <li>文件大小需 <strong style="color: #409EFF;">不超过 50MB</strong></li>
                <li>日期格式：<code class="li-code">yyyy-MM-dd</code>
                </li>
                <li>日期时间格式：<code class="li-code">yyyy-MM-dd HH:mm:ss</code></li>
              </ul>
            </div>
          </el-card>
        </div>
      </template>
    </el-upload>
    <el-button-group class="btn-upload">
      <el-button type="primary" @click="submitUpload">导入</el-button>
      <el-button @click="importExcelDialogFormVisible = false">取消</el-button>
    </el-button-group>
  </el-dialog>
</template>

<style lang="scss" scoped>
/* 操作按钮区域 */
.action-buttons {
  margin-bottom: 16px;
  display: flex;
  gap: 12px;

  .action-btn {
    border-radius: 6px;
    font-weight: 500;
    display: inline-flex;
    align-items: center;

    .el-icon {
      margin-right: 6px;
      font-size: 16px;
    }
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

span {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
  font-family: 'Inter', 'PingFang SC', sans-serif;
}

.ul-tip {
  font-size: 15px;
  line-height: 1.8;
  color: #606266;
  margin-top: 12px;
  padding-left: 20px;
  font-family: 'Inter', 'PingFang SC', 'Microsoft YaHei', sans-serif;

  .li-code {
    font-family: 'Courier New';
    background: #f5f7fa;
    padding: 2px 4px;
    border-radius: 3px;
  }
}

.btn-upload {
  display: flex;
  justify-content: center;
  gap: 12px;
}
</style>


