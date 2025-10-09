<template>
  <div class="page-container">
    <h1 class="page-title">Employee Management</h1>

    <div class="search-section">
      <input
        v-model="searchQuery"
        class="search-input"
        type="text"
        placeholder="Search employees..."
      />
    </div>

    <div class="table-section">
      <table class="employee-table">
        <thead>
          <tr>
            <th>#</th>
            <th>Employee Name</th>
            <th>Email</th>
            <th>Phone Number</th>
            <th>Hire Date</th>
            <th>Job Title</th>
            <th>Department ID</th>
            <th>Manager ID</th>
            <th>Salary</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>

        <tbody>
          <tr v-for="(emp, index) in filteredEmployees" :key="index">
            <td>{{ index + 1 }}</td>
            <td>{{ emp.EMPLOYEE_NAME }}</td>
            <td>{{ emp.EMAIL }}</td>
            <td>{{ emp.PHONE_NUMBER }}</td>
            <td>{{ emp.HIRE_DATE }}</td>
            <td>{{ emp.JOB_TITLE }}</td>
            <td>{{ emp.DEPARTMENT_ID }}</td>
            <td>{{ emp.MANAGER_ID }}</td>
            <td>{{ emp.SALARY }}</td>
            <td>
              <span :class="emp.STATUS === 'Active' ? 'status-active' : 'status-inactive'">
                {{ emp.STATUS }}
              </span>
            </td>
            <td>
              <button class="edit-btn" @click="editEmployee(emp)">Edit</button>
              <button class="delete-btn">Delete</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="add-btn-section">
      <button @click="goToAddEmployee" class="add-btn">+ Add Employee</button>
      <button @click="exportToExcel" class="add-btn" style="background-color: #28a745; margin-left:10px;">
        Export to Excel
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const searchQuery = ref('')

// Mock Data (replace later with API call)
const employees = ref([
  {
    EMPLOYEE_NAME: 'Ram',
    EMAIL: 'ram@example.com',
    PHONE_NUMBER: '9998887776',
    HIRE_DATE: '2024-05-01',
    JOB_TITLE: 'Manager',
    DEPARTMENT_ID: 'D01',
    MANAGER_ID: 'M01',
    SALARY: '80000',
    STATUS: 'Active'
  },
  {
    EMPLOYEE_NAME: 'Laxman',
    EMAIL: 'laxman@example.com',
    PHONE_NUMBER: '8887776665',
    HIRE_DATE: '2023-08-12',
    JOB_TITLE: 'Developer',
    DEPARTMENT_ID: 'D02',
    MANAGER_ID: 'M01',
    SALARY: '60000',
    STATUS: 'Inactive'
  }
])

const filteredEmployees = computed(() =>
  employees.value.filter(emp =>
    emp.EMPLOYEE_NAME.toLowerCase().includes(searchQuery.value.toLowerCase())
  )
)

const goToAddEmployee = () => {
  router.push('/add')
}

// Edit employee - pass employee data to AddEmployee page
const editEmployee = (emp) => {
  router.push({
    path: '/add',
    query: { data: JSON.stringify(emp) }
  })
}

// Export to Excel
const exportToExcel = () => {
  const headers = [
    'Employee Name', 'Email', 'Phone Number', 'Hire Date',
    'Job Title', 'Department ID', 'Manager ID', 'Salary', 'Status'
  ]
  let csvContent = headers.join(',') + '\n'

  employees.value.forEach(emp => {
    const row = [
      emp.EMPLOYEE_NAME, emp.EMAIL, emp.PHONE_NUMBER, emp.HIRE_DATE,
      emp.JOB_TITLE, emp.DEPARTMENT_ID, emp.MANAGER_ID, emp.SALARY, emp.STATUS
    ]
    csvContent += row.join(',') + '\n'
  })

  const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' })
  const link = document.createElement('a')
  link.href = URL.createObjectURL(blob)
  link.setAttribute('download', 'employees.csv')
  link.click()
}
</script>

<style scoped>
.page-container {
  width: 100vw;
  height: 100vh;
  background-color: #f7f8fa;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 30px;
  box-sizing: border-box;
}

.page-title {
  font-size: 28px;
  margin-bottom: 20px;
  color: #2b2b2b;
}

.search-section {
  width: 80%;
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

.search-input {
  width: 60%;
  padding: 10px 15px;
  font-size: 16px;
  border-radius: 6px;
  border: 1px solid #ccc;
}

.table-section {
  width: 95%;
  background-color: #fff;
  border-radius: 8px;
  overflow-x: auto;
  box-shadow: 0 2px 10px rgba(0,0,0,0.1);
}

.employee-table {
  width: 100%;
  border-collapse: collapse;
  font-size: 14px;
}

.employee-table th,
.employee-table td {
  text-align: left;
  padding: 10px 12px;
  border-bottom: 1px solid #eee;
}

.employee-table th {
  background-color: #007bff;
  color: white;
  white-space: nowrap;
}

.status-active {
  color: green;
  font-weight: bold;
}

.status-inactive {
  color: red;
  font-weight: bold;
}

.edit-btn,
.delete-btn {
  margin-right: 8px;
  padding: 6px 12px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  color: white;
}

.edit-btn {
  background-color: #28a745;
}

.delete-btn {
  background-color: #dc3545;
}

.add-btn-section {
  margin-top: 20px;
}

.add-btn {
  padding: 10px 20px;
  background-color: #007bff;
  color: white;
  font-size: 16px;
  border: none;
  border-radius: 6px;
  cursor: pointer;
}
</style>
