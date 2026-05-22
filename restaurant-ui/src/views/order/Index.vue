<template>
  <el-card>
    <div slot="header" style="display:flex;justify-content:space-between">
      <span>订单管理</span>
      <el-button type="primary" size="small" @click="handleCreate">新建订单</el-button>
    </div>
    <el-form :inline="true" style="margin-bottom:15px">
      <el-form-item><el-select v-model="search.orderStatus" placeholder="订单状态" clearable @change="loadData">
        <el-option label="待支付" :value="0" /><el-option label="已支付" :value="1" /><el-option label="已完成" :value="2" /><el-option label="已取消" :value="3" />
      </el-select></el-form-item>
      <el-form-item><el-button type="primary" @click="loadData">搜索</el-button></el-form-item>
    </el-form>
    <el-table :data="tableData" border stripe>
      <el-table-column prop="orderNo" label="订单号" width="180" />
      <el-table-column prop="totalAmount" label="总金额" width="100" />
      <el-table-column prop="discountAmount" label="优惠" width="80" />
      <el-table-column prop="actualAmount" label="实收" width="100" />
      <el-table-column prop="orderStatus" label="状态" width="80">
        <template slot-scope="scope"><el-tag :type="['warning','success','info','danger'][scope.row.orderStatus]">{{ ['待支付','已支付','已完成','已取消'][scope.row.orderStatus] }}</el-tag></template>
      </el-table-column>
      <el-table-column prop="payMethod" label="支付方式" width="100" />
      <el-table-column prop="createTime" label="下单时间" width="160" />
      <el-table-column label="操作" width="200">
        <template slot-scope="scope">
          <el-button size="mini" @click="viewDetail(scope.row)">详情</el-button>
          <el-button size="mini" type="success" v-if="scope.row.orderStatus===0" @click="payOrder(scope.row.id)">支付</el-button>
          <el-button size="mini" type="info" v-if="scope.row.orderStatus===1" @click="completeOrder(scope.row.id)">完成</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination style="margin-top:15px;text-align:right" :current-page="page.current" :page-size="page.size" :total="page.total" @current-change="loadData" />
  </el-card>
</template>

<script>
import { getOrderPage, updateOrderStatus } from '@/api'
export default {
  data() {
    return { tableData: [], search: { orderStatus: null }, page: { current: 1, size: 10, total: 0 } }
  },
  created() { this.loadData() },
  methods: {
    loadData(current) {
      if (current) this.page.current = current
      getOrderPage({ current: this.page.current, size: this.page.size, ...this.search }).then(res => {
        this.tableData = res.data.records; this.page.total = res.data.total
      })
    },
    handleCreate() { this.$message.info('请先选择桌台进行点餐') },
    viewDetail(row) { this.$message.info('订单详情：' + row.orderNo) },
    payOrder(id) { updateOrderStatus(id, 1).then(() => { this.loadData(); this.$message.success('支付成功') }) },
    completeOrder(id) { updateOrderStatus(id, 2).then(() => { this.loadData(); this.$message.success('订单已完成') }) }
  }
}
</script>
