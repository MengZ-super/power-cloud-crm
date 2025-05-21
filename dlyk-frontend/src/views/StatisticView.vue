<script lang="ts" setup>
import {ref} from 'vue'
import type {ISummaryData} from "@/type/statistic/summary.ts";
import {getStatisticSummary} from "@/api/statistic/statistic.ts";
import {Coin, ShoppingCart, TrendCharts, User} from "@element-plus/icons-vue";

const summaryData = ref<Partial<ISummaryData>>({})
onMounted(async () => {
  const res = await getStatisticSummary()
  if (res.code == 200) {
    summaryData.value = res.data
  }
})
</script>
<template>
  <el-row :gutter="20" class="stat-cards-container">
    <!-- 市场活动 -->
    <el-col :span="6">
      <el-card shadow="hover" class="stat-card">
        <div class="card-header">
          <el-icon>
            <TrendCharts/>
          </el-icon>
          <span>市场活动</span>
        </div>
        <div class="card-value">
          {{ summaryData.effectiveActivityCount || 0 }}
          <span class="card-divider">/</span>
          {{ summaryData.totalActivityCount || 0 }}
        </div>
      </el-card>
    </el-col>

    <!-- 线索总数 -->
    <el-col :span="6">
      <el-card shadow="hover" class="stat-card">
        <div class="card-header">
          <el-icon>
            <User/>
          </el-icon>
          <span>线索总数</span>
        </div>
        <div class="card-value">{{ summaryData.totalClueCount || 0 }}</div>
      </el-card>
    </el-col>

    <!-- 客户总数 -->
    <el-col :span="6">
      <el-card shadow="hover" class="stat-card">
        <div class="card-header">
          <el-icon>
            <ShoppingCart/>
          </el-icon>
          <span>客户总数</span>
        </div>
        <div class="card-value">{{ summaryData.totalCustomerCount || 0 }}</div>
      </el-card>
    </el-col>

    <!-- 交易总额 -->
    <el-col :span="6">
      <el-card shadow="hover" class="stat-card">
        <div class="card-header">
          <el-icon>
            <Coin/>
          </el-icon>
          <span>交易总额</span>
        </div>
        <div class="card-value">
          ¥{{ summaryData.successTranAmount || 0 }}
          <span class="card-divider">/</span>
          ¥{{ summaryData.totalTranAmount || 0 }}
        </div>
      </el-card>
    </el-col>
  </el-row>
</template>

<style scoped>
/* 容器样式 */
.stat-cards-container {
  margin: 10px 0;
}

/* 卡片统一样式 */
.stat-card {
  border-radius: 8px;
  border-top: 3px solid var(--el-color-primary);
  transition: all 0.3s ease;
  height: 120px;
}

.stat-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

/* 卡片头部 */
.card-header {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
  color: var(--el-text-color-secondary);
}

.card-header .el-icon {
  margin-right: 8px;
  font-size: 18px;
}

/* 数值显示 */
.card-value {
  font-size: 24px;
  font-weight: bold;
  color: var(--el-text-color-primary);
}

.card-divider {
  color: var(--el-text-color-placeholder);
  margin: 0 4px;
  font-weight: normal;
}
</style>
<!--<template>-->
<!--  <el-row>-->
<!--    <el-col :span="6">-->
<!--      <el-statistic title="市场活动" :value="summaryData.effectiveActivityCount">-->
<!--        <template #suffix>/{{ summaryData.totalActivityCount }}</template>-->
<!--      </el-statistic>-->
<!--    </el-col>-->
<!--    <el-col :span="6">-->
<!--      <el-statistic :value="summaryData.totalClueCount">-->
<!--        <template #title>-->
<!--          <div style="display: inline-flex; align-items: center">-->
<!--            线索总数-->
<!--            <el-icon style="margin-left: 4px" :size="12">-->
<!--            </el-icon>-->
<!--          </div>-->
<!--        </template>-->
<!--      </el-statistic>-->
<!--    </el-col>-->
<!--    <el-col :span="6">-->
<!--      <el-statistic title="客户总数" :value="summaryData.totalCustomerCount"/>-->
<!--    </el-col>-->
<!--    <el-col :span="6">-->
<!--      <el-statistic title="交易总额" :value="summaryData.successTranAmount">-->
<!--        <template #suffix>-->
<!--          /{{ summaryData.totalTranAmount }}-->
<!--        </template>-->
<!--      </el-statistic>-->
<!--    </el-col>-->
<!--  </el-row>-->
<!--</template>-->


<!--<style scoped>-->
<!--.el-col {-->
<!--  text-align: center;-->
<!--}-->
<!--</style>-->
