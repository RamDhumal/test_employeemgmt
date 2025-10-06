import { createRouter, createWebHistory } from 'vue-router'
import EmployeeList from './pages/EmployeeList.vue'
import AddEmployee from './pages/AddEmployee.vue'

const routes = [
  { path: '/', component: EmployeeList },
  { path: '/add', component: AddEmployee }
]

export default createRouter({
  history: createWebHistory(),
  routes
})
