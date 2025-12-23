<!--<template>-->
<!--  <div v-if="latestReport.reportContent">-->
<!--    <h2>Student's Latest Report</h2>-->
<!--    <el-form label-width="auto" :style="{ maxWidth: '1200px', marginBottom: '40px' }">-->
<!--      <el-form-item>-->
<!--        <el-input-->
<!--            type="textarea"-->
<!--            v-model="reportText"-->
<!--            :disabled="true"-->
<!--            rows="20"-->
<!--            :style="{ width: '100%', height: '500px', fontSize: '18px', color: '#000000' }"-->
<!--        />-->
<!--      </el-form-item>-->
<!--    </el-form>-->
<!--  </div>-->
<!--  <div v-else>-->
<!--    <p>Loading Report...</p>-->
<!--  </div>-->
<!--</template>-->

<!--<script lang="ts" setup>-->
<!--import { ref, onMounted } from 'vue';-->
<!--import { getReport } from '@/api/user.js'; // 导入获取最新上传和生成报告的函数-->

<!--// 学生的最新报告-->
<!--const latestReport = ref({-->
<!--  id: '',-->
<!--  uploadId: '',-->
<!--  reportContent: '',-->
<!--  reportTime: '',-->
<!--});-->

<!--// 提取出的文本内容-->
<!--const reportText = ref('');-->

<!--const getReportContent = async () => {-->
<!--  try {-->
<!--    const response = await getReport();-->
<!--    if (response && response.code === 0) {-->
<!--      latestReport.value = response.data;-->

<!--      // 解析 reportContent 并提取 text 内容-->
<!--      try {-->
<!--        const parsedContent = JSON.parse(latestReport.value.reportContent);-->
<!--        if (parsedContent && parsedContent.candidates && parsedContent.candidates.length > 0) {-->
<!--          reportText.value = parsedContent.candidates[0].content.parts[0].text;-->
<!--        } else {-->
<!--          console.error('Failed to parse report content: invalid structure');-->
<!--        }-->
<!--      } catch (error) {-->
<!--        console.error('Error parsing report content:', error);-->
<!--      }-->
<!--    } else {-->
<!--      console.error('Failed to fetch report:', response.message);-->
<!--    }-->
<!--  } catch (error) {-->
<!--    console.error('Error fetching report:', error);-->
<!--  }-->
<!--};-->

<!--// 在组件挂载时调用获取最新报告的函数-->
<!--onMounted(() => {-->
<!--  getReportContent();-->
<!--});-->
<!--</script>-->

<!--<style scoped lang="scss">-->
<!--h2 {-->
<!--  color: #42b983;-->
<!--  margin-bottom: 20px;-->
<!--}-->
<!--p {-->
<!--  font-size: 18px;-->
<!--  line-height: 1.6;-->
<!--  margin-bottom: 10px;-->
<!--  color: #000000;-->
<!--}-->
<!--.el-form-item {-->
<!--  margin-bottom: 30px;-->
<!--}-->
<!--</style>-->

<!--                                 上面是gemini， 下面是chatGPT                          -->

<template>
  <div v-if="latestReport.reportContent">
    <h2>Student's Latest Report</h2>
    <el-form label-width="auto" :style="{ maxWidth: '1200px', marginBottom: '40px' }">
      <el-form-item>
        <el-input
            type="textarea"
            v-model="latestReport.reportContent"
            :disabled="true"
            rows="22"
            :style="{ width: '100%', height: '500px', fontSize: '18px', color: '#000000' }"
        />
      </el-form-item>
    </el-form>
  </div>
  <div v-else>
    <p>Loading Report...</p>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue';
import { getReport } from '@/api/user.js'; // 导入获取最新上传和生成报告的函数

// 学生的最新报告
const latestReport = ref({
  id: '',
  uploadId: '',
  reportContent: '',
  reportTime: '',
});


const getReportContent = async () => {
  try {
    const response = await getReport();
    if (response && response.code === 0) {
      latestReport.value = response.data;
    } else {
      console.error('Failed to fetch report:', response.message);
    }
  } catch (error) {
    console.error('Error fetching report:', error);
  }
};

// 在组件挂载时调用获取最新报告的函数
onMounted(() => {
  getReportContent();
});
</script>

<style scoped lang="scss">
h2 {
  color: #6a5acd; /* 调整标题颜色为渐变紫色，保持一致 */
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 20px;
  text-align: center; /* 标题居中 */
}

p {
  font-size: 18px;
  line-height: 1.6;
  margin-bottom: 10px;
  color: #333; /* 修改提示文本颜色 */
  text-align: center; /* 提示文字居中 */
}

/* 表单容器 */
.el-form {
  max-width: 800px; /* 设置表单最大宽度 */
  width: 100%; /* 使表单宽度自适应 */
  margin: 0 auto; /* 表单居中 */
  padding: 30px;
  background-color: #fff; /* 保持背景色一致 */
  border-radius: 15px; /* 圆角 */
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.1); /* 增加阴影 */
  border: 1px solid #dcdfe6;
  height: 600px;
}

/* 表单项的样式 */
.el-form-item {
  margin-bottom: 30px;
}

/* 文本区域样式 */
.el-input[type='textarea'] {
  border-radius: 10px; /* 圆角 */
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1); /* 添加阴影效果 */
  background-color: #f9f9f9; /* 背景颜色 */
  font-size: 18px;
  color: #000;
  line-height: 1.8;
  border: 1px solid #dcdfe6;
  width: 100%;
  height: 500px; /* 固定文本区域高度 */
}

/* 响应式设计 */
@media (max-width: 768px) {
  .el-form {
    max-width: 100%; /* 小屏幕下宽度自适应 */
    padding: 20px; /* 缩小内边距 */
  }

  .el-input[type='textarea'] {
    font-size: 16px; /* 在小屏幕上调整字体大小 */
    height: 300px; /* 调整文本区域高度以适应小屏幕 */
  }

  h2 {
    font-size: 20px; /* 小屏幕上的标题字体大小略微减小 */
  }
}

</style>
