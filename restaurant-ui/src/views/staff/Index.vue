<template>
  <el-card>
    <div slot="header" style="display:flex;justify-content:space-between"><span>员工管理</span><el-button type="primary" size="small" @click="handleAdd">新增员工</el-button></div>
    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="username" label="用户名" /><el-table-column prop="name" label="姓名" /><el-table-column prop="phone" label="手机号" /><el-table-column prop="role" label="角色" width="100" />
      <el-table-column prop="status" label="状态" width="80"><template slot-scope="scope"><el-tag :type="scope.row.status===1?'success':'danger'">{{ scope.row.status===1?'正常':'禁用' }}</el-tag></template></el-table-column>
      <el-table-column label="操作" width="150"><template slot-scope="scope"><el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button><el-button size="mini" type="danger" @click="handleDelete(scope.row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <el-pagination style="margin-top:15px;text-align:right" :current-page="page.current" :page-size="page.size" :total="page.total" @current-change="loadData" />
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="400px">
      <el-form :model="form" label-width="80px"><el-form-item label="用户名"><el-input v-model="form.username" /></el-form-item><el-form-item label="密码"><el-input v-model="form.password" type="password" show-password /></el-form-item><el-form-item label="姓名"><el-input v-model="form.name" /></el-form-item><el-form-item label="手机号"><el-input v-model="form.phone" /></el-form-item><el-form-item label="角色"><el-select v-model="form.role"><el-option label="管理员" value="ADMIN" /><el-option label="经理" value="MANAGER" /><el-option label="服务员" value="STAFF" /></el-select></el-form-item></el-form>
      <span slot="footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="handleSave">确定</el-button></span>
    </el-dialog>
  </el-card>
</template>
<script>
import { getStaffPage, addStaff, updateStaff, deleteStaff } from '@/api'
export default { data() { return { tableData: [], page: {current:1,size:10,total:0}, dialogVisible:false, dialogTitle:'', form:{} } }, created() { this.loadData() }, methods: { loadData(c) { if(c) this.page.current=c; getStaffPage({current:this.page.current,size:this.page.size}).then(r=>{this.tableData=r.data.records;this.page.total=r.data.total}) }, handleAdd() { this.form={username:'',password:'',name:'',phone:'',role:'STAFF'}; this.dialogTitle='新增员工'; this.dialogVisible=true }, handleEdit(r) { this.form={...r,password:''}; this.dialogTitle='编辑员工'; this.dialogVisible=true }, handleSave() { (this.form.id?updateStaff:addStaff)(this.form).then(()=>{this.dialogVisible=false;this.loadData();this.$message.success('操作成功')}) }, handleDelete(id) { this.$confirm('确认删除?','提示',{type:'warning'}).then(()=>deleteStaff(id).then(()=>{this.loadData();this.$message.success('删除成功')})) } } }
</script>
