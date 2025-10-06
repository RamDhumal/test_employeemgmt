<template>
  <div class="container">
    <h1>Employee Management</h1>

    <!-- Search bar -->
    <div class="search-bar">
      <input
        type="text"
        v-model="searchQuery"
        placeholder="Search employee..."
      />
    </div>

    <!-- Employee list -->
    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Name</th>
          <th>Email</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        <tr
          v-for="emp in filteredEmployees"
          :key="emp.id"
        >
          <td>{{ emp.id }}</td>
          <td>{{ emp.name }}</td>
          <td>{{ emp.email }}</td>
          <td>
            <button class="edit" @click="editEmployee(emp.id)">Edit</button>
            <button class="delete" @click="deleteEmployee(emp.id)">Delete</button>
          </td>
        </tr>
      </tbody>
    </table>

    <!-- Add button -->
    <button class="add-btn" @click="addEmployee">+ Add Employee</button>
  </div>
</template>

<script setup>
import { ref, computed } from "vue";

const employees = ref([
  { id: 1, name: "Ram Dhumal", email: "ram@example.com" },
  { id: 2, name: "Laxman Dhumal", email: "laxman@example.com" },
  { id: 3, name: "Rahul patil", email: "rahul@example.com" },
  { id: 4, name: "Jayant Patil", email: "jay@example.com" },
  { id: 5, name: "Satyjit Mogarge", email: "satyagit@example.com" },
  { id: 6, name: "Shubham patil", email: "shubham@example.com" },
  { id: 7, name: "Deva Patil", email: "deva@example.com" },
]);

const searchQuery = ref("");

const filteredEmployees = computed(() => {
  if (!searchQuery.value) return employees.value;
  return employees.value.filter(
    (emp) =>
      emp.name.toLowerCase().includes(searchQuery.value.toLowerCase()) ||
      emp.email.toLowerCase().includes(searchQuery.value.toLowerCase())
  );
});

function editEmployee(id) {
  alert("Edit employee with ID: " + id);
}

function deleteEmployee(id) {
  alert("Delete employee with ID: " + id);
}

function addEmployee() {
  alert("Add new employee");
}
</script>

<style>
/* Full-screen body */
body, html, #app {
  height: 100%;
  margin: 0;
  font-family: "Segoe UI", Arial, sans-serif;
  background: #f3f4f6;
}

/* Container stretches full width and height */
.container {
  min-height: 100%;
  padding: 40px;
  display: flex;
  flex-direction: column;
  align-items: center;
  background: #ffffff;
  box-sizing: border-box;
}

/* Heading */
h1 {
  color: #1e3a8a;
  margin-bottom: 30px;
  font-size: 28px;
  text-align: center;
}

/* Search bar */
.search-bar {
  width: 100%;
  max-width: 900px;
  margin-bottom: 20px;
}

.search-bar input {
  width: 100%;
  padding: 12px;
  border-radius: 8px;
  border: 1px solid #cbd5e1;
  font-size: 16px;
}

/* Table */
table {
  width: 100%;
  max-width: 900px;
  border-collapse: collapse;
  margin-bottom: 20px;
}

th, td {
  padding: 14px;
  border-bottom: 1px solid #e5e7eb;
  text-align: left;
}

th {
  background: #f9fafb;
  font-weight: bold;
}

/* Buttons */
button {
  padding: 8px 14px;
  border-radius: 8px;
  border: none;
  color: white;
  cursor: pointer;
  margin-right: 5px;
  font-weight: bold;
  font-size: 14px;
}

button.edit {
  background-color: #3b82f6;
}

button.delete {
  background-color: #ef4444;
}

button.add-btn {
  background-color: #22c55e;
  width: 100%;
  max-width: 900px;
  padding: 14px;
  font-size: 16px;
}

/* Responsive */
@media (max-width: 768px) {
  table, .search-bar input, button.add-btn {
    width: 100%;
    font-size: 14px;
  }
}
</style>
