<script setup>
import { User, Lock } from '@element-plus/icons-vue'
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import lottie from 'lottie-web' // 导入lottie-web
import signupAnimation from '@/assets/signup.json' // 导入注册成功动画


//控制注册与登录表单的显示， 默认显示注册
const isRegister = ref(false)
//定义数据模型
const registerData = ref({
    username: '',
    password: '',
    subject: '',
})


const getSubjectList = async () =>{
  let result = await getSubjects()
  options.value = result.data
  console.log(options.value)
}
getSubjectList()

const options = ref([])

//定义表单校验规则
const rules = {
    username: [
        { required: true, message: 'Please enter a user name', trigger: 'blur' },
    ],
    password: [
        { required: true, message: 'Please enter a password', trigger: 'blur' },
    ],
}

//调用后台接口,完成注册
import {userLoginService, getSubjects, instructorRegisterService} from '@/api/user.js'
const register = async () => {
    //registerData是一个响应式对象,如果要获取值,需要.value
    let result = await instructorRegisterService(registerData.value);
    /* if (result.code === 0) {
        //成功了
        alert(result.msg ? result.msg : '注册成功');
    }else{
        //失败了
        alert('注册失败')
    } */
    //alert(result.msg ? result.msg : '注册成功');
    playSignupAnimation()
    ElMessage.success(result.msg ? result.msg : 'Register successfully')
}

// 播放注册成功动画
const playSignupAnimation = () => {
  const animationContainer = document.createElement('div')
  animationContainer.style.position = 'fixed'
  animationContainer.style.top = '50%'
  animationContainer.style.left = '50%'
  animationContainer.style.transform = 'translate(-50%, -50%)'
  animationContainer.style.width = '300px'
  animationContainer.style.height = '300px'
  document.body.appendChild(animationContainer)

  const animation = lottie.loadAnimation({
    container: animationContainer,
    renderer: 'svg',
    loop: false,
    autoplay: true,
    animationData: signupAnimation,
  })

  animation.addEventListener('complete', () => {
    document.body.removeChild(animationContainer)
  })
}
//绑定数据,复用注册表单的数据模型
//表单数据校验
//登录函数
import {useTokenStore} from '@/stores/token.js'
import {useRouter} from 'vue-router'
const router = useRouter()
const tokenStore = useTokenStore();
const login =async ()=>{
    //调用接口,完成登录
   let result =  await userLoginService(registerData.value);
   /* if(result.code===0){
    alert(result.msg? result.msg : '登录成功')
   }else{
    alert('登录失败')
   } */
   //alert(result.msg? result.msg : '登录成功')
   ElMessage.success(result.msg ? result.msg : 'Login successfully')
   //把得到的token存储到pinia中
   tokenStore.setToken(result.data)
   //跳转到首页 路由完成跳转
   router.push('/instructor/instructorWelcome')
}

//定义函数,清空数据模型的数据
const clearRegisterData = ()=>{
    registerData.value={
        username:'',
        password:'',
    }
}
</script>

<template>
    <el-row class="login-page">
        <el-col :span="12" class="bg">
          <img src="../../assets/icon2.png" alt="icon" class="centered-icon" />
          <div class="centered-text">Welcome to IntelliLearn!</div>
        </el-col>-
        <el-col :span="6" :offset="3" class="form">
            <!-- 注册表单 -->
            <el-form ref="form" size="large" autocomplete="off" v-if="isRegister" :model="registerData" :rules="rules">
                <el-form-item>
                    <h1>Instructor Sign Up</h1>
                </el-form-item>
                <el-form-item prop="username">
                    <el-input :prefix-icon="User" placeholder="USERNAME" v-model="registerData.username"></el-input>
                </el-form-item>
                <el-form-item prop="password">
                      <el-input :prefix-icon="Lock" type="password" placeholder="PASSWORD"
                        v-model="registerData.password"></el-input>
                </el-form-item>
                <el-form-item>
                <el-select
                    v-model="registerData.subject"
                    placeholder="Subject"
                    size="large"
                    style="width: 300px"
                >
                  <el-option
                      v-for="item in options"
                      :key="item.id"
                      :label="item.subject"
                      :value="item.id"
                  />
                </el-select>
                </el-form-item>
                <!-- 注册按钮 -->
                <el-form-item>
                    <el-button class="button" type="primary" auto-insert-space @click="register">
                        Sign up
                    </el-button>
                </el-form-item>
                <el-form-item class="flex">
                    <el-link type="info" :underline="false" @click="isRegister = false;clearRegisterData()">
                        ← Login
                    </el-link>
                </el-form-item>
            </el-form>
            <!-- 登录表单 -->
            <el-form ref="form" size="large" autocomplete="off" v-else :model="registerData" :rules="rules">
                <el-form-item>
                    <h1>Instructor Login</h1>
                </el-form-item>
                <el-form-item prop="username">
                    <el-input :prefix-icon="User" placeholder="USERNAME" v-model="registerData.username"></el-input>
                </el-form-item>
                <el-form-item prop="password">
                    <el-input name="password" :prefix-icon="Lock" type="password" placeholder="PASSWORD" v-model="registerData.password"></el-input>
                </el-form-item>
                <el-form-item class="flex">
                    <div class="flex">
                        <el-checkbox>remember me</el-checkbox>
                    </div>
                  <el-link type="primary" :underline="true" @click="router.push('/login')">
                    I'm a student
                  </el-link>
                </el-form-item>
                <!-- 登录按钮 -->
                <el-form-item>
                    <el-button class="button" type="primary" auto-insert-space @click="login">Login</el-button>
                </el-form-item>
                <el-form-item class="flex">
                    <el-link type="info" :underline="false" @click="isRegister = true;clearRegisterData()">
                        Sign up →
                    </el-link>

                </el-form-item>
            </el-form>
        </el-col>
    </el-row>
</template>

<style lang="scss" scoped>
.login-page {
  height: 100vh;
  background-color: #fff;

  .bg {
    background: url('@/assets/login_bg.png') no-repeat center / cover;
    position: relative; /* 允许子元素绝对定位 */
    height: 100vh; /* 确保背景占满整个页面高度 */
  }

  .centered-icon {
    position: absolute;
    top: 10%; /* 根据需求调整位置 */
    left: 10%;
    transform: translate(-50%, -50%);
    width: 100px; /* 根据需要调整图标大小 */
    height: 100px;
  }

  .centered-text {
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    color: white;
    font-size: 65px;
    font-weight: bold;
    text-align: center;
  }

  .form {
    display: flex;
    flex-direction: column;
    justify-content: center;
    user-select: none;
    padding: 40px; /* 增加左右内边距，居中内容 */
    border-radius: 10px;

    h1 {
      font-size: 32px;
      font-weight: bold;
      color: #333;
      text-align: center;
      margin-bottom: 20px;
    }

    .el-input {
      border-radius: 8px;
      font-size: 16px;
    }

    .el-form-item {
      margin-bottom: 20px; /* 增加各个表单项之间的间距 */
    }

    .button {
      width: 100%;
      font-size: 18px;
      font-weight: bold;
      padding: 10px;
      border-radius: 8px;
      background: linear-gradient(to right, #6a5acd, #836fff);
      color: white;
      transition: background-color 0.3s ease;

      &:hover {
        background: linear-gradient(to right, #836fff, #9f8fff);
        transform: scale(1.02); /* 添加轻微放大效果 */
      }
    }

    .flex {
      width: 100%;
      display: flex;
      justify-content: space-between;
      align-items: center;
      font-size: 14px;
      color: #666;

      .el-checkbox {
        margin-right: 10px; /* 增加复选框和文本之间的间距 */
      }

      .el-link {
        font-size: 14px;
        color: #6a5acd;
        transition: color 0.3s ease;

        &:hover {
          color: #836fff;
        }
      }
    }

    .title {
      margin: 0 auto;
    }
  }
}
</style>