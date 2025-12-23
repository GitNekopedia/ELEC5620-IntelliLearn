import request from '@/utils/request.js';

export const viewTeachingRecommendationAPI = (applicationId) => {
    return request.get("/teaching-recommendation/viewTeachingRecommendation", {
        params: { applicationId }
    });
}

export const getApplications = () => {
    return request.get("/application/checkApplication");
}

export const approveApplicationAPI = (applicationId) => {
    return request.put("/application/approveApplication", {
        applicationId: applicationId,
    });
};

export const rejectApplicationAPI = (applicationId) => {
    return request.put("/application/rejectApplication", {
        applicationId: applicationId,
    });
};

