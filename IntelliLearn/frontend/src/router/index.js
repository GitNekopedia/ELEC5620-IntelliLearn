// src/router/index.js
import { createRouter, createWebHistory } from 'vue-router';
import LoginPage from '../components/LoginPage.vue'; // 请确认路径是否正确

import StudentRegister from '../components/StudentRegister.vue';
import TeacherRegister from '../components/TeacherRegister.vue';

const routes = [
  {
    path: '/',
    name: 'Login',
    component: LoginPage
  },
  {
    path: '/register-student',
    name: 'RegisterStudent',
    component: StudentRegister
  },
  {
    path: '/register-teacher',
    name: 'RegisterTeacher',
    component: TeacherRegister
  },
  {
    path: '/:pathMatch(.*)*', // 捕获所有未匹配路径
    redirect: '/' // 重定向到登录页面
  }

];

const router = createRouter({
  history: createWebHistory(),
  routes
});

export default router;