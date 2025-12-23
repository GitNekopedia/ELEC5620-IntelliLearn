//导入request.js请求工具
import request from '@/utils/request.js'

//提供调用注册接口的函数
export const userRegisterService = (registerData)=>{
    //借助于UrlSearchParams完成传递
    const params = new URLSearchParams()
    for(let key in registerData){
        params.append(key,registerData[key]);
    }
    return request.post('/user/register/student',params);
}

//提供调用登录接口的函数
export const userLoginService = (loginData)=>{
    const params = new URLSearchParams();
    for(let key in loginData){
        params.append(key,loginData[key])
    }
    return request.post('/user/login/student',params)
}

export const getSubjects = () => {
    return request.get('/user/Subject')
}

// 保存学生信息
export const saveStudentInfo = async (formData) => {
    const params = new URLSearchParams()
    for(let key in formData){
        params.append(key,formData[key]);
    }
    return request.post('/student/info', formData);
};

export const instructorRegisterService = (registerData)=>{
    //借助于UrlSearchParams完成传递
    const params = new URLSearchParams()
    for(let key in registerData){
        params.append(key,registerData[key]);
    }
    return request.post('/user/register/instructor',params);
}

export function getStudentInfo() {
    return request.get('/student/info');
}

export const generateExercise = () => {
    return request.post('/student/generate-exercise'); // 确保 API 路径正确
};

// 获取学生的最新练习信息
export const getLatestExercise = () => {
    return request.get('/student/latest-exercise');
};

// 学生上传习题及答案
export const uploadStudentExercise = (combinedContent) => {
    // 使用 URLSearchParams 来传递参数
    const params = new URLSearchParams();
    params.append('studentAnswer', combinedContent);

    // 发送 POST 请求上传学生习题和答案
    return request.post('/student/upload-exercise', params, {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded', // 设置Content-Type为表单提交
        },
    });
};


// 获取学生上传的最新作业
export const getLatestUpload = () => {
    return request.get('/student/latest-upload');
};

// 调用生成报告的接口
export const generateReport = (uploadId) => {
    const params = new URLSearchParams();
    params.append('uploadId', uploadId);
    return request.post('/report/insert', params);
};

export const getReport = () => {
    return request.get('/report/content');
}

export const generateTeachingRecommendation = () => {
    return request.post('/teaching-recommendation/generateTeachingRecommendation');
}
