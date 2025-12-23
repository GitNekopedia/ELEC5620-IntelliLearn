<!--<script lang="ts" setup>-->
<!--import {reactive, ref} from 'vue'-->
<!--import {getSubjects, saveStudentInfo} from '@/api/user.js'-->

<!--// do not use same name with ref-->
<!--const form = reactive({-->
<!--  name: '',-->
<!--  gender: '',-->
<!--  subject: null,-->
<!--  grade: '',-->
<!--  email: '',-->
<!--  goal: '',-->
<!--  additionalNote: '',-->
<!--})-->

<!--const getSubjectList = async () =>{-->
<!--  let result = await getSubjects()-->
<!--  options.value = result.data-->
<!--  console.log(options.value)-->
<!--}-->
<!--getSubjectList()-->

<!--const options = ref([])-->


<!--const onSubmit = async () => {-->
<!--  try {-->
<!--    let response = await saveStudentInfo(form);-->

<!--    console.log(response.code)-->
<!--    // 检查响应状态码，通常如果状态码为 200，表示请求成功-->
<!--    if (response.code === 0) {-->
<!--      console.log('Form submitted successfully:', response.data.message);-->
<!--    } else {-->
<!--      console.error('Form submission failed:', response.data.message);-->
<!--    }-->
<!--  } catch (error) {-->
<!--    console.error('Error submitting form:', error);-->
<!--  }-->
<!--};-->


<!--</script>-->

<!--<template>-->
<!--  <el-form :model="form" label-width="auto" style="max-width: 600px">-->
<!--    <el-form-item label="Your name">-->
<!--      <el-input v-model="form.name" />-->
<!--    </el-form-item>-->

<!--    <el-form-item label="Gender">-->
<!--      <el-select v-model="form.gender" placeholder="please select your gender">-->
<!--        <el-option label="Male" value="Male" />-->
<!--        <el-option label="Female" value="Female" />-->
<!--      </el-select>-->
<!--    </el-form-item>-->

<!--    <el-form-item label="Subject">-->
<!--      <el-select-->
<!--          v-model="form.subject"-->
<!--          placeholder="Select"-->
<!--          size="large"-->
<!--          style="width: 300px"-->
<!--      >-->
<!--        <el-option-->
<!--            v-for="item in options"-->
<!--            :key="item.id"-->
<!--            :label="item.subject"-->
<!--            :value="item.id"-->
<!--        />-->
<!--      </el-select>-->
<!--    </el-form-item>-->

<!--    <el-form-item label="Grade">-->
<!--      <el-select v-model="form.grade" placeholder="please select your grade">-->
<!--        <el-option label="Grade 7" value="Grade 7" />-->
<!--        <el-option label="Grade 8" value="Grade 8" />-->
<!--        <el-option label="Grade 9" value="Grade 9" />-->
<!--      </el-select>-->
<!--    </el-form-item>-->

<!--    <el-form-item label="Email">-->
<!--      <el-input v-model="form.email" />-->
<!--    </el-form-item>-->

<!--    <el-form-item label="Goal">-->
<!--      <el-input v-model="form.goal" />-->
<!--    </el-form-item>-->

<!--    <el-form-item label="Additional Note">-->
<!--      <el-input v-model="form.additionalNote" />-->
<!--    </el-form-item>-->
<!--    <el-form-item>-->
<!--      <el-button type="primary" @click="onSubmit">Submit</el-button>-->
<!--    </el-form-item>-->

<!--  </el-form>-->



<!--</template>-->

<!--<style scoped lang="scss">-->

<!--</style>-->


<script lang="ts" setup>
import { reactive, ref } from 'vue';
import { getSubjects, saveStudentInfo } from '@/api/user.js'; // 导入 saveStudentInfo 函数
import { ElMessageBox } from 'element-plus';


const validateForm = () => {
  if (!form.name) {
    ElMessageBox.alert('Name is required.', 'Validation Error', {
      confirmButtonText: 'OK',
      type: 'warning',
      center: true,
    });
    return false;
  }
  if (!form.subjectId) {
    ElMessageBox.alert('Subject is required.', 'Validation Error', {
      confirmButtonText: 'OK',
      type: 'warning',
      center: true,
    });
    return false;
  }
  if (!form.grade) {
    ElMessageBox.alert('Grade is required.', 'Validation Error', {
      confirmButtonText: 'OK',
      type: 'warning',
      center: true,
    });
    return false;
  }
  if (!form.email) {
    ElMessageBox.alert('Email is required.', 'Validation Error', {
      confirmButtonText: 'OK',
      type: 'warning',
      center: true,
    });
    return false;
  }
  return true;
};


// 定义表单的 reactive 数据
const form = reactive({
  name: '',
  gender: '',
  subjectId: null, // 保存学科 ID
  grade: '',
  email: '',
  goal: '',
  additionalNotes: '',
});

// 定义获取学科列表的函数
const options = ref([]);

// 获取学科列表
const getSubjectList = async () => {
  try {
    let result = await getSubjects();
    options.value = result.data;
    console.log('Subjects:', options.value);
  } catch (error) {
    console.error('Error fetching subjects:', error);
  }
};
getSubjectList();

// 获取学科名称的方法
const getSubjectNameById = (subjectId) => {
  const subject = options.value.find(item => item.id === subjectId);
  return subject ? subject.subject : 'Unknown Subject';
};

// 提交表单的函数
const onSubmit = async () => {
  // 校验表单数据
  if (!validateForm()) {
    return;
  }
  console.log('Form data before submit:', form);
  try {
    let response = await saveStudentInfo(form);

    console.log(response.code);
    if (response.code === 0) {
      console.log('Form submitted successfully:', response.message);

      // 映射学科 ID 到学科名称
      const subjectName = getSubjectNameById(form.subjectId);
      console.log('Submitted Subject Name:', subjectName);

      // 弹窗提示提交成功并点击确认
      ElMessageBox.alert('Form submitted successfully!', 'Success', {
        confirmButtonText: 'OK',
        type: 'success',
        center: true, // 确保弹窗居中显示
      }).then(() => {
        console.log('User confirmed the success message.');
      }).catch(() => {
        console.error('User closed the success message without confirming.');
      });

    } else {
      console.error('Form submission failed:', response.message);
      ElMessageBox.alert('Form submission failed: ' + response.message, 'Error', {
        confirmButtonText: 'OK',
        type: 'error',
        center: true, // 确保弹窗居中显示
      });
    }
  } catch (error) {
    console.error('Error submitting form:', error);
    ElMessageBox.alert('An error occurred while submitting the form.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true, // 确保弹窗居中显示
    });
  }
};

</script>

<template>
  <el-form :model="form" label-width="auto" style="max-width: 600px">
    <el-form-item label="Your name">
      <el-input v-model="form.name" />
    </el-form-item>

    <el-form-item label="Gender">
      <el-select v-model="form.gender" placeholder="please select your gender">
        <el-option label="Male" value="Male" />
        <el-option label="Female" value="Female" />
      </el-select>
    </el-form-item>

    <el-form-item label="Subject">
      <el-select v-model="form.subjectId" placeholder="Select" size="large" style="width: 300px">
        <el-option v-for="item in options" :key="item.id" :label="item.subject" :value="item.id" />
      </el-select>
    </el-form-item>

    <el-form-item label="Grade">
      <el-select v-model="form.grade" placeholder="please select your grade">
        <el-option label="Grade 7" value="Grade 7" />
        <el-option label="Grade 8" value="Grade 8" />
        <el-option label="Grade 9" value="Grade 9" />
      </el-select>
    </el-form-item>

    <el-form-item label="Email">
      <el-input v-model="form.email" />
    </el-form-item>

    <el-form-item label="Goal">
      <el-input v-model="form.goal" />
    </el-form-item>

    <el-form-item label="Additional Note">
      <el-input v-model="form.additionalNotes" />
    </el-form-item>

    <el-form-item>
      <el-button type="primary" @click="onSubmit">Submit</el-button>
    </el-form-item>

  </el-form>
</template>

<style scoped lang="scss">
/* 设置表单整体的布局和样式 */
.el-form {
  margin: 20px auto; /* 使表单居中 */
  padding: 40px; /* 增加内边距 */
  border: 1px solid #dcdfe6; /* 设置表单的边框 */
  border-radius: 15px; /* 圆角 */
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.1); /* 添加阴影效果 */
  background-color: #fff; /* 背景颜色 */
  max-width: 650px; /* 增加表单的最大宽度 */
}

/* 调整表单标签和输入框的对齐 */
.el-form-item {
  margin-bottom: 25px; /* 增加表单项的下方间距 */
  display: flex; /* 使用 flexbox 布局 */
  align-items: center; /* 标签与输入框垂直居中对齐 */
}

.el-form-item label {
  width: 150px; /* 统一设置标签宽度，确保对齐 */
  text-align: right; /* 标签右对齐 */
  margin-right: 10px; /* 标签与输入框之间的间距 */
}

/* 输入框样式 */
.el-input,
.el-select {
  flex: 1; /* 输入框自动填满剩余空间 */
  font-size: 16px; /* 增加字体大小 */
  border-radius: 10px; /* 输入框圆角 */
  padding: 10px; /* 输入框内边距 */
}

/* 提交按钮居中 */
.el-form-item:last-child {
  justify-content: center; /* 使用 flexbox 让按钮居中 */
}

/* 按钮样式 */
.el-button {
  width: 100%; /* 按钮宽度100% */
  max-width: 250px; /* 设置最大宽度 */
  font-size: 18px; /* 按钮字体增大 */
  padding: 12px; /* 增加按钮的内边距 */
  border-radius: 12px; /* 按钮圆角 */
  font-weight: bold; /* 按钮文字加粗 */
  margin-left: auto;
  margin-right: auto; /* 手动调节按钮的居中 */
  background: linear-gradient(to right, #6a5acd, #836fff); /* 按钮渐变紫色 */
  color: white; /* 按钮文字颜色 */
  transition: background-color 0.3s ease; /* 增加按钮的过渡效果 */
}

/* 鼠标悬停时按钮的效果 */
.el-button:hover {
  background: linear-gradient(to right, #836fff, #9f8fff); /* 悬停时渐变颜色 */
  border-color: #836fff; /* 改变边框颜色 */
}

</style>