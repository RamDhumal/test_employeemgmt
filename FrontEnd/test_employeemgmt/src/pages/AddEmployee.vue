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

const router = useRouter()
const route = useRoute()
const isEdit = ref(false)

const form = reactive({
  EMPLOYEE_NAME: '',
  EMAIL: '',
  PHONE_NUMBER: '',
  HIRE_DATE: '',
  JOB_TITLE: '',
  DEPARTMENT_ID: '',
  MANAGER_ID: '',
  SALARY: '',
  STATUS: ''
})

const formFields = [
  { key: 'EMPLOYEE_NAME', label: 'Employee Name', type: 'text' },
  { key: 'EMAIL', label: 'Email', type: 'email' },
  { key: 'PHONE_NUMBER', label: 'Phone Number', type: 'text' },
  { key: 'HIRE_DATE', label: 'Hire Date', type: 'date' },
  { key: 'JOB_TITLE', label: 'Job Title', type: 'text' },
  { key: 'DEPARTMENT_ID', label: 'Department ID', type: 'text' },
  { key: 'MANAGER_ID', label: 'Manager ID', type: 'text' },
  { key: 'SALARY', label: 'Salary', type: 'number' },
  { key: 'STATUS', label: 'Status', type: 'text' }
]

// Pre-fill form if editing
onMounted(() => {
  if (route.query.data) {
    const emp = JSON.parse(route.query.data)
    Object.keys(emp).forEach(key => {
      if (form.hasOwnProperty(key)) form[key] = emp[key]
    })
    isEdit.value = true
  }
})

const handleSubmit = () => {
  if (isEdit.value) {
    alert('Employee updated successfully!')
  } else {
    alert('Employee added successfully!')
  }
  router.push('/')
}

const goBack = () => {
  router.push('/')
}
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
