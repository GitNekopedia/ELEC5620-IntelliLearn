<script lang="ts" setup>
import { ref, onMounted } from 'vue';
import { getSubjects, getStudentInfo, generateExercise } from '@/api/user.js';
import { ElMessageBox } from 'element-plus';
import { getSubjectNameById } from '@/utils/subjectUtils';

const studentInfo = ref(null);
const options = ref([]);
const loading = ref(false); // 新增 loading 变量

// 生成练习
const handleGenerateExercise = async () => {
  loading.value = true; // 启动加载动画
  try {
    const response = await generateExercise();
    if (response.code === 0) {
      ElMessageBox.alert('Exercise generated successfully. Please don\'t click repeatedly', 'Success', {
        confirmButtonText: 'OK',
        type: 'success',
        center: true,
      });
    } else {
      ElMessageBox.alert('Failed to generate exercise: ' + response.message, 'Error', {
        confirmButtonText: 'OK',
        type: 'error',
        center: true,
      });
    }
  } catch (error) {
    ElMessageBox.alert('Please complete the profile setup first.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  } finally {
    loading.value = false; // 请求完成后关闭加载动画
  }
};

// 获取学科列表
const getSubjectList = async () => {
  try {
    let result = await getSubjects();
    options.value = result.data;
  } catch (error) {
    ElMessageBox.alert('Please complete the profile setup first.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  }
};

// 获取学生信息
const fetchStudentInfo = async () => {
  try {
    const response = await getStudentInfo();
    if (response.code === 0) {
      studentInfo.value = response.data;
      const subjectId = studentInfo.value.subjectId;
      if (subjectId) {
        const subjectName = getSubjectNameById(subjectId, options.value);
        studentInfo.value.subjectName = subjectName;
      }
    } else {
      ElMessageBox.alert('Failed to fetch student information: ' + response.message, 'Error', {
        confirmButtonText: 'OK',
        type: 'error',
        center: true,
      });
    }
  } catch (error) {
    ElMessageBox.alert('Please complete the profile setup first.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  }
};

// 组件挂载时获取数据
onMounted(async () => {
  await getSubjectList();
  await fetchStudentInfo();
});
</script>

<template>
  <div v-if="studentInfo && options.length > 0">
    <h2>Student Information</h2>
    <p><strong>Name:</strong> {{ studentInfo.name }}</p>
    <p><strong>Gender:</strong> {{ studentInfo.gender }}</p>
    <p><strong>Subject:</strong> {{ studentInfo.subjectName }}</p>
    <p><strong>Grade:</strong> {{ studentInfo.grade }}</p>
    <p><strong>Email:</strong> {{ studentInfo.email }}</p>
    <p><strong>Goal:</strong> {{ studentInfo.goal }}</p>
    <p><strong>Additional Notes:</strong> {{ studentInfo.additionalNotes }}</p>
  </div>
  <div>
    <p>This is your latest information form, check it and you can generate exercise!</p>
  </div>
  <div class="mb-4">
    <el-button type="primary" @click="handleGenerateExercise" :disabled="loading">
      <span v-if="!loading">Generate Exercise</span>
      <span v-else>Loading...</span> <!-- 按钮文本更改为加载状态 -->
    </el-button>
  </div>
  <!-- 加载动画 -->
  <el-loading v-if="loading" class="loading-indicator" />
</template>

<style scoped lang="scss">
/* 外层容器样式 */
.info-container {
  max-width: 650px;
  margin: 20px auto;
  padding: 40px;
  background-color: #fff;
  border-radius: 15px;
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.1);
  border: 1px solid #dcdfe6;
  text-align: center; /* 使文字居中 */
}

/* 段落样式 */
p {
  font-size: 16px;
  line-height: 1.6;
  margin-bottom: 15px;
  color: #333;
  text-align: center;
}

/* 加粗文本样式，设置为块级元素保证每个字段独占一行 */


/* 标题样式 */
h2 {
  color: #6a5acd;
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 20px;
  text-align: center; /* 标题居中 */
}
/* 外层容器样式 */
div {
  max-width: 650px;
  margin: 20px auto; /* 页面居中 */
  padding: 40px;
  background-color: #fff; /* 背景颜色 */
  border-radius: 15px; /* 圆角效果 */
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.1); /* 增加阴影 */
  border: 1px solid #dcdfe6; /* 设置边框 */
}

/* 按钮容器样式 */
.mb-4 {
  margin-bottom: 20px; /* 为按钮容器增加间距 */
  display: flex;
  justify-content: center; /* 让按钮居中显示 */
}

/* 按钮样式 */
.el-button {
  padding: 12px 24px;
  font-size: 18px;
  border-radius: 12px; /* 圆角按钮 */
  font-weight: bold;
  background: linear-gradient(to right, #6a5acd, #836fff); /* 按钮渐变紫色 */
  color: white;
  transition: background-color 0.3s ease;
}

/* 按钮悬停效果 */
.el-button:hover {
  background: linear-gradient(to right, #836fff, #9f8fff); /* 悬停时渐变颜色 */
  border-color: #836fff;
  transform: scale(1.05); /* 增加轻微放大效果 */
  box-shadow: 0px 4px 10px rgba(131, 111, 255, 0.5); /* 添加阴影效果 */
}

/* 响应式设计 */
@media (max-width: 768px) {
  div {
    padding: 30px;
  }

  p {
    font-size: 14px; /* 小屏幕上字体略微减小 */
  }

  .el-button {
    width: 100%; /* 按钮在小屏幕下宽度为100% */
  }

  h2 {
    font-size: 20px; /* 小屏幕上的标题字体大小略微减小 */
  }
}

</style>

