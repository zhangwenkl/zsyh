<template>
  <el-card>
    <div slot="header" style="display:flex;justify-content:space-between">
      <span>菜品分类</span>
      <el-button type="primary" size="small" @click="handleAdd">新增分类</el-button>
    </div>
    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="分类名称" />
      <el-table-column prop="sortOrder" label="排序" width="80" />
      <el-table-column prop="status" label="状态" width="80">
        <template slot-scope="scope"><el-tag :type="scope.row.status===1?'success':'danger'">{{ scope.row.status===1?'启用':'禁用' }}</el-tag></template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template slot-scope="scope">
          <el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button>
          <el-button size="mini" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination style="margin-top:15px;text-align:right" :current-page="page.current" :page-size="page.size" :total="page.total" @current-change="loadData" />
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="400px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="排序"><el-input-number v-model="form.sortOrder" :min="0" /></el-form-item>
        <el-form-item label="状态"><el-switch v-model="form.status" :active-value="1" :inactive-value="0" /></el-form-item>
      </el-form>
      <span slot="footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="handleSave">确定</el-button></span>
    </el-dialog>
  </el-card>
</template>

<script>
import { getMenuCategoryPage, addMenuCategory, updateMenuCategory, deleteMenuCategory } from '@/api'
export default {
  data() {
    return { tableData: [], page: { current: 1, size: 10, total: 0 }, dialogVisible: false, dialogTitle: '', form: {} }
  },
  created() { this.loadData() },
  methods: {
    loadData(current) {
      if (current) this.page.current = current
      getMenuCategoryPage({ current: this.page.current, size: this.page.size }).then(res => {
        this.tableData = res.data.records
        this.page.total = res.data.total
      })
    },
    handleAdd() { this.form = { name: '', sortOrder: 0, status: 1 }; this.dialogTitle = '新增分类'; this.dialogVisible = true },
    handleEdit(row) { this.form = { ...row }; this.dialogTitle = '编辑分类'; this.dialogVisible = true },
    handleSave() {
      const fn = this.form.id ? updateMenuCategory : addMenuCategory
      fn(this.form).then(() => { this.dialogVisible = false; this.loadData(); this.$message.success('操作成功') })
    },
    handleDelete(id) { this.$confirm('确认删除?', '提示', { type: 'warning' }).then(() => deleteMenuCategory(id).then(() => { this.loadData(); this.$message.success('删除成功') })) }
  }
}
</script>
