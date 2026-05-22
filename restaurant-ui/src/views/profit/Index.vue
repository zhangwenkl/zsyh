<template>
  <el-card>
    <div slot="header">利润管理</div>
    <el-row :gutter="20" style="margin-bottom:20px">
      <el-col :span="6"><el-card shadow="hover"><div style="text-align:center"><div style="font-size:24px;color:#67C23A">¥{{ profitData.totalRevenue }}</div><div style="color:#999;margin-top:5px">总收入</div></div></el-card></el-col>
      <el-col :span="6"><el-card shadow="hover"><div style="text-align:center"><div style="font-size:24px;color:#F56C6C">¥{{ profitData.totalCost }}</div><div style="color:#999;margin-top:5px">总成本</div></div></el-card></el-col>
      <el-col :span="6"><el-card shadow="hover"><div style="text-align:center"><div style="font-size:24px;color:#E6A23C">¥{{ profitData.totalExpense }}</div><div style="color:#999;margin-top:5px">总费用</div></div></el-card></el-col>
      <el-col :span="6"><el-card shadow="hover"><div style="text-align:center"><div style="font-size:24px;color:#409EFF">¥{{ profitData.netProfit }}</div><div style="color:#999;margin-top:5px">净利润</div></div></el-card></el-col>
    </el-row>
    <el-card><div slot="header">利润趋势</div><div ref="chart" style="height:350px"></div></el-card>
  </el-card>
</template>
<script>
import * as echarts from 'echarts'
export default { data() { return { profitData: { totalRevenue: '125,800', totalCost: '52,300', totalExpense: '18,600', netProfit: '54,900' } } }, mounted() { this.initChart() }, methods: { initChart() { const c=echarts.init(this.$refs.chart); c.setOption({ tooltip:{trigger:'axis'}, legend:{data:['收入','成本','费用','利润']}, xAxis:{type:'category',data:['1月','2月','3月','4月','5月','6月']}, yAxis:{type:'value'}, series:[{name:'收入',data:[98000,102000,115000,108000,125000,125800],type:'bar'},{name:'成本',data:[40000,42000,48000,45000,51000,52300],type:'bar'},{name:'费用',data:[15000,16000,17000,16500,18000,18600],type:'bar'},{name:'利润',data:[43000,44000,50000,46500,56000,54900],type:'line'}]}) } } }
</script>
