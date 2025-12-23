<template>
  <div class="welcome">
    <h1>Welcome to IntelliLearn!</h1>
    <p>
      Get a personalized report and expert AI analysis to tackle current learning challenges and set future goals.<br>
      Ask the AI tutor or book private sessions with real instructors.<br>
      Ready to level up? Click "Profile" to start!
    </p>

    <!-- Lottie Animation Container -->
    <div ref="lottieContainer" class="lottie-animation"></div>
  </div>

  <!-- Floating chat assistant button -->
  <div class="chat-assistant">
    <el-button
        class="chat-button"
        type="primary"
        icon="el-icon-chat-dot-square"
        circle
        @click="showChatWindow = true"
    >AI Chat</el-button>

    <!-- Chat window as a floating popup -->
    <div v-if="showChatWindow" class="chat-popup">
      <div class="chat-header">
        <span>AI Chat Assistant</span>
        <button class="close-button" @click="showChatWindow = false">&times;</button>
      </div>
      <!-- Chat content display -->
      <div class="chat-content">
        <div v-for="(message, index) in messages" :key="index" class="message">
          <div v-if="message.sender === 'user'" class="user-message"> {{ message.text }}</div>
          <div v-else class="ai-message"><strong>AI:</strong> {{ message.text }}</div>
        </div>
      </div>

      <!-- Input field and send button -->
      <div class="chat-input">
        <el-input v-model="userInput" placeholder="Enter your message" @keyup.enter="sendMessage"></el-input>
        <el-button type="primary" @click="sendMessage">Send</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import lottie from "lottie-web"; // 引入 lottie-web
import animationData from "@/assets/welc.json"; // 引入动画 JSON 文件
import { sendAiMessageService } from "@/api/AIChat.js";

// Chat assistant logic
const showChatWindow = ref(false); // Controls chat window visibility
const userInput = ref("");
const messages = ref([
  { text: "Hello! How can I assist you today?", sender: "ai" },
]); // Initial chat messages

// Lottie 动画初始化
onMounted(() => {
  lottie.loadAnimation({
    container: document.querySelector(".lottie-animation"),
    renderer: "svg",
    loop: true,
    autoplay: true,
    animationData: animationData,
  });
});

// Send message and get AI response
const sendMessage = async () => {
  if (userInput.value.trim()) {
    // Add user's message to the message queue
    messages.value.push({
      text: userInput.value,
      sender: "user",
    });

    const userMessage = userInput.value;
    userInput.value = ""; // Clear input field

    try {
      // Call backend service
      let result = await sendAiMessageService(userMessage);

      // Check response status code
      if (result.code === 0) {
        // Add AI's response to the message queue
        messages.value.push({
          text: result.data, // AI response
          sender: "ai",
        });
      } else {
        console.error("AI response error:", result.message);
      }
    } catch (error) {
      console.error("Error communicating with AI service:", error);
    }

    // Scroll to the bottom of the chat content
    setTimeout(() => {
      const chatContent = document.querySelector('.chat-content');
      if (chatContent) {
        chatContent.scrollTop = chatContent.scrollHeight;
      }
    }, 0);
  }
};
</script>

<style scoped>
.welcome h1 {
  font-size: 36px;
  font-weight: bold;
  color: #6a5acd;
}

.welcome p {
  font-size: 18px;
  color: #555;
  line-height: 1.9;
  max-width: 900px;
  margin: 0 auto;
  padding: 0 20px;
}

.welcome p strong {
  color: #6a5acd;
}
.welcome {
  text-align: center;
  margin-top: 200px;
  font-family: 'Arial', sans-serif;
}

.lottie-animation {
  width: 300px; /* 动画宽度 */
  height: 300px; /* 动画高度 */
  margin: 0 auto; /* 居中显示 */
}


/* Chat Assistant Button */
.chat-assistant {
  position: fixed;
  bottom: 20px;
  right: 20px;
  z-index: 1000;
}

.chat-button {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  background: linear-gradient(to right, #6a5acd, #836fff);
  color: white;
  font-size: 24px;
  font-weight: bold;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
  transition: all 0.3s ease;
}

.chat-button:hover {
  transform: scale(1.1); /* 增加悬停放大效果 */
  background: linear-gradient(to right, #836fff, #9f8fff);
}

/* Chat Popup Window */
.chat-popup {
  position: fixed;
  bottom: 90px;
  right: 20px;
  width: 350px;
  height: 500px;
  background-color: white;
  border-radius: 15px;
  box-shadow: 0px 6px 12px rgba(0, 0, 0, 0.2);
  z-index: 1001;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  border: 1px solid #ddd;
  font-family: 'Arial', sans-serif;
}

/* Header Styling */
.chat-header {
  background-color: #6a5acd;
  color: white;
  padding: 15px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-top-left-radius: 15px;
  border-top-right-radius: 15px;
  font-size: 18px;
  font-weight: bold;
}

.chat-button {
  width: 80px; /* 增大按钮尺寸 */
  height: 80px; /* 增大按钮尺寸 */
  border-radius: 50%;
  background: linear-gradient(to right, #6a5acd, #836fff); /* 渐变色背景 */
  color: white;
  font-size: 16px; /* 调整字体大小 */
  font-weight: bold;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  justify-content: flex-start;
  position: fixed;
  bottom: 50px; /* 稍微向上移动 */
  right: 50px; /* 稍微向左移动 */
}

.chat-button:hover {
  transform: scale(1.3); /* 增加悬停放大效果 */
  background: linear-gradient(to right, #836fff, #9f8fff);
}

/* Chat Content Styling */
.chat-content {
  flex-grow: 1;
  padding: 15px;
  overflow-y: auto;
  background-color: #f9f9f9;
}

/* Message Bubbles */
.user-message,
.ai-message {
  max-width: 80%;
  padding: 10px 15px;
  border-radius: 15px;
  margin-bottom: 10px;
  line-height: 1.4;
  font-size: 14px;
}

.user-message {
  background-color: #d1e7ff;
  color: #333;
  text-align: right;
  margin-left: auto;
  border-bottom-right-radius: 0;
}

.ai-message {
  background-color: #e6e6e6;
  color: #333;
  text-align: left;
  margin-right: auto;
  border-bottom-left-radius: 0;
}

/* Chat Input Styling */
.chat-input {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 15px;
  border-top: 1px solid #ddd;
}

.chat-input .el-input {
  flex-grow: 1;
  border-radius: 8px;
}

.chat-input .el-button {
  background-color: #6a5acd;
  color: white;
  font-weight: bold;
  border-radius: 8px;
  transition: background-color 0.3s ease;
}

.chat-input .el-button:hover {
  background-color: #836fff;
}
</style>
