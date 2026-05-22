<template>
  <el-card>
    <div slot="header" style="display:flex;justify-content:space-between"><span>会员管理</span><el-button type="primary" size="small" @click="handleAdd">新增会员</el-button></div>
    <el-form :inline="true" style="margin-bottom:15px"><el-form-item><el-input v-model="search.phone" placeholder="手机号" clearable /></el-form-item><el-form-item><el-input v-model="search.name" placeholder="姓名" clearable /></el-form-item><el-form-item><el-button type="primary" @click="loadData">搜索</el-button></el-form-item></el-form>
    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="name" label="姓名" /><el-table-column prop="phone" label="手机号" /><el-table-column prop="level" label="等级" width="60" /><el-table-column prop="balance" label="余额" /><el-table-column prop="points" label="积分" width="80" /><el-table-column prop="totalSpent" label="累计消费" />
      <el-table-column label="操作" width="150"><template slot-scope="scope"><el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button><el-button size="mini" type="danger" @click="handleDelete(scope.row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <el-pagination style="margin-top:15px;text-align:right" :current-page="page.current" :page-size="page.size" :total="page.total" @current-change="loadData" />
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="400px">
      <el-form :model="form" label-width="80px"><el-form-item label="姓名"><el-input v-model="form.name" /></el-form-item><el-form-item label="手机号"><el-input v-model="form.phone" /></el-form-item><el-form-item label="等级"><el-input-number v-model="form.level" :min="1" /></el-form-item><el-form-item label="状态"><el-switch v-model="form.status" :active-value="1" :inactive-value="0" /></el-form-item></el-form>
      <span slot="footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="handleSave">确定</el-button></span>
    </el-dialog>
  </el-card>
</template>
<script>
import { getMemberPage, addMember, updateMember, deleteMember } from '@/api'
export default { data() { return { tableData: [], search: {name:'',phone:''}, page: {current:1,size:10,total:0}, dialogVisible:false, dialogTitle:'', form:{} } }, created() { this.loadData() }, methods: { loadData(c) { if(c) this.page.current=c; getMemberPage({current:this.page.current,size:this.page.size,...this.search}).then(r=>{this.tableData=r.data.records;this.page.total=r.data.total}) }, handleAdd() { this.form={name:'',phone:'',level:1,status:1}; this.dialogTitle='新增会员'; this.dialogVisible=true }, handleEdit(r) { this.form={...r}; this.dialogTitle='编辑会员'; this.dialogVisible=true }, handleSave() { (this.form.id?updateMember:addMember)(this.form).then(()=>{this.dialogVisible=false;this.loadData();this.$message.success('操作成功')}) }, handleDelete(id) { this.$confirm('确认删除?','提示',{type:'warning'}).then(()=>deleteMember(id).then(()=>{this.loadData();this.$message.success('删除成功')})) } } }
</script>
