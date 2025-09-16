import { createRouter, createWebHistory } from 'vue-router'
import ProductView from '../views/ProductView.vue'
import ProductManagementView from '@/views/ProductManagementView.vue'
import ReportsView from '@/views/ReportsView.vue'
import AddUpdateProduct from '@/components/productManagement/AddUpdateProduct.vue'
import DeleteProduct from '@/components/productManagement/DeleteProduct.vue'
import AdminView from '@/views/AdminView.vue'
import BaseNotFound from '@/components/base/BaseNotFound.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', redirect: '/products' },
    {
      path: '/products',
      name: 'product',
      component: ProductView,
    },
    {
      path: '/product-management',
      name: 'product-management',
      component: ProductManagementView,
      children: [
        {
          path: '',
          name: 'product-management-default',
          component: AddUpdateProduct,
        },
        { path: 'add-update-product', component: AddUpdateProduct },
        { path: 'delete-product', component: DeleteProduct },
      ],
    },
    {
      path: '/reports',
      name: 'reports',
      component: ReportsView,
    },
    {
      path: '/admins',
      name: 'admins',
      component: AdminView,
    },
    {
      path: '/:catchAll(.*)',
      component: BaseNotFound,
    },
  ],
})

export default router
