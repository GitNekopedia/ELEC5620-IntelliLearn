import request from '@/utils/request.js';

// 调用申请接口，提交三个时间
export const applyForApplication = (preferences) => {
    return request.post('/application/apply', {
        firstPreference: preferences.firstPreference,
        secondPreference: preferences.secondPreference,
        thirdPreference: preferences.thirdPreference,
    });
};

export const getLatestUpload = () => {
    return request.get('/student/latest-upload')
}