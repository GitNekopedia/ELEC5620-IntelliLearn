import request from '@/utils/request.js'

export const sendAiMessageService = (message) => {
    return request.get('/chat/ask',{
        params:{
            message:message
        }
    })
}