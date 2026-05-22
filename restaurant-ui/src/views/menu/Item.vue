<template>
  <el-card>
    <div slot="header" style="display:flex;justify-content:space-between">
      <span>菜品管理</span>
      <el-button type="primary" size="small" @click="handleAdd">新增菜品</el-button>
    </div>
    <el-form :inline="true" style="margin-bottom:15px">
      <el-form-item><el-select v-model="search.categoryId" placeholder="选择分类" clearable @change="loadData"><el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" /></el-select></el-form-item>
      <el-form-item><el-input v-model="search.name" placeholder="菜品名称" clearable @clear="loadData" /></el-form-item>
      <el-form-item><el-button type="primary" @click="loadData">搜索</el-button></el-form-item>
    </el-form>
    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column prop="name" label="菜品名称" />
      <el-table-column prop="code" label="编码" width="100" />
      <el-table-column prop="price" label="售价" width="80" />
      <el-table-column prop="cost" label="成本" width="80" />
      <el-table-column prop="unit" label="单位" width="60" />
      <el-table-column prop="status" label="状态" width="80">
        <template slot-scope="scope"><el-tag :type="scope.row.status===1?'success':'danger'">{{ scope.row.status===1?'在售':'停售' }}</el-tag></template>
      </el-table-column>
      <el-table-column prop="isRecommend" label="推荐" width="60">
        <template slot-scope="scope">{{ scope.row.isRecommend===1?'是':'否' }}</template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template slot-scope="scope">
          <el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button>
          <el-button size="mini" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination style="margin-top:15px;text-align:right" :current-page="page.current" :page-size="page.size" :total="page.total" @current-change="loadData" />
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="500px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="分类"><el-select v-model="form.categoryId"><el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" /></el-select></el-form-item>
        <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="编码"><el-input v-model="form.code" /></el-form-item>
        <el-form-item label="售价"><el-input-number v-model="form.price" :precision="2" :min="0" /></el-form-item>
        <el-form-item label="成本"><el-input-number v-model="form.cost" :precision="2" :min="0" /></el-form-item>
        <el-form-item label="单位"><el-input v-model="form.unit" /></el-form-item>
        <el-form-item label="描述"><el-input v-model="form.description" type="textarea" /></el-form-item>
        <el-form-item label="状态"><el-switch v-model="form.status" :active-value="1" :inactive-value="0" /></el-form-item>
        <el-form-item label="推荐"><el-switch v-model="form.isRecommend" :active-value="1" :inactive-value="0" /></el-form-item>
      </el-form>
      <span slot="footer"><el-button @click="dialogVisible=false">取消</el-button><el-button type="primary" @click="handleSave">确定</el-button></span>
    </el-dialog>
  </el-card>
</template>

<script>
import { getMenuItemPage, addMenuItem, updateMenuItem, deleteMenuItem, getMenuCategoryList } from '@/api'
export default {
  data() {
    return { tableData: [], categories: [], search: { categoryId: null, name: '' }, page: { current: 1, size: 10, total: 0 }, dialogVisible: false, dialogTitle: '', form: {} }
  },
  created() { this.loadData(); this.loadCategories() },
  methods: {
    loadCategories() { getMenuCategoryList().then(res => { this.categories = res.data }) },
    loadData(current) {
      if (current) this.page.current = current
      getMenuItemPage({ current: this.page.current, size: this.page.size, ...this.search }).then(res => {
        this.tableData = res.data.records; this.page.total = res.data.total
      })
    },
    handleAdd() { this.form = { categoryId: null, name: '', code: '', price: 0, cost: 0, unit: '份', description: '', status: 1, isRecommend: 0 }; this.dialogTitle = '新增菜品'; this.dialogVisible = true },
    handleEdit(row) { this.form = { ...row }; this.dialogTitle = '编辑菜品'; this.dialogVisible = true },
    handleSave() {
      const fn = this.form.id ? updateMenuItem : addMenuItem
      fn(this.form).then(() => { this.dialogVisible = false; this.loadData(); this.$message.success('操作成功') })
    },
    handleDelete(id) { this.$confirm('确认删除?', '提示', { type: 'warning' }).then(() => deleteMenuItem(id).then(() => { this.loadData(); this.$message.success('删除成功') })) }
  }
}
</script>
