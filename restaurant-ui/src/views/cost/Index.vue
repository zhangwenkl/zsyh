<template>
  <el-card>
    <div slot="header" style="display:flex;justify-content:space-between"><span>成本控制</span><el-button type="primary" size="small" @click="handleAdd">新增成本</el-button></div>
    <el-form :inline="true" style="margin-bottom:15px"><el-form-item><el-select v-model="search.category" placeholder="费用类别" clearable><el-option label="食材成本" value="FOOD" /><el-option label="人工成本" value="LABOR" /><el-option label="租金水电" value="RENT" /><el-option label="其他费用" value="OTHER" /></el-select></el-form-item><el-form-item><el-button type="primary" @click="loadData">搜索</el-button></el-form-item></el-form>
    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="category" label="类别" /><el-table-column prop="amount" label="金额" /><el-table-column prop="costDate" label="日期" /><el-table-column prop="description" label="描述" />
      <el-table-column label="操作" width="150"><template slot-scope="scope"><el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button><el-button size="mini" type="danger" @click="handleDelete(scope.row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <el-pagination style="margin-top:15px;text-align:right" :current-page="page.current" :page-size="page.size" :total="page.total" @current-change="loadData" />
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="400px">
      <el-form :model="form" label-width="80px"><el-form-item label="类别"><el-select v-model="form.category"><el-option label="食材成本" value="FOOD" /><el-option label="人工成本" value="LABOR" /><el-option label="租金水电" value="RENT" /><el-option label="其他费用" value="OTHER" /></el-select></el-form-item><el-form-item label="金额"><el-input-number v-model="form.amount" :precision="2" :min="0" /></el-form-item><el-form-item label="日期"><el-date-picker v-model="form.costDate" type="date" value-format="yyyy-MM-dd" /></el-form-item><el-form-item label="描述"><el-input v-model="form.description" /></el-form-item></el-form>
      <span slot="footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="handleSave">确定</el-button></span>
    </el-dialog>
  </el-card>
</template>
<script>
import { getCostPage, addCost, updateCost, deleteCost } from '@/api'
export default { data() { return { tableData: [], search: {category:''}, page: {current:1,size:10,total:0}, dialogVisible:false, dialogTitle:'', form:{} } }, created() { this.loadData() }, methods: { loadData(c) { if(c) this.page.current=c; getCostPage({current:this.page.current,size:this.page.size,...this.search}).then(r=>{this.tableData=r.data.records;this.page.total=r.data.total}) }, handleAdd() { this.form={category:'FOOD',amount:0,costDate:'',description:''}; this.dialogTitle='新增成本'; this.dialogVisible=true }, handleEdit(r) { this.form={...r}; this.dialogTitle='编辑成本'; this.dialogVisible=true }, handleSave() { (this.form.id?updateCost:addCost)(this.form).then(()=>{this.dialogVisible=false;this.loadData();this.$message.success('操作成功')}) }, handleDelete(id) { this.$confirm('确认删除?','提示',{type:'warning'}).then(()=>deleteCost(id).then(()=>{this.loadData();this.$message.success('删除成功')})) } } }
</script>
