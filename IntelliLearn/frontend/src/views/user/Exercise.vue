<!--<script lang="ts" setup>-->
<!--import { ref, onMounted } from 'vue';-->
<!--import { getLatestExercise, uploadStudentExercise } from '@/api/user.js'; // 导入获取最新练习和上传习题的函数-->
<!--import { ElMessageBox, ElMessage } from 'element-plus';-->

<!--const exerciseData = ref({-->
<!--  content: '',-->
<!--  assignedTime: '',-->
<!--  status: ''-->
<!--});-->

<!--const additionalContent = ref(''); // 用户输入的内容-->
<!--const exerciseText = ref(''); // 保存从content中提取的text-->

<!--// 提交练习问题和答案-->
<!--const onSubmit = async () => {-->
<!--  try {-->
<!--    if (!additionalContent.value.trim()) {-->
<!--      ElMessageBox.alert('Please provide your answer before submitting.', 'Error', {-->
<!--        confirmButtonText: 'OK',-->
<!--        type: 'warning',-->
<!--        center: true,-->
<!--      });-->
<!--      return;-->
<!--    }-->

<!--    // 拼接问题和答案-->
<!--    const uploadContent = `${exerciseText.value}\nAnswer: ${additionalContent.value}`;-->

<!--    // 调用上传接口-->
<!--    const response = await uploadStudentExercise(uploadContent);-->
<!--    if (response.code === 0) {-->
<!--      ElMessageBox.alert('Exercise uploaded successfully.', 'Success', {-->
<!--        confirmButtonText: 'OK',-->
<!--        type: 'success',-->
<!--        center: true,-->
<!--      });-->
<!--      additionalContent.value = ''; // 清空回答框-->
<!--    } else {-->
<!--      ElMessageBox.alert('Failed to upload exercise: ' + response.message, 'Error', {-->
<!--        confirmButtonText: 'OK',-->
<!--        type: 'error',-->
<!--        center: true,-->
<!--      });-->
<!--    }-->
<!--  } catch (error) {-->
<!--    console.error('Error uploading exercise:', error);-->
<!--    ElMessageBox.alert('An error occurred while uploading the exercise.', 'Error', {-->
<!--      confirmButtonText: 'OK',-->
<!--      type: 'error',-->
<!--      center: true,-->
<!--    });-->
<!--  }-->
<!--};-->

<!--// 获取最新练习信息-->
<!--const fetchLatestExercise = async () => {-->
<!--  try {-->
<!--    const response = await getLatestExercise();-->
<!--    if (response.code === 0) {-->
<!--      exerciseData.value = response.data;-->

<!--      // 假设 `exerciseData.value.content` 是一个 JSON 格式-->
<!--      extractExerciseText(exerciseData.value.content);-->
<!--    } else {-->
<!--      ElMessageBox.alert('Failed to fetch exercise: ' + response.message, 'Error', {-->
<!--        confirmButtonText: 'OK',-->
<!--        type: 'error',-->
<!--        center: true,-->
<!--      });-->
<!--    }-->
<!--  } catch (error) {-->
<!--    console.error('Error fetching latest exercise:', error);-->
<!--    ElMessageBox.alert('An error occurred while fetching the latest exercise.', 'Error', {-->
<!--      confirmButtonText: 'OK',-->
<!--      type: 'error',-->
<!--      center: true,-->
<!--    });-->
<!--  }-->
<!--};-->

<!--// 提取 `text` 部分-->
<!--const extractExerciseText = (content) => {-->
<!--  try {-->
<!--    // 假设 `content` 是一个 JSON 格式的字符串-->
<!--    const parsedContent = JSON.parse(content);-->
<!--    if (parsedContent && parsedContent.candidates && parsedContent.candidates.length > 0) {-->
<!--      // 假设问题存储在 `candidates[0].content.parts[0].text` 中-->
<!--      exerciseText.value = parsedContent.candidates[0].content.parts[0].text;-->
<!--      console.log('Extracted exercise text:', exerciseText.value);-->
<!--    }-->
<!--  } catch (e) {-->
<!--    console.error('Failed to parse exercise content:', e);-->
<!--  }-->
<!--};-->

<!--// 在组件挂载时调用获取最新练习的函数-->
<!--onMounted(() => {-->
<!--  fetchLatestExercise();-->
<!--});-->
<!--</script>-->

<!--<template>-->
<!--  <div v-if="exerciseText">-->
<!--    <h2>Latest Exercise</h2>-->
<!--    <p><strong>Exercise Status:</strong> {{ exerciseData.status }}</p>-->
<!--    <el-form label-width="auto" :style="{ maxWidth: '1000px', marginBottom: '40px' }">-->
<!--      <el-form-item label="Questions">-->
<!--        <el-input-->
<!--            type="textarea"-->
<!--            v-model="exerciseText"-->
<!--            :disabled="true"-->
<!--            rows="15"-->
<!--            :style="{ width: '100%', height: '300px' }"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item label="Your Answer">-->
<!--        <el-input-->
<!--            type="textarea"-->
<!--            v-model="additionalContent"-->
<!--            rows="10"-->
<!--            placeholder="Add your content here..."-->
<!--            :style="{ width: '100%', height: '200px' }"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item>-->
<!--        <el-button type="primary" @click="onSubmit">Submit</el-button>-->
<!--      </el-form-item>-->
<!--    </el-form>-->
<!--  </div>-->
<!--  <div v-else>-->
<!--    <p>Loading exercise information...</p>-->
<!--  </div>-->
<!--</template>-->

<!--<style scoped lang="scss">-->
<!--h2 {-->
<!--  color: #42b983;-->
<!--  margin-bottom: 20px;-->
<!--}-->
<!--p {-->
<!--  font-size: 16px;-->
<!--  line-height: 1.6;-->
<!--  margin-bottom: 10px;-->
<!--}-->
<!--.el-form-item {-->
<!--  margin-bottom: 30px;-->
<!--}-->
<!--</style>-->

<!--                                 上面是gemini， 下面是chatGPT                          -->


<script lang="ts" setup>
import { ref, onMounted } from 'vue';
import { getLatestExercise, uploadStudentExercise } from '@/api/user.js'; // 导入获取最新练习和上传习题的函数
import { ElMessageBox, ElMessage } from 'element-plus';

const exerciseData = ref({
  content: '',
  assignedTime: '',
  status: ''
});

const additionalContent = ref(''); // 用户输入的内容

// 提交练习问题和答案
const onSubmit = async () => {
  try {
    if (!additionalContent.value.trim()) {
      ElMessageBox.alert('Please generate test first.', 'Error', {
        confirmButtonText: 'OK',
        type: 'warning',
        center: true,
      });
      return;
    }

    // 拼接问题和答案
    const uploadContent = `${exerciseData.value.content}\nAnswer: ${additionalContent.value}`;

    // 调用上传接口
    const response = await uploadStudentExercise(uploadContent);
    if (response.code === 0) {
      ElMessageBox.alert('Exercise uploaded successfully.', 'Success', {
        confirmButtonText: 'OK',
        type: 'success',
        center: true,
      });
      additionalContent.value = ''; // 清空回答框
    } else {
      ElMessageBox.alert('Failed to upload exercise: ' + response.message, 'Error', {
        confirmButtonText: 'OK',
        type: 'error',
        center: true,
      });
    }
  } catch (error) {
    console.error('Error uploading exercise:', error);
    ElMessageBox.alert('Please generate test first.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  }
};

// 获取最新练习信息
const fetchLatestExercise = async () => {
  try {
    const response = await getLatestExercise();
    console.log(response);
    if (response.code === 0) {
      exerciseData.value = response.data;
      console.log(exerciseData);
    } else {
      ElMessageBox.alert('Failed to fetch exercise: ' + response.message, 'Error', {
        confirmButtonText: 'OK',
        type: 'error',
        center: true,
      });
    }
  } catch (error) {
    console.error('Error fetching latest exercise:', error);
    ElMessageBox.alert('Please generate test first.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  }
};


// 在组件挂载时调用获取最新练习的函数
onMounted(() => {
  fetchLatestExercise();
});
</script>

<template>
  <div v-if="exerciseData.content">
    <h2>Latest Exercise</h2>
    <el-form label-width="auto" :style="{ maxWidth: '1000px', marginBottom: '40px' }">
      <el-form-item label="Questions">
        <el-input
            type="textarea"
            v-model="exerciseData.content"
            :disabled="true"
            rows="15"
            :style="{ width: '100%', height: '250px' }"
        />
      </el-form-item>
      <el-form-item label="Your Answer">
        <el-input
            type="textarea"
            v-model="additionalContent"
            rows="8"
            placeholder="Add your content here..."
            :style="{ width: '100%', height: '160px' }"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="onSubmit">Submit</el-button>
      </el-form-item>
    </el-form>
  </div>
  <div v-else>
    <p>Loading exercise information...</p>
  </div>
</template>

<style scoped lang="scss">
h2 {
  color: #6a5acd; /* 标题颜色调整为渐变紫色 */
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 20px;
  text-align: center;
}

p {
  font-size: 16px;
  line-height: 1.6;
  color: #333;
  margin-bottom: 15px;
}

.el-form {
  max-width: 650px;
  margin: 20px auto;
  padding: 40px;
  background-color: #fff;
  border-radius: 15px;
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.1);
  border: 1px solid #dcdfe6;
}

.el-form-item {
  margin-bottom: 30px;
}

.el-input {
  border-radius: 10px;
  font-size: 16px;
  padding: 10px;
}

/* 提交按钮样式 */
.el-button {
  width: 100%;
  max-width: 250px;
  padding: 12px 24px;
  font-size: 18px;
  font-weight: bold;
  border-radius: 12px;
  background: linear-gradient(to right, #6a5acd, #836fff);
  color: white;
  transition: background-color 0.3s ease;
  display: flex;
  justify-content: center;
  margin: 0 auto;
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
