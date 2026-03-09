<template>
  <div class="risk">
    <section class="card risk-card">
      <div class="risk-head">
        <div>
          <h2 class="section-title">诈骗风险检测</h2>
          <p class="muted">
            粘贴可疑短信、聊天内容，系统将基于关键词进行初步评估，并进入审核流程。
          </p>
        </div>
        <div class="risk-tip">
          <span>遇到紧急情况请及时拨打 110</span>
        </div>
      </div>
      <div class="form">
        <textarea v-model="content" class="input textarea" rows="6" placeholder="请输入可疑内容"></textarea>
        <button class="btn btn-primary" type="button" @click="submit">提交检测</button>
      </div>
      <div v-if="result" class="result">
        <h3>最新检测结果</h3>
        <div class="badge-row">
          <span class="badge level" :class="riskClass(result.riskLevel)">{{ riskLabel(result.riskLevel) }}</span>
          <span class="badge status" :class="statusClass(result.status)">{{ statusLabel(result.status) }}</span>
        </div>
        <p v-if="result.status === 'PENDING'" class="pending">已提交至后台审核，请耐心等待处理。</p>
        <p v-else class="muted">管理员备注：{{ result.adminRemark || "暂无备注" }}</p>
      </div>
    </section>

    <section class="card report-card">
      <div class="report-head">
        <h3>我的检测记录</h3>
        <span class="muted">最近 {{ reports.length }} 条</span>
      </div>
      <div class="report-list">
        <div v-for="item in reports" :key="item.id" class="report-item">
          <div class="report-meta">
            <span class="badge level" :class="riskClass(item.riskLevel)">{{ riskLabel(item.riskLevel) }}</span>
            <span class="badge status" :class="statusClass(item.status)">{{ statusLabel(item.status) }}</span>
            <span class="muted time">{{ item.createdAt }}</span>
          </div>
          <p class="report-content">{{ item.content }}</p>
          <p v-if="item.adminRemark" class="remark">管理员备注：{{ item.adminRemark }}</p>
        </div>
        <p v-if="reports.length === 0" class="muted">暂无检测记录。</p>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { reportRisk, listUserReports } from "../api/risk";
import { getUser } from "../utils/storage";

const user = getUser();
const content = ref("");
const result = ref(null);
const reports = ref([]);

const loadReports = async () => {
  reports.value = (await listUserReports(user.id)) || [];
};

const submit = async () => {
  if (!content.value.trim()) {
    window.alert("请输入可疑内容");
    return;
  }
  result.value = await reportRisk({
    userId: user.id,
    content: content.value.trim()
  });
  content.value = "";
  await loadReports();
};

const riskLabel = (level) => {
  const map = { LOW: "低风险", MEDIUM: "中风险", HIGH: "高风险" };
  return map[level] || "未知";
};

const statusLabel = (status) => {
  const map = { PENDING: "待审核", REVIEWED: "已审核", MARKED_HIGH: "高风险标记" };
  return map[status] || "未知";
};

const riskClass = (level) => {
  if (level === "HIGH") return "danger";
  if (level === "MEDIUM") return "warning";
  return "safe";
};

const statusClass = (status) => {
  if (status === "PENDING") return "pending-badge";
  if (status === "MARKED_HIGH") return "danger";
  return "safe";
};

onMounted(() => {
  loadReports();
});
</script>

<style scoped>
.risk {
  display: grid;
  gap: 20px;
}

.risk-card {
  padding: 24px;
}

.risk-head {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  flex-wrap: wrap;
  margin-bottom: 12px;
}

.risk-tip {
  background: #fff7e6;
  border: 1px solid #ffe1a6;
  color: #a86200;
  border-radius: 12px;
  padding: 8px 12px;
  font-size: 13px;
}

.result {
  margin-top: 18px;
  background: #f9fbfd;
  border-radius: 12px;
  padding: 14px;
  border: 1px solid #eef2f6;
}

.badge-row {
  display: flex;
  gap: 10px;
  margin: 8px 0;
  flex-wrap: wrap;
}

.badge {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 4px 10px;
  border-radius: 999px;
  font-size: 12px;
  border: 1px solid transparent;
}

.level {
  background: #eef6ff;
  border-color: #cfe5ff;
}

.status {
  background: #f2f4f7;
  border-color: #dfe6ee;
}

.pending {
  margin-top: 8px;
  color: #c97a0a;
}

.safe {
  color: #0f766e;
}

.warning {
  color: #c97a0a;
}

.danger {
  color: #d64545;
}

.pending-badge {
  color: #c97a0a;
}

.report-card {
  padding: 22px;
}

.report-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.report-list {
  display: grid;
  gap: 12px;
  max-height: 360px;
  overflow-y: auto;
  padding-right: 4px;
}

.report-item {
  background: #ffffff;
  border-radius: 12px;
  padding: 12px;
  border: 1px solid #edf1f5;
}

.report-meta {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 6px;
  flex-wrap: wrap;
}

.time {
  margin-left: auto;
}

.report-content {
  margin: 0 0 6px;
  color: #334155;
  line-height: 1.6;
}

.remark {
  color: #475569;
  font-size: 13px;
}
</style>
