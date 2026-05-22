<template>
  <el-card>
    <div slot="header" style="display:flex;justify-content:space-between"><span>促销管理</span><el-button type="primary" size="small" @click="handleAdd">新增促销</el-button></div>
    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="name" label="活动名称" /><el-table-column prop="type" label="类型" width="80"><template slot-scope="scope">{{ ['','折扣','满减','优惠券'][scope.row.type] }}</template></el-table-column><el-table-column prop="discountValue" label="优惠值" /><el-table-column prop="minAmount" label="最低消费" /><el-table-column prop="startTime" label="开始时间" width="110" /><el-table-column prop="endTime" label="结束时间" width="110" />
      <el-table-column prop="status" label="状态" width="80"><template slot-scope="scope"><el-tag :type="scope.row.status===1?'success':'info'">{{ scope.row.status===1?'启用':'禁用' }}</el-tag></template></el-table-column>
      <el-table-column label="操作" width="150"><template slot-scope="scope"><el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button><el-button size="mini" type="danger" @click="handleDelete(scope.row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <el-pagination style="margin-top:15px;text-align:right" :current-page="page.current" :page-size="page.size" :total="page.total" @current-change="loadData" />
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="400px">
      <el-form :model="form" label-width="80px"><el-form-item label="名称"><el-input v-model="form.name" /></el-form-item><el-form-item label="类型"><el-select v-model="form.type"><el-option label="折扣" :value="1" /><el-option label="满减" :value="2" /><el-option label="优惠券" :value="3" /></el-select></el-form-item><el-form-item label="优惠值"><el-input-number v-model="form.discountValue" :precision="2" :min="0" /></el-form-item><el-form-item label="最低消费"><el-input-number v-model="form.minAmount" :precision="2" :min="0" /></el-form-item><el-form-item label="开始"><el-date-picker v-model="form.startTime" type="date" value-format="yyyy-MM-dd" /></el-form-item><el-form-item label="结束"><el-date-picker v-model="form.endTime" type="date" value-format="yyyy-MM-dd" /></el-form-item></el-form>
      <span slot="footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="handleSave">确定</el-button></span>
    </el-dialog>
  </el-card>
</template>
<script>
import { getPromotionPage, addPromotion, updatePromotion, deletePromotion } from '@/api'
export default { data() { return { tableData: [], page: {current:1,size:10,total:0}, dialogVisible:false, dialogTitle:'', form:{} } }, created() { this.loadData() }, methods: { loadData(c) { if(c) this.page.current=c; getPromotionPage({current:this.page.current,size:this.page.size}).then(r=>{this.tableData=r.data.records;this.page.total=r.data.total}) }, handleAdd() { this.form={name:'',type:1,discountValue:0,minAmount:0,startTime:'',endTime:'',status:1}; this.dialogTitle='新增促销'; this.dialogVisible=true }, handleEdit(r) { this.form={...r}; this.dialogTitle='编辑促销'; this.dialogVisible=true }, handleSave() { (this.form.id?updatePromotion:addPromotion)(this.form).then(()=>{this.dialogVisible=false;this.loadData();this.$message.success('操作成功')}) }, handleDelete(id) { this.$confirm('确认删除?','提示',{type:'warning'}).then(()=>deletePromotion(id).then(()=>{this.loadData();this.$message.success('删除成功')})) } } }
</script>
