<script lang="ts" setup>
import { ref, onMounted } from 'vue';
import { getLatestUpload, generateReport, generateTeachingRecommendation } from '@/api/user.js';
import { ElMessageBox, ElMessage } from 'element-plus';

const latestUpload = ref({
  uploadId: '',
  content: '',
});
const loading = ref(false); // 新增loading变量

// 获取学生上传的最新作业
const fetchLatestUpload = async () => {
  try {
    const response = await getLatestUpload();
    if (response.code === 0) {
      latestUpload.value = response.data;
      console.log('Latest upload data:', latestUpload.value);
    } else {
      ElMessageBox.alert('Failed to fetch latest upload: ' + response.message, 'Error', {
        confirmButtonText: 'OK',
        type: 'error',
        center: true,
      });
    }
  } catch (error) {
    console.error('Error fetching latest upload:', error);
    ElMessageBox.alert('Please choose time slots fist.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  }
};

// 调用生成报告的接口
const onGenerateReport = async () => {
  loading.value = true; // 开启加载动画
  try {
    await generateReport(latestUpload.value.uploadId);
    await generateTeachingRecommendation();

    // 成功生成报告后的消息弹框
    ElMessageBox.alert('Report has been generated successfully!', 'Success', {
      confirmButtonText: 'OK',
      type: 'success',
      center: true,
    });
  } catch (error) {
    console.error('Error generating report:', error);
    ElMessageBox.alert('An error occurred while generating the report.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  } finally {
    loading.value = false; // 请求完成后关闭加载动画
  }
};

// 在组件挂载时调用获取最新上传的函数
onMounted(() => {
  fetchLatestUpload();
});
</script>

<template>
  <div v-if="latestUpload.content">
    <h2>Student's Latest Upload</h2>
    <el-form label-width="auto" :style="{ maxWidth: '1200px', marginBottom: '40px' }">
      <el-form-item>
        <el-input
            type="textarea"
            v-model="latestUpload.content"
            :disabled="true"
            rows="17"
            :style="{ width: '100%', height: '500px', fontSize: '18px', color: '#000000' }"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="onGenerateReport" :disabled="loading">
          <span v-if="!loading">Generate Report</span>
          <span v-else>Loading...</span>
        </el-button>
      </el-form-item>
    </el-form>
  </div>
  <div v-else>
    <p>Loading uploaded content...</p>
  </div>
</template>

<style scoped lang="scss">
/* 标题样式 */
/* 外层容器的样式，使用 flex 布局确保内容居中 */
.outer-container {
  text-align: center; /* 添加此行以使文字居中 */
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
  height: 6vh;
}

h2 {
  color: #6a5acd;
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 20px;
  text-align: center;
}

.el-form {
  padding: 40px;
  background-color: #fff;
  border-radius: 15px;
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.1);
  border: 1px solid #dcdfe6;
  margin: 0 auto;
  text-align: center; /* 添加此行以使文字居中 */
}

.el-input[type='textarea'] {
  border-radius: 10px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  background-color: #f9f9f9;
  font-size: 18px;
  color: #000;
  line-height: 1.8;
  border: 1px solid #dcdfe6;
  width: 100%;
  height: 500px;

}

.el-button {
  width: 200px;
  font-size: 18px;
  font-weight: bold;
  border-radius: 12px;
  background: linear-gradient(to right, #6a5acd, #836fff);
  color: white;
  transition: background-color 0.3s ease;
  margin: 20px auto 0;
  display: block;
}

.el-button:hover {
  background: linear-gradient(to right, #836fff, #9f8fff);
  transform: scale(1.05);
  box-shadow: 0px 4px 10px rgba(131, 111, 255, 0.5);
}

@media (max-width: 768px) {
  .el-input[type='textarea'] {
    font-size: 16px;
    height: 300px;
  }

  .el-button {
    width: 100%;
  }

  h2 {
    font-size: 20px;
  }
}
</style>