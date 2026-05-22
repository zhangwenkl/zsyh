import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue')
  },
  {
    path: '/',
    component: () => import('@/views/Layout.vue'),
    redirect: '/dashboard',
    children: [
      { path: 'dashboard', name: 'Dashboard', component: () => import('@/views/dashboard/Index.vue'), meta: { title: '首页概览' } },
      { path: 'menu/category', name: 'MenuCategory', component: () => import('@/views/menu/Category.vue'), meta: { title: '菜品分类' } },
      { path: 'menu/item', name: 'MenuItem', component: () => import('@/views/menu/Item.vue'), meta: { title: '菜品管理' } },
      { path: 'order', name: 'Order', component: () => import('@/views/order/Index.vue'), meta: { title: '订单管理' } },
      { path: 'table', name: 'Table', component: () => import('@/views/table/Index.vue'), meta: { title: '桌台管理' } },
      { path: 'member', name: 'Member', component: () => import('@/views/member/Index.vue'), meta: { title: '会员管理' } },
      { path: 'staff', name: 'Staff', component: () => import('@/views/staff/Index.vue'), meta: { title: '员工管理' } },
      { path: 'inventory', name: 'Inventory', component: () => import('@/views/inventory/Index.vue'), meta: { title: '库存管理' } },
      { path: 'cost', name: 'Cost', component: () => import('@/views/cost/Index.vue'), meta: { title: '成本控制' } },
      { path: 'reconciliation', name: 'Reconciliation', component: () => import('@/views/reconciliation/Index.vue'), meta: { title: '对账管理' } },
      { path: 'profit', name: 'Profit', component: () => import('@/views/profit/Index.vue'), meta: { title: '利润管理' } },
      { path: 'promotion', name: 'Promotion', component: () => import('@/views/promotion/Index.vue'), meta: { title: '促销管理' } },
      { path: 'supplier', name: 'Supplier', component: () => import('@/views/supplier/Index.vue'), meta: { title: '供应商管理' } },
      { path: 'report', name: 'Report', component: () => import('@/views/report/Index.vue'), meta: { title: '报表统计' } }
    ]
  }
]

const router = new VueRouter({
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path !== '/login' && !token) {
    next('/login')
  } else {
    next()
  }
})

export default router
