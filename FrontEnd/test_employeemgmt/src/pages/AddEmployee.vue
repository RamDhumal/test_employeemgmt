<template>
  <div class="form-page">
    <h1 class="form-title">{{ isEdit ? 'Edit Employee' : 'Add New Employee' }}</h1>

    <form class="employee-form" @submit.prevent="handleSubmit">
      <div class="form-group" v-for="field in formFields" :key="field.key">
        <label :for="field.key">{{ field.label }}</label>
        <input
          v-model="form[field.key]"
          :id="field.key"
          :type="field.type"
          required
        />
      </div>

      <div class="form-actions">
        <button type="submit" class="submit-btn">{{ isEdit ? 'Update' : 'Save Employee' }}</button>
        <button type="button" class="cancel-btn" @click="goBack">Cancel</button>
      </div>
    </form>
  </div>
</template>

<script setup>
import { reactive, onMounted, ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import axios from 'axios' 

const router = useRouter()
const route = useRoute()
const isEdit = ref(false)
const employeeId = ref(null) 

const form = reactive({
  employeeName: '',
  email: '',
  phoneNumber: '',
  hireDate: '',
  jobTitle: '',
  departmentId: '',
  managerId: '',
  salary: '',
  status: ''
})

const formFields = [
  { key: 'employeeName', label: 'Employee Name', type: 'text' },
  { key: 'email', label: 'Email', type: 'email' },
  { key: 'phoneNumber', label: 'Phone Number', type: 'text' },
  { key: 'hireDate', label: 'Hire Date', type: 'date' },
  { key: 'jobTitle', label: 'Job Title', type: 'text' },
  { key: 'departmentId', label: 'Department ID', type: 'number' },
  { key: 'managerId', label: 'Manager ID', type: 'number' },
  { key: 'salary', label: 'Salary', type: 'number' },
  { key: 'status', label: 'Status', type: 'text' }
]

onMounted(() => {
  if (route.query.data) {
    const emp = JSON.parse(route.query.data)
    employeeId.value = emp.empId 
    Object.assign(form, emp)
    isEdit.value = true
  }
})

//  Save or Update
const handleSubmit = async () => {
  try {
    if (isEdit.value) {
      await axios.put(`http://localhost:8080/api/employees/${employeeId.value}`, form)
      alert('Employee updated successfully!')
    } else {
      await axios.post('http://localhost:8080/api/employees', form)
      alert('Employee added successfully!')
    }
    router.push('/')
  } catch (err) {
    console.error('Error saving employee:', err)
    alert('Failed to save employee.')
  }
}

const goBack = () => router.push('/')
</script>


<style scoped>
.form-page {
  width: 100vw;
  height: 100vh;
  background-color: #f7f8fa;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 40px;
  box-sizing: border-box;
}

.form-title {
  font-size: 26px;
  margin-bottom: 20px;
  color: #333;
}

.employee-form {
  background-color: #fff;
  width: 70%;
  max-width: 800px;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.1);
  padding: 30px;
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.form-group {
  display: flex;
  flex-direction: column;
}

.form-group label {
  font-weight: 600;
  margin-bottom: 5px;
  color: #444;
}

.form-group input {
  padding: 10px;
  border-radius: 6px;
  border: 1px solid #ccc;
  font-size: 15px;
}

.form-actions {
  margin-top: 20px;
  display: flex;
  justify-content: space-between;
}

.submit-btn {
  background-color: #007bff;
  color: white;
  border: none;
  padding: 10px 20px;
  border-radius: 6px;
  cursor: pointer;
  font-size: 16px;
}

.cancel-btn {
  background-color: #6c757d;
  color: white;
  border: none;
  padding: 10px 20px;
  border-radius: 6px;
  cursor: pointer;
  font-size: 16px;
}
</style>
