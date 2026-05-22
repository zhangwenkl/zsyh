<template>
  <div>
    <el-row :gutter="20">
      <el-col :span="6" v-for="item in stats" :key="item.title">
        <el-card shadow="hover" style="margin-bottom:20px">
          <div style="text-align:center">
            <div style="font-size:28px;color:#409EFF;font-weight:bold">{{ item.value }}</div>
            <div style="margin-top:8px;color:#999">{{ item.title }}</div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card><div slot="header">今日销售趋势</div><div ref="chart1" style="height:300px"></div></el-card>
      </el-col>
      <el-col :span="12">
        <el-card><div slot="header">菜品销售排行</div><div ref="chart2" style="height:300px"></div></el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import * as echarts from 'echarts'
export default {
  data() {
    return {
      stats: [
        { title: '今日营业额', value: '¥12,580' },
        { title: '今日订单数', value: '86' },
        { title: '今日客流量', value: '128' },
        { title: '库存预警', value: '5' }
      ]
    }
  },
  mounted() {
    this.initChart1()
    this.initChart2()
  },
  methods: {
    initChart1() {
      const chart = echarts.init(this.$refs.chart1)
      chart.setOption({
        tooltip: { trigger: 'axis' },
        xAxis: { type: 'category', data: ['8:00','10:00','12:00','14:00','16:00','18:00','20:00','22:00'] },
        yAxis: { type: 'value' },
        series: [{ data: [120,200,1800,800,300,2200,1500,600], type: 'line', smooth: true, areaStyle: {} }]
      })
    },
    initChart2() {
      const chart = echarts.init(this.$refs.chart2)
      chart.setOption({
        tooltip: { trigger: 'axis' },
        xAxis: { type: 'value' },
        yAxis: { type: 'category', data: ['红烧肉','宫保鸡丁','鱼香肉丝','麻婆豆腐','回锅肉'] },
        series: [{ data: [38,45,52,61,78], type: 'bar' }]
      })
    }
  }
}
</script>
