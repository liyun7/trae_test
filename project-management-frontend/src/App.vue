<template>
  <div class="app">
    <h1>软件开发项目进度管理系统</h1>
    <div class="nav">
      <button @click="activeTab = 'projects'" :class="{ active: activeTab === 'projects' }">项目管理</button>
      <button @click="activeTab = 'tasks'" :class="{ active: activeTab === 'tasks' }">任务管理</button>
    </div>
    <div class="content">
      <div v-if="activeTab === 'projects'">
        <h2>项目列表</h2>
        <button @click="showProjectForm = true">添加项目</button>
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>名称</th>
              <th>描述</th>
              <th>开始日期</th>
              <th>结束日期</th>
              <th>状态</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="project in projects" :key="project.id">
              <td>{{ project.id }}</td>
              <td>{{ project.name }}</td>
              <td>{{ project.description }}</td>
              <td>{{ project.startDate }}</td>
              <td>{{ project.endDate }}</td>
              <td>{{ project.status }}</td>
              <td>
                <button @click="editProject(project)">编辑</button>
                <button @click="deleteProject(project.id)">删除</button>
              </td>
            </tr>
          </tbody>
        </table>
        <div v-if="showProjectForm" class="form">
          <h3>{{ editingProject ? '编辑项目' : '添加项目' }}</h3>
          <input v-model="projectForm.name" placeholder="项目名称" />
          <textarea v-model="projectForm.description" placeholder="项目描述"></textarea>
          <input v-model="projectForm.startDate" type="datetime-local" />
          <input v-model="projectForm.endDate" type="datetime-local" />
          <input v-model="projectForm.status" placeholder="项目状态" />
          <div class="form-actions">
            <button @click="saveProject">保存</button>
            <button @click="showProjectForm = false">取消</button>
          </div>
        </div>
      </div>
      <div v-else-if="activeTab === 'tasks'">
        <h2>任务列表</h2>
        <button @click="showTaskForm = true">添加任务</button>
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>项目ID</th>
              <th>名称</th>
              <th>描述</th>
              <th>状态</th>
              <th>开始日期</th>
              <th>结束日期</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="task in tasks" :key="task.id">
              <td>{{ task.id }}</td>
              <td>{{ task.projectId }}</td>
              <td>{{ task.name }}</td>
              <td>{{ task.description }}</td>
              <td>{{ task.status }}</td>
              <td>{{ task.startDate }}</td>
              <td>{{ task.endDate }}</td>
              <td>
                <button @click="editTask(task)">编辑</button>
                <button @click="deleteTask(task.id)">删除</button>
              </td>
            </tr>
          </tbody>
        </table>
        <div v-if="showTaskForm" class="form">
          <h3>{{ editingTask ? '编辑任务' : '添加任务' }}</h3>
          <input v-model="taskForm.projectId" type="number" placeholder="项目ID" />
          <input v-model="taskForm.name" placeholder="任务名称" />
          <textarea v-model="taskForm.description" placeholder="任务描述"></textarea>
          <input v-model="taskForm.status" placeholder="任务状态" />
          <input v-model="taskForm.startDate" type="datetime-local" />
          <input v-model="taskForm.endDate" type="datetime-local" />
          <div class="form-actions">
            <button @click="saveTask">保存</button>
            <button @click="showTaskForm = false">取消</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  data() {
    return {
      activeTab: 'projects',
      projects: [],
      tasks: [],
      showProjectForm: false,
      showTaskForm: false,
      editingProject: null,
      editingTask: null,
      projectForm: {
        name: '',
        description: '',
        startDate: '',
        endDate: '',
        status: ''
      },
      taskForm: {
        projectId: '',
        name: '',
        description: '',
        status: '',
        startDate: '',
        endDate: ''
      }
    }
  },
  mounted() {
    this.fetchProjects()
    this.fetchTasks()
  },
  methods: {
    async fetchProjects() {
      try {
        const response = await axios.get('/api/projects')
        this.projects = response.data
      } catch (error) {
        console.error('获取项目列表失败', error)
      }
    },
    async fetchTasks() {
      try {
        const response = await axios.get('/api/tasks')
        this.tasks = response.data
      } catch (error) {
        console.error('获取任务列表失败', error)
      }
    },
    editProject(project) {
      this.editingProject = project
      this.projectForm = { ...project }
      this.showProjectForm = true
    },
    editTask(task) {
      this.editingTask = task
      this.taskForm = { ...task }
      this.showTaskForm = true
    },
    async saveProject() {
      try {
        if (this.editingProject) {
          await axios.put('/api/projects', this.projectForm)
        } else {
          await axios.post('/api/projects', this.projectForm)
        }
        this.showProjectForm = false
        this.editingProject = null
        this.projectForm = {
          name: '',
          description: '',
          startDate: '',
          endDate: '',
          status: ''
        }
        this.fetchProjects()
      } catch (error) {
        console.error('保存项目失败', error)
      }
    },
    async saveTask() {
      try {
        if (this.editingTask) {
          await axios.put('/api/tasks', this.taskForm)
        } else {
          await axios.post('/api/tasks', this.taskForm)
        }
        this.showTaskForm = false
        this.editingTask = null
        this.taskForm = {
          projectId: '',
          name: '',
          description: '',
          status: '',
          startDate: '',
          endDate: ''
        }
        this.fetchTasks()
      } catch (error) {
        console.error('保存任务失败', error)
      }
    },
    async deleteProject(id) {
      try {
        await axios.delete(`/api/projects/${id}`)
        this.fetchProjects()
      } catch (error) {
        console.error('删除项目失败', error)
      }
    },
    async deleteTask(id) {
      try {
        await axios.delete(`/api/tasks/${id}`)
        this.fetchTasks()
      } catch (error) {
        console.error('删除任务失败', error)
      }
    }
  }
}
</script>

<style>
.app {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.nav {
  margin: 20px 0;
}

.nav button {
  padding: 10px 20px;
  margin-right: 10px;
  border: 1px solid #ddd;
  background: #f5f5f5;
  cursor: pointer;
}

.nav button.active {
  background: #4CAF50;
  color: white;
  border-color: #4CAF50;
}

.content {
  margin-top: 20px;
}

button {
  padding: 8px 16px;
  background: #4CAF50;
  color: white;
  border: none;
  cursor: pointer;
  margin-bottom: 10px;
}

button:hover {
  background: #45a049;
}

table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 10px;
}

table th, table td {
  border: 1px solid #ddd;
  padding: 8px;
  text-align: left;
}

table th {
  background: #f2f2f2;
}

.form {
  margin-top: 20px;
  padding: 20px;
  border: 1px solid #ddd;
  background: #f9f9f9;
}

.form input, .form textarea {
  display: block;
  width: 100%;
  margin-bottom: 10px;
  padding: 8px;
  border: 1px solid #ddd;
}

.form-actions {
  margin-top: 20px;
}

.form-actions button {
  margin-right: 10px;
}
</style>