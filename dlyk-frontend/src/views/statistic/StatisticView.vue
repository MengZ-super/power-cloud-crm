<script lang="ts" setup>
import {ref} from 'vue'
import type {ISummaryData} from "@/type/statistic/summary.ts";
import {
  getClueLineChartData,
  getClueSourcePieData, getCustomerBarChartData,
  getMarketActivityBarData,
  getSaleFunnelData,
  getStatisticSummary, getTranBarChartData
} from "@/api/statistic/statistic.ts";
import {Coin, ShoppingCart, TrendCharts, User} from "@element-plus/icons-vue";
import * as echarts from 'echarts';
import {messageTip} from "@/utils/message.ts";

// ==================== 1. 类型定义 ====================
type EChartsOption = echarts.EChartsOption;

// ==================== 2. 状态管理 ====================
const summaryData = ref<Partial<ISummaryData>>({})
const yearMonth = ref('2023-06')

// ==================== 3. 业务逻辑 ====================
/**
 * 获取概览数据
 */
const fetchStatisticSummary = async () => {
  const res = await getStatisticSummary()
  if (res.code == 200) {
    summaryData.value = res.data
  }
}

/**
 * 加载销售漏斗图
 */
const loadFunnelEcharts = async () => {
  const saleFunnelData = await getSaleFunnelData();
  console.log(saleFunnelData)
  const chartDom = document.getElementById('saleFunnelChart')!;
  const myChart = echarts.init(chartDom);
  let option: EChartsOption;
  // 可选配置项
  option = {
    // 标题组件
    title: {
      text: '销售漏斗图',
      left: 'center',
      top: 'bottom',
    },
    // 提示框组件
    tooltip: {
      // 触发类型
      trigger: 'item',
      //提示框浮层内容格式器,漏斗图: {a}（系列名称），{b}（数据项名称），{c}（数值）, {d}（百分比）
      formatter: '{a} <br/>{b} : {c}个'
    },
    // 图例组件
    legend: {
      data: ['线索', '客户', '交易', '成交']
    },
    // 系列
    series: [
      {
        // 系列的名称
        name: '销售漏斗数据统计',
        // 图表的类型：漏斗图
        type: 'funnel',
        //漏斗图组件离容器左侧的距离。
        left: '10%',
        //漏斗图组件离容器上侧的距离。
        top: 40,
        //漏斗图组件离容器下侧的距离。
        bottom: 60,
        width: '80%',
        min: 0,
        max: 100,
        minSize: '0%',
        maxSize: '100%',
        sort: 'descending',
        gap: 2,
        label: {
          show: true,
          position: 'inside'
        },
        labelLine: {
          length: 10,
          lineStyle: {
            width: 1,
            type: 'solid'
          }
        },
        itemStyle: {
          borderColor: '#fff',
          borderWidth: 1
        },
        emphasis: {
          label: {
            fontSize: 20
          }
        },
        // 数据项,是一个数组
        data: saleFunnelData.data
      }
    ]
  };
  // 如果配置了可选项，就把可选项设置到空白的图表对象中
  option && myChart.setOption(option);
  window.addEventListener('resize', function () {
    myChart.resize();
  });
}

/**
 * 加载线索来源饼图
 */
const loadSourcePieChart = async () => {
  const clueSourcePieData = await getClueSourcePieData();
  const chartDom = document.getElementById('sourcePieChart')!;
  const myChart = echarts.init(chartDom);
  let option: EChartsOption;
  option = {
    title: {
      text: '线索来源饼状图',
      left: 'center',
      top: 'bottom'
    },
    tooltip: {
      trigger: 'item'
    },
    legend: {
      orient: 'horizontal',
      left: 'center'
    },
    series: [
      {
        name: '线索来源统计',
        // 类型是饼图
        type: 'pie',
        // 饼图的半径
        radius: '50%',
        data: clueSourcePieData.data,
        // 高亮状态的扇区与标签样式
        emphasis: {
          itemStyle: {
            //图形阴影的模糊大小
            shadowBlur: 10,
            //阴影水平方向上的偏移距离。
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        }
      }
    ]
  };
  // 如果配置了可选项，就把可选项设置到空白的图表对象中
  option && myChart.setOption(option);
  window.addEventListener('resize', function () {
    myChart.resize();
  });
}

/**
 * 加载市场活动柱状图
 */
const loadMarketActivitiesBarData = async () => {

  const resp = await getMarketActivityBarData();
  const chartDom = document.getElementById('marketActivitiesBarChart');
  const myChart = echarts.init(chartDom);
  let option: EChartsOption;

  option = {
    title: {
      text: '市场活动柱状图',
      left: 'center',
      top: 'bottom'
    },
    xAxis: {
      type: 'category',
      data: resp.data.yearMonths,
    },
    yAxis: {
      type: 'value'
    },
    tooltip: {
      trigger: 'axis',
      formatter: '{a} <br/>{b} : {c}个'
    },
    series: [
      {
        name: '市场活动',
        data: resp.data.counts,
        type: 'bar',
        showBackground: true,
        backgroundStyle: {
          color: 'rgba(180, 180, 180, 0.2)'
        }
      }
    ]
  };

  option && myChart.setOption(option);
  window.addEventListener('resize', function () {
    myChart.resize();
  });
}

/**
 * 加载线索数据折线图
 */
const loadClueLineChart = async () => {
  const resp = await getClueLineChartData(yearMonth.value);
  if (resp.code !== 200) {
    messageTip("数据获取失败", 'error')
    return
  }
  // 该月的所有天数
  const days = resp.data.days
  // 该月的每天的线索数
  const counts = resp.data.counts
  const chartDom = document.getElementById('clueLineChart')!;
  const myChart = echarts.init(chartDom);
  let option: EChartsOption;

  option = {
    title: {
      text: `${yearMonth.value}月线索折线图`,
      left: 'center',
      top: 'bottom'
    },
    xAxis: {
      type: 'category',
      data: days
    },
    yAxis: {
      type: 'value'
    },
    legend: {
      data: ['线索数量'],
      right: 20,
      top: 10,
      textStyle: {
        color: '#666'
      }
    },
    tooltip: {
      trigger: 'axis',
      formatter: '{a} <br/>{b}号 : {c}个'
    },
    series: [
      {
        name: '新增线索',
        data: counts,
        type: 'line',
        smooth: true
      }
    ]
  };
  option && myChart.setOption(option);
  // 窗口大小发生变化时，重新绘制图表，用户体验良好
  window.addEventListener('resize', function () {
    myChart.resize();
  });

}

/**
 * 加载客户数据柱状图
 */
const loadCustomerScatterData = async () => {
  const resp = await getCustomerBarChartData();
  const chartDom = document.getElementById('customerScatterData')!;
  const myChart = echarts.init(chartDom);
  let option: EChartsOption;

// prettier-ignore
  let dataAxis = resp.data.yearMonths;
// prettier-ignore
  let data = resp.data.counts;
  let yMax = 1000;
  let dataShadow = [];

  for (let i = 0; i < data.length; i++) {
    dataShadow.push(yMax);
  }

  option = {
    title: {
      text: '客户数据统计柱状图',
      left: "center",
      bottom: "5",
      // top: "bottom",
      subtext: '鼠标滑动缩放',
    },
    tooltip: {
      trigger: 'axis',
      formatter: function (params: any) {
        // params 是数组（多系列时会包含多个数据项）
        const data = params[0];
        return `
      <div style="font-weight:bold; margin-bottom:5px;">${data.name}</div>
      <div>数量: <span style="color:#1890ff; font-weight:bold;">${data.value}</span></div>
    `;
      },
      axisPointer: {
        type: 'shadow'
      }
    },
    xAxis: {
      data: dataAxis,
      axisLabel: {
        inside: true,
        color: '#fff'
      },
      axisTick: {
        show: false
      },
      axisLine: {
        show: false
      },
      z: 10
    },
    yAxis: {
      axisLine: {
        show: false
      },
      axisTick: {
        show: false
      },
      axisLabel: {
        color: '#999'
      }
    },
    dataZoom: [
      {
        type: 'inside'
      }
    ],
    series: [
      {
        type: 'bar',
        showBackground: true,
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            {offset: 0, color: '#83bff6'},
            {offset: 0.5, color: '#188df0'},
            {offset: 1, color: '#188df0'}
          ])
        },
        emphasis: {
          itemStyle: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              {offset: 0, color: '#2378f7'},
              {offset: 0.7, color: '#2378f7'},
              {offset: 1, color: '#83bff6'}
            ])
          }
        },
        data: data
      }
    ]
  };

// Enable data zoom when user click bar.
  const zoomSize = 6;
  myChart.on('click', function (params) {
    console.log(dataAxis[Math.max(params.dataIndex - zoomSize / 2, 0)]);
    myChart.dispatchAction({
      type: 'dataZoom',
      startValue: dataAxis[Math.max(params.dataIndex - zoomSize / 2, 0)],
      endValue:
          dataAxis[Math.min(params.dataIndex + zoomSize / 2, data.length - 1)]
    });
  });

  option && myChart.setOption(option);

  window.addEventListener('resize', () => myChart.resize());
}

/**
 * 加载交易数据条形图
 */
const loadTransactionBarData = async () => {
  const resp = await getTranBarChartData();
  const yearMonthData = resp.data.yearMonths
  const successCountsData = resp.data.successCounts
  const totalCountsData = resp.data.totalCounts

  const chartDom = document.getElementById('transactionBarData')!;
  const myChart = echarts.init(chartDom);
  let option: EChartsOption;

  option = {
    title: {
      text: '交易数据条形图',
      left: 'center',
      top: 'bottom'
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    legend: {},
    grid: {
      left: '10%',
      right: '4%',
      bottom: '15%',
      containLabel: true
    },
    xAxis: {
      type: 'value',
      boundaryGap: [0, 0.01]
    },
    yAxis: {
      type: 'category',
      data: yearMonthData
    },
    series: [
      {
        name: '交易',
        type: 'bar',
        data: totalCountsData
      },
      {
        name: '成交',
        type: 'bar',
        data: successCountsData
      },

    ]
  };

  option && myChart.setOption(option);
}


onMounted(() => {
  fetchStatisticSummary()
  loadFunnelEcharts()
  loadSourcePieChart()
  loadMarketActivitiesBarData()
  loadClueLineChart()
  loadCustomerScatterData()
  loadTransactionBarData()
})
</script>
<template>
  <div class="dashboard-container">
    <!-- 顶部统计卡片 -->
    <el-row :gutter="20" class="stat-cards-container">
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

    <!-- 中部图表区 -->
    <div class="chart-row">
      <el-card class="chart-card">
        <div class="chart-header">
          <h3>销售漏斗分析</h3>
        </div>
        <div id="saleFunnelChart" class="chart-content"></div>
      </el-card>

      <el-card class="chart-card">
        <div class="chart-header with-date">
          <h3>线索来源分布</h3>
        </div>
        <div id="sourcePieChart" class="chart-content"></div>
      </el-card>
    </div>

    <!-- 底部图表区 -->
    <el-card class="full-width-chart">
      <div class="chart-header">
        <h3>市场活动统计</h3>
      </div>
      <div id="marketActivitiesBarChart" class="chart-content"></div>
    </el-card>

    <el-card class="full-width-chart">
      <div class="chart-header with-date">
        <h3>线索每日统计</h3>
        <div class="date-picker-container">
          <span class="date-picker-label">请选择年月：</span>
          <el-date-picker
              v-model="yearMonth"
              type="month"
              format="YYYY年MM月"
              value-format="YYYY-MM"
              @change="loadClueLineChart"
              class="chart-date-picker"
          />
        </div>
      </div>
      <div id="clueLineChart" class="chart-content"></div>
    </el-card>

    <el-card class="full-width-chart">
      <div class="chart-header">
        <h3>客户数据统计</h3>
      </div>
      <div id="customerScatterData" class="chart-content"></div>
    </el-card>

    <el-card class="full-width-chart">
      <div class="chart-header">
        <h3>交易数据统计</h3>
      </div>
      <div id="transactionBarData" class="chart-content"></div>
    </el-card>
  </div>
</template>

<style scoped>
/* 新增样式 */
.date-picker-container {
  display: flex;
  align-items: center;
  gap: 10px;
}

.dashboard-container {
  padding: 20px;
  background-color: #f5f7fa;
}

/* 统计卡片样式 */
.stat-cards-container {
  margin-bottom: 20px;
}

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

/* 图表区域样式 */
.chart-row {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.chart-card {
  flex: 1;
  border-radius: 8px;
}

.full-width-chart {
  width: 100%;
  margin-bottom: 20px;
  border-radius: 8px;
}

.chart-header {
  padding: 16px 20px;
  border-bottom: 1px solid #ebeef5;
  display: flex;
  align-items: center;
}

.chart-header h3 {
  margin: 0;
  font-size: 16px;
  color: #333;
}

.with-date {
  justify-content: space-between;
}

.chart-date-picker {
  width: 180px;
  height: 60px;
}

.chart-content {
  width: 100%;
  height: 380px;
  padding: 10px;
}

/* 调整特定图表高度 */
#saleFunnelChart,
#sourcePieChart {
  height: 280px;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .chart-row {
    flex-direction: column;
  }

  .chart-card {
    width: 100%;
  }
}
</style>
<!--<template>-->
<!--  <el-row :gutter="20" class="stat-cards-container">-->
<!--    &lt;!&ndash; 市场活动 &ndash;&gt;-->
<!--    <el-col :span="6">-->
<!--      <el-card shadow="hover" class="stat-card">-->
<!--        <div class="card-header">-->
<!--          <el-icon>-->
<!--            <TrendCharts/>-->
<!--          </el-icon>-->
<!--          <span>市场活动</span>-->
<!--        </div>-->
<!--        <div class="card-value">-->
<!--          {{ summaryData.effectiveActivityCount || 0 }}-->
<!--          <span class="card-divider">/</span>-->
<!--          {{ summaryData.totalActivityCount || 0 }}-->
<!--        </div>-->
<!--      </el-card>-->
<!--    </el-col>-->

<!--    &lt;!&ndash; 线索总数 &ndash;&gt;-->
<!--    <el-col :span="6">-->
<!--      <el-card shadow="hover" class="stat-card">-->
<!--        <div class="card-header">-->
<!--          <el-icon>-->
<!--            <User/>-->
<!--          </el-icon>-->
<!--          <span>线索总数</span>-->
<!--        </div>-->
<!--        <div class="card-value">{{ summaryData.totalClueCount || 0 }}</div>-->
<!--      </el-card>-->
<!--    </el-col>-->

<!--    &lt;!&ndash; 客户总数 &ndash;&gt;-->
<!--    <el-col :span="6">-->
<!--      <el-card shadow="hover" class="stat-card">-->
<!--        <div class="card-header">-->
<!--          <el-icon>-->
<!--            <ShoppingCart/>-->
<!--          </el-icon>-->
<!--          <span>客户总数</span>-->
<!--        </div>-->
<!--        <div class="card-value">{{ summaryData.totalCustomerCount || 0 }}</div>-->
<!--      </el-card>-->
<!--    </el-col>-->

<!--    &lt;!&ndash; 交易总额 &ndash;&gt;-->
<!--    <el-col :span="6">-->
<!--      <el-card shadow="hover" class="stat-card">-->
<!--        <div class="card-header">-->
<!--          <el-icon>-->
<!--            <Coin/>-->
<!--          </el-icon>-->
<!--          <span>交易总额</span>-->
<!--        </div>-->
<!--        <div class="card-value">-->
<!--          ¥{{ summaryData.successTranAmount || 0 }}-->
<!--          <span class="card-divider">/</span>-->
<!--          ¥{{ summaryData.totalTranAmount || 0 }}-->
<!--        </div>-->
<!--      </el-card>-->
<!--    </el-col>-->
<!--  </el-row>-->
<!--  <div style="display: flex; justify-content: space-between;">-->
<!--    <div id="saleFunnelChart" style="width: 48%; height: 600px;">-->
<!--      销售漏斗图渲染在此处-->
<!--    </div>-->
<!--    <div id="sourcePieChart" style="width: 48%; height: 600px;">-->
<!--      线索来源饼图渲染在此处-->
<!--    </div>-->
<!--  </div>-->
<!--  <div id="marketActivitiesBarChart" style="width: 100%; height: 300px; margin-top: 20px;">-->
<!--    市场活动柱状图渲染在此处-->
<!--  </div>-->
<!--  <div>-->
<!--    <el-date-picker-->
<!--        v-model="month"-->
<!--        type="month"-->
<!--        format="YYYY年MM月"-->
<!--        value-format="YYYY-MM"-->
<!--        placeholder="Pick a month"-->
<!--        class="chart-date-picker"-->
<!--    />-->
<!--    <div id="clueLineChart" style="width: 100%; height: 300px; margin-top: 20px;">-->
<!--      线索数据统计折线图渲染在此处-->
<!--    </div>-->
<!--  </div>-->


<!--</template>-->

<!--<style scoped>-->
<!--/* 容器样式 */-->
<!--.stat-cards-container {-->
<!--  margin: 10px 0;-->
<!--}-->

<!--/* 卡片统一样式 */-->
<!--.stat-card {-->
<!--  border-radius: 8px;-->
<!--  border-top: 3px solid var(&#45;&#45;el-color-primary);-->
<!--  transition: all 0.3s ease;-->
<!--  height: 120px;-->
<!--}-->

<!--.stat-card:hover {-->
<!--  transform: translateY(-3px);-->
<!--  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);-->
<!--}-->

<!--/* 卡片头部 */-->
<!--.card-header {-->
<!--  display: flex;-->
<!--  align-items: center;-->
<!--  margin-bottom: 16px;-->
<!--  color: var(&#45;&#45;el-text-color-secondary);-->
<!--}-->

<!--.card-header .el-icon {-->
<!--  margin-right: 8px;-->
<!--  font-size: 18px;-->
<!--}-->

<!--/* 数值显示 */-->
<!--.card-value {-->
<!--  font-size: 24px;-->
<!--  font-weight: bold;-->
<!--  color: var(&#45;&#45;el-text-color-primary);-->
<!--}-->

<!--.card-divider {-->
<!--  color: var(&#45;&#45;el-text-color-placeholder);-->
<!--  margin: 0 4px;-->
<!--  font-weight: normal;-->
<!--}-->

<!--</style>-->

