<script setup>
import {
    Management,
    SwitchButton,
    CaretBottom
} from '@element-plus/icons-vue'
import avatar from '@/assets/default.png'

import useUserInfoStore from '@/stores/userInfo.js'
import {useTokenStore} from '@/stores/token.js'
const tokenStore = useTokenStore();
const userInfoStore = useUserInfoStore();

//条目被点击后,调用的函数
import {useRouter} from 'vue-router'
const router = useRouter();
import {ElMessage,ElMessageBox} from 'element-plus'
const handleCommand = (command)=>{
    //判断指令
    if(command === 'logout'){
        //退出登录
        ElMessageBox.confirm(
        'Do you want to sign out?',
        'SIGN OUT?',
        {
            confirmButtonText: 'Confirm',
            cancelButtonText: 'Cancel',
            type: 'warning',
        }
    )
        .then(async () => {
            //退出登录
            //1.清空pinia中存储的token以及个人信息
            tokenStore.removeToken()
            userInfoStore.removeInfo()

            //2.跳转到登录页面
            router.push('/login')
            ElMessage({
                type: 'success',
                message: 'Sign out successfully',
            })
            
        })
        .catch(() => {
            ElMessage({
                type: 'info',
                message: 'Sign out canceled',
            })
        })
    }else{
        //路由
        router.push('/user/'+command)
    }
}
</script>

<template>
    <!-- element-plus中的容器 -->
    <el-container class="layout-container">
        <!-- 左侧菜单 -->
        <el-aside width="200px">
            <div class="el-aside__logo"></div>
            <!-- element-plus的菜单标签 -->
            <el-menu active-text-color="#ffd04b" background-color="#ffffff"  text-color="#00000"
                router>
              <el-menu-item index="/stu/welcome">
                <el-icon>
                  <Management />
                </el-icon>
                <span>Welcome</span>
              </el-menu-item>
                <el-menu-item index="/stu/information">
                    <el-icon>
                        <Management />
                    </el-icon>
                    <span>Profile</span>
                </el-menu-item>
              <el-menu-item index="/stu/generateExercise">
                <el-icon>
                  <Management />
                </el-icon>
                <span>Generate Test</span>
              </el-menu-item>
              <el-menu-item index="/stu/doExercise">
                <el-icon>
                  <Management />
                </el-icon>
                <span>Test</span>
              </el-menu-item>
              <el-menu-item index="/stu/apply">
                <el-icon>
                  <Management />
                </el-icon>
                <span>Time Slots</span>
              </el-menu-item>
              <el-menu-item index="/stu/generateReport">
                <el-icon>
                  <Management />
                </el-icon>
                <span>Report</span>
              </el-menu-item>
              <el-menu-item index="/stu/report">
                <el-icon>
                  <Management />
                </el-icon>
                <span>Review Report</span>
              </el-menu-item>
            </el-menu>
        </el-aside>
        <!-- 右侧主区域 -->
        <el-container>
            <!-- 头部区域 -->
            <el-header>
                <div> <strong>{{ userInfoStore.info.nickname }}</strong></div>
                <!-- 下拉菜单 -->
                <!-- command: 条目被点击后会触发,在事件函数上可以声明一个参数,接收条目对应的指令 -->
                <el-dropdown placement="bottom-end" @command="handleCommand">
                    <span class="el-dropdown__box">
                        <el-avatar :src="userInfoStore.info.userPic? userInfoStore.info.userPic:avatar" />
                        <el-icon>
                            <CaretBottom />
                        </el-icon>
                    </span>
                    <template #dropdown>
                        <el-dropdown-menu>
                            <el-dropdown-item command="logout" :icon="SwitchButton">Sign out</el-dropdown-item>
                        </el-dropdown-menu>
                    </template>
                </el-dropdown>
            </el-header>
            <!-- 中间区域 -->
            <el-main>
                <router-view></router-view>
            </el-main>
            <!-- 底部区域 -->
            <el-footer>ELEC5620 GROUP 5</el-footer>
        </el-container>
    </el-container>
</template>

<style lang="scss" scoped>
.layout-container {
    background: url('@/assets/bg3.jpeg') no-repeat center center; /* 右侧背景图片 */
    background-size: cover; /* 或者使用 contain */
    height: 100vh;

    .el-aside {
        background-color: #ffffff;

        &__logo {
            height: 240px;
            background: url('@/assets/icon1.png') no-repeat center / 120px auto;
        }

        .el-menu {
            border-right: none;
        }
      .el-menu-item {
        border-radius: 50px; /* 设置默认的椭圆效果 */

        &:hover {
          box-shadow: 0 0 15px rgba(128, 0, 128, 0.5); /* 悬停时增加阴影效果 */
          background-color: #8000807F; /* 悬停时的背景颜色 */
        }
      }

    }

    .el-header {
        background-color: transparent;
        display: flex;
        align-items: center;
        justify-content: space-between;

        .el-dropdown__box {
            display: flex;
            align-items: center;

            .el-icon {
                color: #999;
                margin-left: 10px;
            }

            &:active,
            &:focus {
                outline: #666666;
            }
        }
    }

    .el-footer {
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 14px;
        color: #666;
    }
}
</style>