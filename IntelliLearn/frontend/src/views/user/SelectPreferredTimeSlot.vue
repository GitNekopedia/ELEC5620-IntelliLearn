<script lang="ts" setup>
import { ref, onMounted } from 'vue';
import { ElMessageBox } from 'element-plus';
import { getLatestUpload, applyForApplication } from '@/api/application.js'; // 导入获取最新上传和提交申请的函数

// 定义表单的 reactive 数据
const firstPreference = ref(null);
const secondPreference = ref(null);
const thirdPreference = ref(null);
const studentUploadContent = ref(''); // 存储学生上传的作业内容

const formatDateTime = (dateString) => {
  const date = new Date(dateString);
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0'); // 月份从0开始，所以+1
  const day = String(date.getDate()).padStart(2, '0');
  const hours = String(date.getHours()).padStart(2, '0');
  const minutes = String(date.getMinutes()).padStart(2, '0');
  const seconds = String(date.getSeconds()).padStart(2, '0');
  return `${year}-${month}-${day}T${hours}:${minutes}:${seconds}`;
};

// 获取最新上传作业内容的函数
const fetchLatestUpload = async () => {
  try {
    const response = await getLatestUpload();
    if (response.code === 0) {
      studentUploadContent.value = response.data.content; // 假设返回的内容在 `data.content` 中
      console.log('Latest student upload:', studentUploadContent.value);
    } else {
      ElMessageBox.alert('Failed to fetch latest upload: ' + response.message, 'Error', {
        confirmButtonText: 'OK',
        type: 'error',
        center: true,
      });
    }
  } catch (error) {
    console.error('Error fetching latest upload:', error);
    ElMessageBox.alert('Please complete the test first.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  }
};

// 提交申请表单
const onSubmit = async () => {
  try {
    const preferences = {
      firstPreference: formatDateTime(firstPreference.value),
      secondPreference: formatDateTime(secondPreference.value),
      thirdPreference: formatDateTime(thirdPreference.value),
    };

    console.log(preferences);

    // 调用接口，提交申请
    let response = await applyForApplication(preferences);

    if (response.code === 0) {
      console.log('Application submitted successfully:', response.message);
      // 显示成功提示
      ElMessageBox.alert('Application submitted successfully.', 'Success', {
        confirmButtonText: 'OK',
        type: 'success',
        center: true,
      });
    } else {
      console.error('Form submission failed:', response.message);
      ElMessageBox.alert('Failed to submit application: ' + response.message, 'Error', {
        confirmButtonText: 'OK',
        type: 'error',
        center: true,
      });
    }
  } catch (error) {
    console.error('Error submitting application:', error);
    ElMessageBox.alert('An error occurred while submitting the application.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  }
};

// 在组件挂载时调用获取最新上传作业的函数
onMounted(() => {
  fetchLatestUpload();
});
</script>

<template>
  <div v-if="studentUploadContent">
    <h2>Latest Upload Content</h2>
    <p>{{ studentUploadContent }}</p>
  </div>
  <div>
    <h2>Select Your Preferred Times</h2>
    <el-form label-width="auto" style="max-width: 600px;">
      <el-form-item label="First Choice">
        <el-date-picker
            v-model="firstPreference"
            type="datetime"
            placeholder="Select first preference"
        />
      </el-form-item>

      <el-form-item label="Second Choice">
        <el-date-picker
            v-model="secondPreference"
            type="datetime"
            placeholder="Select second preference"
        />
      </el-form-item>

      <el-form-item label="Third Choice">
        <el-date-picker
            v-model="thirdPreference"
            type="datetime"
            placeholder="Select third preference"
        />
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="onSubmit">Submit</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<style scoped lang="scss">

h2 {
  color: #6a5acd;
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 20px;
  text-align: center;
}

/* 上方文本的背景和样式 */
p {
  font-size: 16px;
  line-height: 1.6;
  color: #333;
  background-color: rgba(255, 255, 255, 0.8); /* 添加浅色背景 */
  padding: 20px; /* 增加内边距 */
  border-radius: 10px; /* 圆角背景 */
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1); /* 添加轻微阴影 */
  max-width: 800px; /* 设置最大宽度 */
  /* 水平居中，并与下方元素保持间距 */
  margin: 0 auto 20px;
}

.el-form {
  width: 300px;
  margin: 20px auto;
  padding: 40px;
  background-color: #fff;
  border-radius: 15px;
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.1);
  border: 1px solid #dcdfe6;
}

.el-form-item {
  margin: 0 auto;
  margin-bottom: 30px;
}

.el-date-picker {
  width: 100%;
  border-radius: 10px;
  font-size: 16px;
  padding: 10px;
}

.el-input {
  border-radius: 10px;
  font-size: 16px;
  padding: 10px;
}

/* 提交按钮样式 */
.el-button {
  width: 100%;
  max-width: 200px;
  font-size: 18px;
  font-weight: bold;
  border-radius: 12px;
  background: linear-gradient(to right, #6a5acd, #836fff);
  color: white;
  transition: background-color 0.3s ease;
  margin: 0 auto;
  display: block;
  text-align: center; /* 按钮文本水平居中 */

  align-items: center;
  /* 确保按钮文本居中 */
}



/* 提交按钮悬停效果 */
.el-button:hover {
  background: linear-gradient(to right, #836fff, #9f8fff);
  transform: scale(1.05);
  box-shadow: 0px 4px 10px rgba(131, 111, 255, 0.5);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .el-form {
    padding: 30px;
  }

  p, h2 {
    font-size: 14px;
  }

  .el-button {
    width: 100%;
  }
}

</style>
