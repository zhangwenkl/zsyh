<template>
  <el-card>
    <div slot="header" style="display:flex;justify-content:space-between"><span>桌台管理</span><el-button type="primary" size="small" @click="handleAdd">新增桌台</el-button></div>
    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="tableNo" label="桌号" /><el-table-column prop="area" label="区域" /><el-table-column prop="seatCount" label="座位数" width="80" />
      <el-table-column prop="status" label="状态" width="80"><template slot-scope="scope"><el-tag :type="['success','warning','info'][scope.row.status]">{{ ['空闲','使用中','预留'][scope.row.status] }}</el-tag></template></el-table-column>
      <el-table-column label="操作" width="150"><template slot-scope="scope"><el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button><el-button size="mini" type="danger" @click="handleDelete(scope.row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <el-pagination style="margin-top:15px;text-align:right" :current-page="page.current" :page-size="page.size" :total="page.total" @current-change="loadData" />
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="400px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="桌号"><el-input v-model="form.tableNo" /></el-form-item><el-form-item label="区域"><el-input v-model="form.area" /></el-form-item><el-form-item label="座位数"><el-input-number v-model="form.seatCount" :min="1" /></el-form-item><el-form-item label="状态"><el-select v-model="form.status"><el-option label="空闲" :value="0" /><el-option label="使用中" :value="1" /><el-option label="预留" :value="2" /></el-select></el-form-item>
      </el-form>
      <span slot="footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="handleSave">确定</el-button></span>
    </el-dialog>
  </el-card>
</template>
<script>
import { getTablePage, addTable, updateTable, deleteTable } from '@/api'
export default { data() { return { tableData: [], page: { current: 1, size: 10, total: 0 }, dialogVisible: false, dialogTitle: '', form: {} } }, created() { this.loadData() }, methods: { loadData(c) { if(c) this.page.current=c; getTablePage({current:this.page.current,size:this.page.size}).then(r=>{this.tableData=r.data.records;this.page.total=r.data.total}) }, handleAdd() { this.form={tableNo:'',area:'',seatCount:4,status:0}; this.dialogTitle='新增桌台'; this.dialogVisible=true }, handleEdit(r) { this.form={...r}; this.dialogTitle='编辑桌台'; this.dialogVisible=true }, handleSave() { (this.form.id?updateTable:addTable)(this.form).then(()=>{this.dialogVisible=false;this.loadData();this.$message.success('操作成功')}) }, handleDelete(id) { this.$confirm('确认删除?','提示',{type:'warning'}).then(()=>deleteTable(id).then(()=>{this.loadData();this.$message.success('删除成功')})) } } }
</script>
