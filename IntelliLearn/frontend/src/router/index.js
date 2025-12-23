import { createRouter, createWebHistory } from 'vue-router'

//导入组件
import LoginVue from '@/views/user/Login.vue'
import LayoutVue from '@/views/user/Layout.vue'
import InstructorLogin from "@/views/instructor/InstructorLogin.vue";
import WelcomeVue from "@/views/user/Welcome.vue";
import InformationVue from "@/views/user/Information.vue";
import ExerciseGenerationVue from "@/views/user/ExerciseGeneration.vue";
import ExerciseVue from "@/views/user/Exercise.vue";
import SelectPreferredTimeSlotVue from "@/views/user/SelectPreferredTimeSlot.vue";
import GenerateReportVue from "@/views/user/GenerateReport.vue";
import ReviewReportVue from "@/views/user/ReviewReport.vue";
import InstructorLayout from "@/views/instructor/InstructorLayout.vue";
import checkApplicationVue from "@/views/instructor/checkApplication.vue";
import instructorWelcomeVue from "@/views/instructor/InstructorWelcome.vue";

//定义路由关系
const routes = [
    { path: '/login', component: LoginVue }, // 登录页面
    { path: '/instructorlogin', component: InstructorLogin }, // 登录页面
    {
        path: '/', component: LayoutVue, redirect: 'login', children:
        [
            { path: '/stu/welcome', component: WelcomeVue },
            { path: '/stu/information', component: InformationVue },
            { path: '/stu/generateExercise', component: ExerciseGenerationVue },
            { path: '/stu/doExercise', component: ExerciseVue },
            { path: '/stu/apply', component: SelectPreferredTimeSlotVue },
            { path: '/stu/generateReport', component: GenerateReportVue },
            { path: '/stu/report', component: ReviewReportVue },
        ]
    },
    {
        path: '/', component: InstructorLayout, redirect: 'instructor/instructorWelcome', children:
            [
                { path: '/instructor/instructorWelcome', component: instructorWelcomeVue },
                { path: '/instructor/checkApplication', component: checkApplicationVue },
                // 可以在这里添加导师相关的其他页面
            ]
    },


    // { path: '/:pathMatch(.*)*', redirect: '/login' } // 处理未匹配路径，重定向到 /login
];



//创建路由器
const router = createRouter({
    history: createWebHistory(),
    routes: routes
})

//导出路由
export default router
