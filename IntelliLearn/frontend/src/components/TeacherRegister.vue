<template>
  <div class="register-container">
    <h2>教师注册</h2>
    <div class="form-group">
      <label for="username">用户名</label>
      <input v-model="username" type="text" id="username" placeholder="请输入用户名" />
    </div>
    <div class="form-group">
      <label for="password">密码</label>
      <input v-model="password" type="password" id="password" placeholder="请输入密码" />
    </div>
    <div class="form-group">
      <label for="subjectId">学科ID</label>
      <input v-model="subjectId" type="number" id="subjectId" placeholder="请输入学科ID" />
    </div>
    <button @click="handleTeacherRegister">注册</button>
    <p v-if="errorMessage" class="error-message">{{ errorMessage }}</p>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'TeacherRegister',
  data() {
    return {
      username: '',
      password: '',
      subjectId: '',
      errorMessage: ''
    };
  },
  methods: {
    async handleTeacherRegister() {
      try {
        const response = await axios.post('http://localhost:8080/api/user/register/instructor', {
          username: this.username,
          password: this.password,
          subjectId: this.subjectId
        });
        alert(response.data);
        this.$router.push('/');
      } catch (error) {
        this.errorMessage = '注册失败，请重试';
      }
    }
  }
};
</script>

<style scoped>
.register-container {
  width: 300px;
  margin: 100px auto;
  padding: 20px;
  border: 1px solid #ccc;
  border-radius: 5px;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
  text-align: center;
}

.form-group {
  margin-bottom: 15px;
}

label {
  display: block;
  margin-bottom: 5px;
}

input {
  width: calc(100% - 20px);
  padding: 8px;
  font-size: 14px;
}

button {
  padding: 10px 20px;
  font-size: 16px;
  cursor: pointer;
}

.error-message {
  color: red;
  margin-top: 15px;
}
</style>