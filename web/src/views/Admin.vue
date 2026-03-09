<template>
  <div class="admin">
    <section class="card admin-header">
      <div class="admin-title">
        <h2 class="section-title admin-title-main">后台管理</h2>
        <span class="muted admin-subtitle">内容管理、用户管理、数据统计与风险审核</span>
      </div>
      <div class="admin-actions">
        <button class="btn btn-outline" type="button" @click="loadAll">刷新数据</button>
      </div>
    </section>

    <section class="grid grid-3 stats-grid">
      <div class="card stat-card">
        <h3>用户总数</h3>
        <p class="stat-value">{{ stats.totalUsers }}</p>
        <p class="muted">学生人数：{{ stats.totalStudents }}</p>
      </div>
      <div class="card stat-card">
        <h3>内容总量</h3>
        <p class="stat-value">文章 {{ stats.totalArticles }} · 案例 {{ stats.totalCases }}</p>
        <p class="muted">测试记录：{{ stats.totalTests }}</p>
      </div>
      <div class="card stat-card">
        <h3>预警发布</h3>
        <div class="form">
          <input v-model="alertForm.title" class="input" type="text" placeholder="预警标题" />
          <textarea v-model="alertForm.content" class="input textarea" rows="3" placeholder="预警内容"></textarea>
          <button class="btn btn-primary" type="button" @click="publish">发布预警</button>
        </div>
      </div>
    </section>

    <section class="card content-card">
      <h3>知识文章管理</h3>
      <div class="form inline">
        <input v-model="articleForm.title" class="input" type="text" placeholder="标题" />
        <input v-model="articleForm.category" class="input" type="text" placeholder="分类" />
        <input v-model="articleForm.tags" class="input" type="text" placeholder="关键词" />
        <div class="upload-line">
          <label class="input upload-trigger">
            {{ articleUploading ? "上传中..." : "上传封面" }}
            <input type="file" accept="image/*" @change="handleArticleImage" />
          </label>
          <span v-if="articleForm.imageUrl" class="muted">已上传</span>
          <img v-if="articleForm.imageUrl" :src="articleForm.imageUrl" alt="文章封面" class="upload-preview" />
        </div>
        <textarea v-model="articleForm.content" class="input textarea" rows="3" placeholder="文章内容"></textarea>
        <button class="btn btn-primary" type="button" @click="createArticleItem">发布文章</button>
      </div>
      <div class="admin-list">
        <div v-for="item in articles" :key="item.id" class="admin-item">
          <div>
            <strong>{{ item.title }}</strong>
            <p class="muted">{{ item.category }} · 浏览 {{ item.viewCount }}</p>
          </div>
          <div class="admin-item-actions">
            <button class="btn btn-outline small" type="button" @click="fillArticle(item)">编辑</button>
            <button class="btn btn-outline small" type="button" @click="deleteArticleItem(item.id)">删除</button>
          </div>
        </div>
      </div>
    </section>

    <section class="card content-card">
      <h3>案例库管理</h3>
      <div class="form inline">
        <input v-model="caseForm.title" class="input" type="text" placeholder="标题" />
        <input v-model="caseForm.fraudType" class="input" type="text" placeholder="诈骗类型" />
        <div class="upload-line">
          <label class="input upload-trigger">
            {{ caseUploading ? "上传中..." : "上传配图" }}
            <input type="file" accept="image/*" @change="handleCaseImage" />
          </label>
          <span v-if="caseForm.imageUrl" class="muted">已上传</span>
          <img v-if="caseForm.imageUrl" :src="caseForm.imageUrl" alt="案例配图" class="upload-preview" />
        </div>
        <textarea v-model="caseForm.description" class="input textarea" rows="2" placeholder="案情描述"></textarea>
        <textarea v-model="caseForm.method" class="input textarea" rows="2" placeholder="诈骗手段"></textarea>
        <textarea v-model="caseForm.process" class="input textarea" rows="2" placeholder="被骗经过"></textarea>
        <textarea v-model="caseForm.prevention" class="input textarea" rows="2" placeholder="防范要点"></textarea>
        <input v-model="caseForm.source" class="input" type="text" placeholder="来源" />
        <button class="btn btn-primary" type="button" @click="createCaseItem">发布案例</button>
      </div>
      <div class="admin-list">
        <div v-for="item in cases" :key="item.id" class="admin-item">
          <div>
            <strong>{{ item.title }}</strong>
            <p class="muted">{{ item.fraudType }} · 浏览 {{ item.viewCount }}</p>
          </div>
          <div class="admin-item-actions">
            <button class="btn btn-outline small" type="button" @click="fillCase(item)">编辑</button>
            <button class="btn btn-outline small" type="button" @click="deleteCaseItem(item.id)">删除</button>
          </div>
        </div>
      </div>
    </section>

    <section class="card content-card">
      <h3>题库管理</h3>
      <div class="form inline">
        <input v-model="questionForm.category" class="input" type="text" placeholder="分类" />
        <textarea v-model="questionForm.content" class="input textarea" rows="2" placeholder="题目内容"></textarea>
        <input v-model="questionForm.optionA" class="input" type="text" placeholder="选项A" />
        <input v-model="questionForm.optionB" class="input" type="text" placeholder="选项B" />
        <input v-model="questionForm.optionC" class="input" type="text" placeholder="选项C" />
        <input v-model="questionForm.optionD" class="input" type="text" placeholder="选项D" />
        <input v-model="questionForm.correctOption" class="input" type="text" placeholder="正确答案(A/B/C/D)" />
        <textarea v-model="questionForm.analysis" class="input textarea" rows="2" placeholder="解析"></textarea>
        <button class="btn btn-primary" type="button" @click="createQuestionItem">发布题目</button>
      </div>
      <div class="admin-list">
        <div v-for="item in questions" :key="item.id" class="admin-item">
          <div>
            <strong>{{ item.content }}</strong>
            <p class="muted">分类：{{ item.category }} · 错误率 {{ calcRate(item) }}</p>
          </div>
          <div class="admin-item-actions">
            <button class="btn btn-outline small" type="button" @click="fillQuestion(item)">编辑</button>
            <button class="btn btn-outline small" type="button" @click="deleteQuestionItem(item.id)">删除</button>
          </div>
        </div>
      </div>
    </section>

    <section class="card content-card">
      <h3>用户管理</h3>
      <div class="admin-list">
        <div v-for="item in users" :key="item.id" class="admin-item">
          <div>
            <strong>{{ item.username }}</strong>
            <p class="muted">学号：{{ item.studentNo }} · 角色：{{ item.role }}</p>
            <p class="muted">院系：{{ item.college || "未填写" }} · 班级：{{ item.clazz || "未填写" }}</p>
          </div>
          <div class="admin-item-actions">
            <button class="btn btn-outline small" type="button" @click="openUserEdit(item)">编辑</button>
            <button class="btn btn-outline small" type="button" @click="resetPassword(item.id)">重置密码</button>
            <button class="btn btn-outline small" type="button" @click="removeUser(item.id)">删除</button>
          </div>
        </div>
      </div>
    </section>

    <section class="card content-card">
      <h3>风险举报审核</h3>
      <div class="admin-list">
        <div v-for="item in riskReports" :key="item.id" class="admin-item">
          <div>
            <strong>举报内容</strong>
            <p class="muted">{{ item.content }}</p>
            <p class="muted">风险等级：{{ item.riskLevel }} · 状态：{{ item.status }}</p>
          </div>
          <div class="admin-item-actions">
            <button class="btn btn-outline small" type="button" @click="review(item.id, 'REVIEWED', item.riskLevel)">标记已审核</button>
            <button class="btn btn-outline small" type="button" @click="review(item.id, 'MARKED_HIGH', 'HIGH')">标记高风险</button>
          </div>
        </div>
      </div>
    </section>

    <div v-if="showUserEdit" class="modal-mask">
      <div class="modal-card">
        <h3>编辑用户信息</h3>
        <div class="form">
          <input v-model="userEdit.username" class="input" type="text" placeholder="用户名" />
          <input v-model="userEdit.college" class="input" type="text" placeholder="院系" />
          <input v-model="userEdit.clazz" class="input" type="text" placeholder="班级" />
          <div class="modal-actions">
            <button class="btn btn-primary" type="button" @click="saveUserEdit">保存</button>
            <button class="btn btn-outline" type="button" @click="showUserEdit = false">取消</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import {
  getStats,
  listUsers,
  updateUser,
  resetUserPassword,
  deleteUser,
  createArticle,
  updateArticle,
  deleteArticle,
  createCase,
  updateCase,
  deleteCase,
  createQuestion,
  updateQuestion,
  deleteQuestion,
  listRiskReports,
  reviewRisk,
  publishAlert
} from "../api/admin";
import { listArticles } from "../api/articles";
import { listCases } from "../api/cases";
import { listQuestionStats } from "../api/tests";
import { uploadFile } from "../api/files";
import { getUser } from "../utils/storage";

const admin = getUser();
const stats = reactive({
  totalUsers: 0,
  totalStudents: 0,
  totalArticles: 0,
  totalCases: 0,
  totalTests: 0
});
const users = ref([]);
const articles = ref([]);
const cases = ref([]);
const questions = ref([]);
const riskReports = ref([]);

const articleForm = reactive({
  id: null,
  title: "",
  category: "",
  content: "",
  tags: "",
  imageUrl: ""
});

const caseForm = reactive({
  id: null,
  title: "",
  fraudType: "",
  description: "",
  method: "",
  process: "",
  prevention: "",
  source: "",
  imageUrl: ""
});

const questionForm = reactive({
  id: null,
  category: "",
  content: "",
  optionA: "",
  optionB: "",
  optionC: "",
  optionD: "",
  correctOption: "",
  analysis: ""
});

const alertForm = reactive({
  title: "",
  content: ""
});

const showUserEdit = ref(false);
const articleUploading = ref(false);
const caseUploading = ref(false);
const userEdit = reactive({
  id: null,
  username: "",
  college: "",
  clazz: ""
});

const loadAll = async () => {
  const stat = await getStats(admin.id);
  Object.assign(stats, stat);
  users.value = (await listUsers(admin.id)) || [];
  articles.value = (await listArticles("")) || [];
  cases.value = (await listCases("")) || [];
  questions.value = (await listQuestionStats()) || [];
  riskReports.value = (await listRiskReports()) || [];
};

const publish = async () => {
  if (!alertForm.title.trim() || !alertForm.content.trim()) {
    window.alert("请填写预警标题与内容");
    return;
  }
  await publishAlert({
    adminId: admin.id,
    title: alertForm.title.trim(),
    content: alertForm.content.trim(),
    active: true
  });
  alertForm.title = "";
  alertForm.content = "";
  window.alert("预警已发布");
};

const createArticleItem = async () => {
  if (!articleForm.title.trim() || !articleForm.category.trim() || !articleForm.content.trim()) {
    window.alert("请填写完整文章信息");
    return;
  }
  if (articleForm.id) {
    await updateArticle(articleForm.id, {
      adminId: admin.id,
      title: articleForm.title,
      category: articleForm.category,
      content: articleForm.content,
      tags: articleForm.tags,
      imageUrl: articleForm.imageUrl,
      published: true
    });
  } else {
    await createArticle({
      adminId: admin.id,
      title: articleForm.title,
      category: articleForm.category,
      content: articleForm.content,
      tags: articleForm.tags,
      imageUrl: articleForm.imageUrl,
      published: true
    });
  }
  Object.assign(articleForm, { id: null, title: "", category: "", content: "", tags: "", imageUrl: "" });
  articles.value = await listArticles("");
};

const fillArticle = (item) => {
  Object.assign(articleForm, {
    id: item.id,
    title: item.title,
    category: item.category,
    content: item.content,
    tags: item.tags || "",
    imageUrl: item.imageUrl || ""
  });
};

const deleteArticleItem = async (id) => {
  await deleteArticle(id, admin.id);
  articles.value = await listArticles("");
};

const createCaseItem = async () => {
  if (!caseForm.title.trim() || !caseForm.fraudType.trim()) {
    window.alert("请填写案例标题与诈骗类型");
    return;
  }
  const payload = {
    adminId: admin.id,
    title: caseForm.title,
    fraudType: caseForm.fraudType,
    description: caseForm.description,
    imageUrl: caseForm.imageUrl,
    method: caseForm.method,
    process: caseForm.process,
    prevention: caseForm.prevention,
    source: caseForm.source
  };
  if (caseForm.id) {
    await updateCase(caseForm.id, payload);
  } else {
    await createCase(payload);
  }
  Object.assign(caseForm, {
    id: null,
    title: "",
    fraudType: "",
    description: "",
    method: "",
    process: "",
    prevention: "",
    source: "",
    imageUrl: ""
  });
  cases.value = await listCases("");
};

const fillCase = (item) => {
  Object.assign(caseForm, {
    id: item.id,
    title: item.title,
    fraudType: item.fraudType,
    description: item.description,
    imageUrl: item.imageUrl || "",
    method: item.method,
    process: item.process,
    prevention: item.prevention,
    source: item.source || ""
  });
};

const handleArticleImage = async (event) => {
  const file = event.target.files?.[0];
  if (!file) {
    return;
  }
  try {
    articleUploading.value = true;
    articleForm.imageUrl = await uploadFile(file);
  } catch (err) {
    window.alert(err?.message || "图片上传失败");
  } finally {
    articleUploading.value = false;
    event.target.value = "";
  }
};

const handleCaseImage = async (event) => {
  const file = event.target.files?.[0];
  if (!file) {
    return;
  }
  try {
    caseUploading.value = true;
    caseForm.imageUrl = await uploadFile(file);
  } catch (err) {
    window.alert(err?.message || "图片上传失败");
  } finally {
    caseUploading.value = false;
    event.target.value = "";
  }
};

const deleteCaseItem = async (id) => {
  await deleteCase(id, admin.id);
  cases.value = await listCases("");
};

const createQuestionItem = async () => {
  if (!questionForm.category.trim() || !questionForm.content.trim()) {
    window.alert("请填写题目分类与内容");
    return;
  }
  const payload = {
    adminId: admin.id,
    category: questionForm.category,
    content: questionForm.content,
    optionA: questionForm.optionA,
    optionB: questionForm.optionB,
    optionC: questionForm.optionC,
    optionD: questionForm.optionD,
    correctOption: questionForm.correctOption,
    analysis: questionForm.analysis,
    published: true
  };
  if (questionForm.id) {
    await updateQuestion(questionForm.id, payload);
  } else {
    await createQuestion(payload);
  }
  Object.assign(questionForm, {
    id: null,
    category: "",
    content: "",
    optionA: "",
    optionB: "",
    optionC: "",
    optionD: "",
    correctOption: "",
    analysis: ""
  });
  questions.value = await listQuestionStats();
};

const fillQuestion = (item) => {
  Object.assign(questionForm, {
    id: item.id,
    category: item.category,
    content: item.content,
    optionA: item.optionA,
    optionB: item.optionB,
    optionC: item.optionC,
    optionD: item.optionD,
    correctOption: item.correctOption,
    analysis: item.analysis
  });
};

const deleteQuestionItem = async (id) => {
  await deleteQuestion(id, admin.id);
  questions.value = await listQuestionStats();
};

const openUserEdit = (item) => {
  showUserEdit.value = true;
  Object.assign(userEdit, {
    id: item.id,
    username: item.username,
    college: item.college || "",
    clazz: item.clazz || ""
  });
};

const saveUserEdit = async () => {
  await updateUser({
    adminId: admin.id,
    userId: userEdit.id,
    username: userEdit.username,
    college: userEdit.college,
    clazz: userEdit.clazz
  });
  showUserEdit.value = false;
  users.value = await listUsers(admin.id);
};

const resetPassword = async (userId) => {
  const newPassword = window.prompt("请输入新密码");
  if (!newPassword) {
    return;
  }
  await resetUserPassword({ adminId: admin.id, userId, newPassword });
  window.alert("密码已重置");
};

const removeUser = async (userId) => {
  if (!window.confirm("确认删除该用户吗？")) {
    return;
  }
  await deleteUser(admin.id, userId);
  users.value = await listUsers(admin.id);
};

const review = async (reportId, status, level) => {
  await reviewRisk(reportId, {
    adminId: admin.id,
    status,
    riskLevel: level,
    adminRemark: "已审核"
  });
  riskReports.value = await listRiskReports();
};

const calcRate = (item) => {
  if (!item.totalAttempts) {
    return "0%";
  }
  return `${Math.round((item.wrongAttempts / item.totalAttempts) * 100)}%`;
};

loadAll();
</script>

<style scoped>
.admin {
  display: grid;
  gap: 20px;
}

.admin-header {
  padding: 20px;
  display: grid;
  grid-template-columns: minmax(0, 1fr) auto;
  align-items: center;
  gap: 12px;
}

.admin-title {
  min-width: 0;
  display: flex;
  align-items: baseline;
  gap: 10px;
  flex-wrap: nowrap;
  overflow: hidden;
}

.admin-title-main {
  margin: 0;
  flex: 0 0 auto;
}

.admin-subtitle {
  margin: 0;
  min-width: 0;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.stats-grid {
  margin-bottom: 10px;
}

.stat-card {
  padding: 20px;
}

.stat-value {
  font-size: 20px;
  font-weight: 700;
}

.content-card {
  padding: 22px;
}

.form.inline {
  display: grid;
  gap: 10px;
  grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
}

.upload-line {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-wrap: wrap;
}

.upload-trigger {
  display: flex;
  align-items: center;
  min-height: 44px;
  cursor: pointer;
  color: #334155;
  background: #ffffff;
}

.upload-line input[type="file"] {
  display: none;
}

.upload-preview {
  width: 96px;
  height: 60px;
  border-radius: 10px;
  object-fit: cover;
  border: 1px solid #e2e8f0;
  background: #f8fafc;
}

.admin-list {
  margin-top: 14px;
  display: grid;
  gap: 12px;
}

.admin-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
  padding: 12px;
  background: #f9fbfd;
  border-radius: 12px;
  border: 1px solid #eef2f6;
  flex-wrap: wrap;
}

.admin-item-actions {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.small {
  padding: 6px 12px;
  font-size: 12px;
}

.modal-mask {
  position: fixed;
  inset: 0;
  background: rgba(15, 23, 42, 0.4);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 24px;
  z-index: 40;
}

.modal-card {
  background: #ffffff;
  border-radius: 16px;
  padding: 24px;
  max-width: 420px;
  width: 100%;
  box-shadow: 0 20px 40px rgba(15, 23, 42, 0.2);
}

.modal-actions {
  display: flex;
  gap: 12px;
}

@media (max-width: 900px) {
  .admin-header {
    grid-template-columns: 1fr;
  }

  .admin-title {
    align-items: flex-start;
    flex-direction: column;
    gap: 4px;
  }

  .admin-subtitle {
    white-space: normal;
  }
}
</style>
