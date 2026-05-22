<template>
  <el-container style="height:100vh">
    <el-aside width="220px" style="background:#304156">
      <div style="height:60px;line-height:60px;text-align:center;color:#fff;font-size:18px;font-weight:bold">餐饮管理系统</div>
      <el-menu :default-active="$route.path" router background-color="#304156" text-color="#bfcbd9" active-text-color="#409EFF">
        <el-menu-item index="/dashboard"><i class="el-icon-s-home"></i>首页概览</el-menu-item>
        <el-submenu index="menu">
          <template slot="title"><i class="el-icon-food"></i>菜单管理</template>
          <el-menu-item index="/menu/category">菜品分类</el-menu-item>
          <el-menu-item index="/menu/item">菜品管理</el-menu-item>
        </el-submenu>
        <el-menu-item index="/order"><i class="el-icon-s-order"></i>点餐管理</el-menu-item>
        <el-menu-item index="/table"><i class="el-icon-office-building"></i>桌台管理</el-menu-item>
        <el-menu-item index="/member"><i class="el-icon-user-solid"></i>会员管理</el-menu-item>
        <el-menu-item index="/staff"><i class="el-icon-s-custom"></i>员工管理</el-menu-item>
        <el-submenu index="finance">
          <template slot="title"><i class="el-icon-s-finance"></i>财务管理</template>
          <el-menu-item index="/cost">成本控制</el-menu-item>
          <el-menu-item index="/reconciliation">对账管理</el-menu-item>
          <el-menu-item index="/profit">利润管理</el-menu-item>
        </el-submenu>
        <el-menu-item index="/inventory"><i class="el-icon-goods"></i>库存管理</el-menu-item>
        <el-menu-item index="/supplier"><i class="el-icon-truck"></i>供应商</el-menu-item>
        <el-menu-item index="/promotion"><i class="el-icon-present"></i>促销管理</el-menu-item>
        <el-menu-item index="/report"><i class="el-icon-s-data"></i>报表统计</el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header style="display:flex;justify-content:space-between;align-items:center;border-bottom:1px solid #eee">
        <span style="font-size:16px;font-weight:bold">{{ $route.meta.title }}</span>
        <el-button type="text" @click="handleLogout">退出登录</el-button>
      </el-header>
      <el-main style="background:#f0f2f5">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
export default {
  methods: {
    handleLogout() {
      this.$store.dispatch('logout')
      this.$router.push('/login')
    }
  }
}
</script>

<style>
.el-aside .el-menu { border-right: none; }
</style>
