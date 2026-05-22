import request from '@/utils/request'

export const login = (data) => request.post('/staff/login', data)
export const getStaffPage = (params) => request.get('/staff/page', { params })
export const addStaff = (data) => request.post('/staff', data)
export const updateStaff = (data) => request.put('/staff', data)
export const deleteStaff = (id) => request.delete(`/staff/${id}`)

export const getMenuCategoryPage = (params) => request.get('/menu/category/page', { params })
export const getMenuCategoryList = () => request.get('/menu/category/list')
export const addMenuCategory = (data) => request.post('/menu/category', data)
export const updateMenuCategory = (data) => request.put('/menu/category', data)
export const deleteMenuCategory = (id) => request.delete(`/menu/category/${id}`)

export const getMenuItemPage = (params) => request.get('/menu/item/page', { params })
export const getMenuItemList = (params) => request.get('/menu/item/list', { params })
export const addMenuItem = (data) => request.post('/menu/item', data)
export const updateMenuItem = (data) => request.put('/menu/item', data)
export const deleteMenuItem = (id) => request.delete(`/menu/item/${id}`)

export const getTablePage = (params) => request.get('/table/page', { params })
export const getTableList = () => request.get('/table/list')
export const addTable = (data) => request.post('/table', data)
export const updateTable = (data) => request.put('/table', data)
export const deleteTable = (id) => request.delete(`/table/${id}`)

export const getOrderPage = (params) => request.get('/order/page', { params })
export const getOrderById = (id) => request.get(`/order/${id}`)
export const getOrderItems = (id) => request.get(`/order/${id}/items`)
export const createOrder = (data) => request.post('/order', data)
export const addOrderItem = (data) => request.post('/order/item', data)
export const updateOrder = (data) => request.put('/order', data)
export const updateOrderStatus = (id, status) => request.put(`/order/${id}/status`, null, { params: { orderStatus: status } })

export const getMemberPage = (params) => request.get('/member/page', { params })
export const addMember = (data) => request.post('/member', data)
export const updateMember = (data) => request.put('/member', data)
export const deleteMember = (id) => request.delete(`/member/${id}`)

export const getInventoryPage = (params) => request.get('/inventory/page', { params })
export const getInventoryWarning = () => request.get('/inventory/warning')
export const addInventory = (data) => request.post('/inventory', data)
export const updateInventory = (data) => request.put('/inventory', data)
export const deleteInventory = (id) => request.delete(`/inventory/${id}`)

export const getInventoryRecordPage = (params) => request.get('/inventory/record/page', { params })
export const addInventoryRecord = (data) => request.post('/inventory/record', data)

export const getSupplierPage = (params) => request.get('/supplier/page', { params })
export const addSupplier = (data) => request.post('/supplier', data)
export const updateSupplier = (data) => request.put('/supplier', data)
export const deleteSupplier = (id) => request.delete(`/supplier/${id}`)

export const getCostPage = (params) => request.get('/cost/page', { params })
export const addCost = (data) => request.post('/cost', data)
export const updateCost = (data) => request.put('/cost', data)
export const deleteCost = (id) => request.delete(`/cost/${id}`)

export const getReconciliationPage = (params) => request.get('/reconciliation/page', { params })
export const addReconciliation = (data) => request.post('/reconciliation', data)
export const updateReconciliation = (data) => request.put('/reconciliation', data)

export const getPromotionPage = (params) => request.get('/promotion/page', { params })
export const addPromotion = (data) => request.post('/promotion', data)
export const updatePromotion = (data) => request.put('/promotion', data)
export const deletePromotion = (id) => request.delete(`/promotion/${id}`)

export const getDailyReportPage = (params) => request.get('/report/daily/page', { params })
