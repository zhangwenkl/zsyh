<template>
  <el-card>
    <div slot="header" style="display:flex;justify-content:space-between"><span>供应商管理</span><el-button type="primary" size="small" @click="handleAdd">新增供应商</el-button></div>
    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="name" label="名称" /><el-table-column prop="contactPerson" label="联系人" /><el-table-column prop="phone" label="电话" /><el-table-column prop="address" label="地址" />
      <el-table-column label="操作" width="150"><template slot-scope="scope"><el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button><el-button size="mini" type="danger" @click="handleDelete(scope.row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <el-pagination style="margin-top:15px;text-align:right" :current-page="page.current" :page-size="page.size" :total="page.total" @current-change="loadData" />
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="400px">
      <el-form :model="form" label-width="80px"><el-form-item label="名称"><el-input v-model="form.name" /></el-form-item><el-form-item label="联系人"><el-input v-model="form.contactPerson" /></el-form-item><el-form-item label="电话"><el-input v-model="form.phone" /></el-form-item><el-form-item label="地址"><el-input v-model="form.address" /></el-form-item></el-form>
      <span slot="footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="handleSave">确定</el-button></span>
    </el-dialog>
  </el-card>
</template>
<script>
import { getSupplierPage, addSupplier, updateSupplier, deleteSupplier } from '@/api'
export default { data() { return { tableData: [], page: {current:1,size:10,total:0}, dialogVisible:false, dialogTitle:'', form:{} } }, created() { this.loadData() }, methods: { loadData(c) { if(c) this.page.current=c; getSupplierPage({current:this.page.current,size:this.page.size}).then(r=>{this.tableData=r.data.records;this.page.total=r.data.total}) }, handleAdd() { this.form={name:'',contactPerson:'',phone:'',address:''}; this.dialogTitle='新增供应商'; this.dialogVisible=true }, handleEdit(r) { this.form={...r}; this.dialogTitle='编辑供应商'; this.dialogVisible=true }, handleSave() { (this.form.id?updateSupplier:addSupplier)(this.form).then(()=>{this.dialogVisible=false;this.loadData();this.$message.success('操作成功')}) }, handleDelete(id) { this.$confirm('确认删除?','提示',{type:'warning'}).then(()=>deleteSupplier(id).then(()=>{this.loadData();this.$message.success('删除成功')})) } } }
</script>
