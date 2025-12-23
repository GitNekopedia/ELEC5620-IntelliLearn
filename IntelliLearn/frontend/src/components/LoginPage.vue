<template>
  <div class="login-container">
    <h1>Intellilearn</h1>
    <div class="register-links">
      <router-link to="/register-student">学生注册</router-link> |
      <router-link to="/register-teacher">教师注册</router-link>
    </div>
    <div class="form-group">
      <label for="username">用户名</label>
      <input v-model="username" type="text" id="username" placeholder="请输入用户名" />
    </div>
    <div class="form-group">
      <label for="password">密码</label>
      <input v-model="password" type="password" id="password" placeholder="请输入密码" />
    </div>
    <button @click="handleLogin">登录</button>
    <p v-if="errorMessage" class="error-message">{{ errorMessage }}</p>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'LoginPage',
  data() {
    return {
      username: '',
      password: '',
      errorMessage: ''
    };
  },
  methods: {
    async handleLogin() {
      try {
        await axios.post('http://localhost:8080/api/user/login', null, {
          params: {
            username: this.username,
            password: this.password
          }
        });

        // 如果登录成功，显示成功消息或者进行页面跳转
        alert('登录成功');
        this.$router.push('/home');
      } catch (error) {
        if (error.response && error.response.status === 401) {
          this.errorMessage = '用户名或密码错误，请重新输入';
        } else {
          this.errorMessage = '登录时发生错误，请稍后再试';
        }
      }
    }
  }
};
</script>

<style scoped>
.login-container {
  width: 300px;
  margin: 100px auto;
  padding: 20px;
  border: 1px solid #ccc;
  border-radius: 5px;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
  text-align: center;
}

.register-links {
  margin: 15px 0;
  font-size: 14px;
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