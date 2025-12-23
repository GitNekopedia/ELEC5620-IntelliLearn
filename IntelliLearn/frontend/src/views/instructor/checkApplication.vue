<template>
  <div>
    <h2>Check Student Applications</h2>
    <el-table :data="applications" style="width: 100%">
      <el-table-column type="index" label="No." width="50" :index="index => index + 1" />
      <el-table-column prop="preferredTime" label="Preferred Time Slot">
        <template #default="scope">
          <div>
            <p>First Preference: {{ scope.row.firstPreference }}</p>
            <p>Second Preference: {{ scope.row.secondPreference }}</p>
            <p>Third Preference: {{ scope.row.thirdPreference }}</p>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="teachingRecommendation" label="Teaching Recommendation">
        <template #default="scope">
          <el-button type="info" @click="viewTeachingRecommendation(scope.row)">View</el-button>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="Status">
        <template #default="scope">
          <span>
            {{ scope.row.status === 0 ? 'Pending' : scope.row.status === 1 ? 'Accepted' : scope.row.status === 2 ? 'Rejected' : 'Unknown' }}
          </span>
        </template>
      </el-table-column>
      <el-table-column label="Actions">
        <template #default="scope">
          <el-button type="primary" @click="approveApplication(scope.row)">Approve</el-button>
          <el-button type="danger" @click="rejectApplication(scope.row)">Reject</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue';
import { getApplications, approveApplicationAPI, rejectApplicationAPI } from '@/api/instructor.js'; // 导入获取申请列表和批准、拒绝申请的接口
import { ElMessageBox, ElMessage } from 'element-plus';

// 学生申请列表
const applications = ref([]);

// 获取学生申请列表
const fetchApplications = async () => {
  try {
    const response = await getApplications();
    if (response.code === 0) {
      applications.value = response.data;
      console.log('Applications:', applications.value);
    } else {
      ElMessageBox.alert('Failed to fetch applications: ' + response.message, 'Error', {
        confirmButtonText: 'OK',
        type: 'error',
        center: true,
      });
    }
  } catch (error) {
    console.error('Error fetching applications:', error);
    ElMessageBox.alert('An error occurred while fetching applications.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  }
};

// 批准申请
const approveApplication = async (application) => {
  try {
    await approveApplicationAPI(application.id);
    ElMessage.success('Application approved successfully');
    fetchApplications();
  } catch (error) {
    console.error('Error approving application:', error);
    ElMessageBox.alert('An error occurred while approving the application.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  }
};

// 拒绝申请
const rejectApplication = async (application) => {
  try {
    await rejectApplicationAPI(application.id);
    ElMessage.success('Application rejected successfully');
    fetchApplications();
  } catch (error) {
    console.error('Error rejecting application:', error);
    ElMessageBox.alert('An error occurred while rejecting the application.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  }
};


// 查看教学建议
import { viewTeachingRecommendationAPI } from '@/api/instructor.js';

const viewTeachingRecommendation = async (application) => {
  try {
    const response = await viewTeachingRecommendationAPI(application.id);
    if (response.code === 0) {
      const data = response.data || 'No teaching recommendation available.';
      const formattedData = data.replace(/### Student's Performance Overview:/g, '<h3>Student\'s Performance Overview:</h3>')
          .replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>')
          .replace(/- (.*?)(\n|$)/g, '<li>$1</li>');
      ElMessageBox.alert(formattedData, 'Teaching Recommendation', {
        customClass: 'custom-message-box',
        showConfirmButton: true,
        confirmButtonText: 'OK',
        type: 'info',
        dangerouslyUseHTMLString: true,
        center: false,
        dangerouslyUseHTMLString: true,
      });
    } else {
      ElMessageBox.alert('Failed to fetch teaching recommendation: ' + response.message, 'Error', {
        confirmButtonText: 'OK',
        type: 'error',
        center: true,
      });
    }
  } catch (error) {
    console.error('Error fetching teaching recommendation:', error);
    ElMessageBox.alert('An error occurred while fetching the teaching recommendation.', 'Error', {
      confirmButtonText: 'OK',
      type: 'error',
      center: true,
    });
  }
};

// 在组件挂载时获取申请列表
onMounted(() => {
  fetchApplications();
});
</script>

<style scoped>
/* 标题样式 */
h2 {
  color: #6a5acd; /* 标题颜色改为紫色 */
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 20px;
  text-align: center; /* 标题居中 */
}

/* 表格样式 */
.el-table {
  margin-top: 20px;
  width: 100%;
  border-radius: 12px; /* 增加圆角 */
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1); /* 添加轻微阴影 */
}

/* 表格列标题样式 */
.el-table th {
  background-color: #f2f2f2; /* 列标题背景色 */
  color: #333;
  font-weight: bold;
  text-align: center; /* 列标题居中 */
  padding: 12px;
}

/* 表格单元格样式 */
.el-table td {
  padding: 10px;
  text-align: center; /* 单元格内容居中 */
  border-bottom: 1px solid #e0e0e0; /* 单元格底部边框 */
}

/* 调整按钮的整体布局 */
.el-button {
  margin-right: 10px;
  padding: 8px 16px; /* 增加按钮内边距 */
  font-size: 14px;
  border-radius: 8px; /* 按钮圆角 */
  font-weight: bold;
  transition: all 0.3s ease; /* 增加过渡效果 */
}

/* 按钮悬停时的效果 */
.el-button:hover {
  transform: scale(1.05); /* 悬停时轻微放大 */
}

/* 批准按钮样式 */
.el-button[type="primary"] {
  background-color: #6a5acd;
  color: white;
  border: none;
}

/* 拒绝按钮样式 */
.el-button[type="danger"] {
  background-color: #e74c3c;
  color: white;
  border: none;
}

/* 鼠标悬停时的批准和拒绝按钮样式 */
.el-button[type="primary"]:hover {
  background-color: #836fff; /* 悬停时的颜色变化 */
}

.el-button[type="danger"]:hover {
  background-color: #e57373;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .el-table {
    font-size: 14px; /* 调整小屏幕时的字体大小 */
  }

  .el-button {
    width: 100%; /* 小屏幕时按钮宽度自适应 */
    margin-bottom: 10px; /* 在小屏幕上调整按钮间距 */
  }

  h2 {
    font-size: 20px; /* 小屏幕标题稍微缩小 */
  }
}

</style>
