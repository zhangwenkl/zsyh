<template>
  <el-card>
    <div slot="header" style="display:flex;justify-content:space-between"><span>库存管理</span><div><el-button type="warning" size="small" @click="showWarning">库存预警</el-button><el-button type="primary" size="small" @click="handleAdd">新增食材</el-button></div></div>
    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="materialName" label="食材名称" /><el-table-column prop="unit" label="单位" width="60" /><el-table-column prop="quantity" label="库存量" /><el-table-column prop="minQuantity" label="最低库存" /><el-table-column prop="unitPrice" label="单价" />
      <el-table-column label="操作" width="200"><template slot-scope="scope"><el-button size="mini" type="success" @click="handleIn(scope.row)">入库</el-button><el-button size="mini" type="warning" @click="handleOut(scope.row)">出库</el-button><el-button size="mini" type="danger" @click="handleDelete(scope.row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <el-pagination style="margin-top:15px;text-align:right" :current-page="page.current" :page-size="page.size" :total="page.total" @current-change="loadData" />
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="400px">
      <el-form :model="form" label-width="80px">
        <template v-if="form.type==='in'||form.type==='out'"><el-form-item label="数量"><el-input-number v-model="form.quantity" :min="0" :precision="2" /></el-form-item><el-form-item label="单价"><el-input-number v-model="form.unitPrice" :min="0" :precision="2" /></el-form-item><el-form-item label="备注"><el-input v-model="form.remark" /></el-form-item></template>
        <template v-else><el-form-item label="名称"><el-input v-model="form.materialName" /></el-form-item><el-form-item label="单位"><el-input v-model="form.unit" /></el-form-item><el-form-item label="最低库存"><el-input-number v-model="form.minQuantity" :min="0" /></el-form-item><el-form-item label="单价"><el-input-number v-model="form.unitPrice" :min="0" :precision="2" /></el-form-item></template>
      </el-form>
      <span slot="footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="handleSave">确定</el-button></span>
    </el-dialog>
  </el-card>
</template>
<script>
import { getInventoryPage, getInventoryWarning, addInventory, updateInventory, deleteInventory, addInventoryRecord } from '@/api'
export default { data() { return { tableData: [], page: {current:1,size:10,total:0}, dialogVisible:false, dialogTitle:'', form:{} } }, created() { this.loadData() }, methods: { loadData(c) { if(c) this.page.current=c; getInventoryPage({current:this.page.current,size:this.page.size}).then(r=>{this.tableData=r.data.records;this.page.total=r.data.total}) }, showWarning() { getInventoryWarning().then(r=>{this.tableData=r.data;this.$message.warning('共'+r.data.length+'项库存预警')}) }, handleAdd() { this.form={materialName:'',unit:'kg',minQuantity:0,unitPrice:0}; this.dialogTitle='新增食材'; this.dialogVisible=true }, handleIn(r) { this.form={inventoryId:r.id,type:'in',quantity:0,unitPrice:r.unitPrice,remark:''}; this.dialogTitle='入库'; this.dialogVisible=true }, handleOut(r) { this.form={inventoryId:r.id,type:'out',quantity:0,unitPrice:r.unitPrice,remark:''}; this.dialogTitle='出库'; this.dialogVisible=true }, handleSave() { if(this.form.type==='in'||this.form.type==='out') { addInventoryRecord({inventoryId:this.form.inventoryId,type:this.form.type==='in'?1:2,quantity:this.form.quantity,unitPrice:this.form.unitPrice,totalAmount:this.form.quantity*this.form.unitPrice,remark:this.form.remark}).then(()=>{this.dialogVisible=false;this.loadData();this.$message.success('操作成功')}) } else { addInventory(this.form).then(()=>{this.dialogVisible=false;this.loadData();this.$message.success('操作成功')}) } }, handleDelete(id) { this.$confirm('确认删除?','提示',{type:'warning'}).then(()=>deleteInventory(id).then(()=>{this.loadData();this.$message.success('删除成功')})) } } }
</script>
