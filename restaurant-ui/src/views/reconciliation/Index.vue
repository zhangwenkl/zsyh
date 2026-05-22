<template>
  <el-card>
    <div slot="header" style="display:flex;justify-content:space-between"><span>对账管理</span><el-button type="primary" size="small" @click="handleAdd">新建对账</el-button></div>
    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="period" label="对账周期" /><el-table-column prop="totalRevenue" label="总收入" /><el-table-column prop="totalCost" label="总成本" /><el-table-column prop="totalExpense" label="总费用" /><el-table-column prop="netProfit" label="净利润" />
      <el-table-column prop="status" label="状态" width="80"><template slot-scope="scope"><el-tag :type="scope.row.status===1?'success':'warning'">{{ scope.row.status===1?'已审核':'待审核' }}</el-tag></template></el-table-column>
      <el-table-column label="操作" width="100"><template slot-scope="scope"><el-button size="mini" v-if="scope.row.status===0" type="success" @click="handleAudit(scope.row)">审核</el-button></template></el-table-column>
    </el-table>
    <el-pagination style="margin-top:15px;text-align:right" :current-page="page.current" :page-size="page.size" :total="page.total" @current-change="loadData" />
    <el-dialog title="新建对账" :visible.sync="dialogVisible" width="400px">
      <el-form :model="form" label-width="80px"><el-form-item label="周期"><el-input v-model="form.period" placeholder="如:2024-01" /></el-form-item><el-form-item label="总收入"><el-input-number v-model="form.totalRevenue" :precision="2" /></el-form-item><el-form-item label="总成本"><el-input-number v-model="form.totalCost" :precision="2" /></el-form-item><el-form-item label="总费用"><el-input-number v-model="form.totalExpense" :precision="2" /></el-form-item></el-form>
      <span slot="footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="handleSave">确定</el-button></span>
    </el-dialog>
  </el-card>
</template>
<script>
import { getReconciliationPage, addReconciliation, updateReconciliation } from '@/api'
export default { data() { return { tableData: [], page: {current:1,size:10,total:0}, dialogVisible:false, form:{} } }, created() { this.loadData() }, methods: { loadData(c) { if(c) this.page.current=c; getReconciliationPage({current:this.page.current,size:this.page.size}).then(r=>{this.tableData=r.data.records;this.page.total=r.data.total}) }, handleAdd() { this.form={period:'',totalRevenue:0,totalCost:0,totalExpense:0}; this.dialogVisible=true }, handleSave() { this.form.netProfit=this.form.totalRevenue-this.form.totalCost-this.form.totalExpense; this.form.status=0; addReconciliation(this.form).then(()=>{this.dialogVisible=false;this.loadData();this.$message.success('操作成功')}) }, handleAudit(r) { updateReconciliation({...r,status:1}).then(()=>{this.loadData();this.$message.success('审核通过')}) } } }
</script>
