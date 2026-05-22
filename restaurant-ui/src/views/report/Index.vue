<template>
  <el-card>
    <div slot="header">报表统计</div>
    <el-form :inline="true" style="margin-bottom:15px"><el-form-item label="起始日期"><el-date-picker v-model="startDate" type="date" value-format="yyyy-MM-dd" /></el-form-item><el-form-item label="结束日期"><el-date-picker v-model="endDate" type="date" value-format="yyyy-MM-dd" /></el-form-item><el-form-item><el-button type="primary" @click="loadData">查询</el-button></el-form-item></el-form>
    <el-row :gutter="20">
      <el-col :span="12"><el-card><div slot="header">日报表</div>
        <el-table :data="tableData" border stripe size="small">
          <el-table-column prop="reportDate" label="日期" /><el-table-column prop="orderCount" label="订单数" width="70" /><el-table-column prop="totalRevenue" label="收入" /><el-table-column prop="netProfit" label="净利润" /><el-table-column prop="customerCount" label="客流" width="60" />
        </el-table>
      </el-card></el-col>
      <el-col :span="12"><el-card><div slot="header">收入利润走势</div><div ref="chart" style="height:350px"></div></el-card></el-col>
    </el-row>
  </el-card>
</template>
<script>
import * as echarts from 'echarts'
import { getDailyReportPage } from '@/api'
export default { data() { return { tableData: [], startDate: '', endDate: '', page: {current:1,size:10,total:0} } }, created() { this.loadData() }, mounted() { this.initChart() }, methods: { loadData(c) { if(c) this.page.current=c; getDailyReportPage({current:this.page.current,size:this.page.size,startDate:this.startDate,endDate:this.endDate}).then(r=>{this.tableData=r.data.records;this.page.total=r.data.total}) }, initChart() { const c=echarts.init(this.$refs.chart); c.setOption({ tooltip:{trigger:'axis'}, legend:{data:['收入','利润']}, xAxis:{type:'category',data:['周一','周二','周三','周四','周五','周六','周日']}, yAxis:{type:'value'}, series:[{name:'收入',data:[15200,18400,16800,20100,22500,28300,24600],type:'line',smooth:true},{name:'利润',data:[5800,7200,6500,8100,9200,11800,10200],type:'line',smooth:true}]}) } } }
</script>
