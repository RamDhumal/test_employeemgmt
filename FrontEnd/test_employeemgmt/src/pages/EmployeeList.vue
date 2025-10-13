<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios' 

const router = useRouter()
const searchQuery = ref('')
const employees = ref([]) 

//  Fetch employees from backend
const fetchEmployees = async () => {
  try {
    const res = await axios.get('http://localhost:8080/api/employees')
    employees.value = res.data
  } catch (err) {
    console.error('Error fetching employees:', err)
  }
}

//  Delete employee
const deleteEmployee = async (id) => {
  if (confirm('Are you sure you want to delete this employee?')) {
    try {
      await axios.delete(`http://localhost:8080/api/employees/${id}`)
      alert('Employee deleted successfully!')
      fetchEmployees() // Refresh list
    } catch (err) {
      console.error('Delete failed:', err)
      alert('Failed to delete employee.')
    }
  }
}

onMounted(fetchEmployees) //  Load on page load

const filteredEmployees = computed(() =>
  employees.value.filter(emp =>
    emp.employeeName.toLowerCase().includes(searchQuery.value.toLowerCase())
  )
)

const goToAddEmployee = () => router.push('/add')

const editEmployee = (emp) => {
  router.push({
    path: '/add',
    query: { data: JSON.stringify(emp) }
  })
}

// Export to Excel
// Export to Excel
const exportToExcel = () => {
  if (employees.value.length === 0) {
    alert('No employee data to export!')
    return
  }

  const headers = [
    'Employee Name', 'Email', 'Phone Number', 'Hire Date',
    'Job Title', 'Department ID', 'Manager ID', 'Salary', 'Status'
  ]
  let csvContent = headers.join(',') + '\n'

  employees.value.forEach(emp => {
    const row = [
      emp.employeeName,
      emp.email,
      emp.phoneNumber,
      emp.hireDate,
      emp.jobTitle,
      emp.departmentId,
      emp.managerId,
      emp.salary,
      emp.status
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

<template>
  <div class="page-container">
    <h1 class="page-title">Alchemy Employee Management</h1>

    <div class="search-section">
      <input v-model="searchQuery" class="search-input" type="text" placeholder="Search employees by Name..." />
    </div>

    <div class="table-section">
      <table class="employee-table">
        <thead>
          <tr>
            <th>#</th>
            <th>Employee Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Hire Date</th>
            <th>Job</th>
            <th>Dept</th>
            <th>Manager</th>
            <th>Salary</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>

        <tbody>
          <tr v-for="(emp, index) in filteredEmployees" :key="emp.empId">
            <td>{{ index + 1 }}</td>
            <td>{{ emp.employeeName }}</td>
            <td>{{ emp.email }}</td>
            <td>{{ emp.phoneNumber }}</td>
            <td>{{ emp.hireDate }}</td>
            <td>{{ emp.jobTitle }}</td>
            <td>{{ emp.departmentId }}</td>
            <td>{{ emp.managerId }}</td>
            <td>{{ emp.salary }}</td>
            <td>
              <span :class="emp.status === 'Active' ? 'status-active' : 'status-inactive'">{{ emp.status }}</span>
            </td>
            <td>
              <button class="edit-btn" @click="editEmployee(emp)">Edit</button>
              <button class="delete-btn" @click="deleteEmployee(emp.empId)">Delete</button> <!-- ✅ NEW -->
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
