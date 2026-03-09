<template>
  <div class="tests">
    <section class="card test-setup">
      <div>
        <h2 class="section-title">互动测试</h2>
        <p class="muted">随机测试、限时测试与个性化训练可累计积分</p>
      </div>
      <div class="mode-group">
        <label class="mode">
          <input type="radio" value="RANDOM" v-model="mode" />
          随机测试
        </label>
        <label class="mode">
          <input type="radio" value="TIMED" v-model="mode" />
          限时测试
        </label>
        <label class="mode">
          <input type="radio" value="PERSONALIZED" v-model="mode" />
          个性化训练
        </label>
      </div>

      <div v-if="mode === 'PERSONALIZED'" class="category-select">
        <p class="muted">选择需要强化的知识点：</p>
        <div class="filter-tags">
          <label v-for="item in categories" :key="item" class="tag checkbox">
            <input type="checkbox" :value="item" v-model="selectedCategories" />
            {{ item }}
          </label>
        </div>
      </div>

      <div class="actions">
        <button class="btn btn-primary" type="button" @click="start">开始测试</button>
      </div>
    </section>

    <section class="card test-body" v-if="questions.length > 0">
      <div class="test-body-head">
        <h3>测试题目</h3>
        <div v-if="timeLimit > 0" class="right-timer">
          剩余时间：{{ formatTime(remainingTime) }}
        </div>
      </div>
      <div class="question-list">
        <div v-for="(item, index) in questions" :key="item.id" class="question-card">
          <p><strong>{{ index + 1 }}.</strong> {{ item.content }}</p>
          <div class="options">
            <label class="option">
              <input type="radio" :name="'q-' + item.id" value="A" v-model="answers[item.id]" />
              A. {{ item.optionA }}
            </label>
            <label class="option">
              <input type="radio" :name="'q-' + item.id" value="B" v-model="answers[item.id]" />
              B. {{ item.optionB }}
            </label>
            <label class="option">
              <input type="radio" :name="'q-' + item.id" value="C" v-model="answers[item.id]" />
              C. {{ item.optionC }}
            </label>
            <label class="option">
              <input type="radio" :name="'q-' + item.id" value="D" v-model="answers[item.id]" />
              D. {{ item.optionD }}
            </label>
          </div>
          <div v-if="submitted" class="answer-status" :class="statusClass(item.id)">
            <strong>{{ statusText(item.id) }}</strong>
            <span>你的答案：{{ userAnswerText(item.id) }}</span>
            <span>正确答案：{{ correctOptionText(item.id) }}</span>
          </div>
          <p v-if="submitted" class="rate-line">题目错误率：{{ rateById(item.id) }}</p>
          <div v-if="submitted" class="analysis-line">
            <strong>解析：</strong>{{ analysisById(item.id) }}
          </div>
        </div>
      </div>
      <div class="submit-row">
        <button class="btn btn-primary" type="button" @click="handleSubmitClick">交卷</button>
        <p v-if="showEmptyWarning" class="empty-warning">不能交白卷，请至少选择一题后再提交。</p>
      </div>
    </section>

    <section ref="resultCardRef" class="card result-card" v-if="result">
      <h3>测试结果</h3>
      <div class="result-highlight">
        <span class="result-highlight-label">本次得分</span>
        <strong class="result-highlight-score">{{ result.score }} 分</strong>
        <span class="result-highlight-total">满分 {{ result.totalQuestions * 10 }} 分</span>
      </div>
      <div class="result-grid">
        <div class="score-card">
          <div class="score-ring" :style="scoreRingStyle">
            <div class="score-main">{{ result.score }}</div>
            <div class="score-sub">本次得分</div>
          </div>
          <div class="score-total">满分 {{ result.totalQuestions * 10 }}</div>
          <div class="score-meta">
            <div>
              <span class="muted">当前积分</span>
              <strong>{{ result.points }}</strong>
            </div>
            <div>
              <span class="muted">个人排名</span>
              <strong>第 {{ result.rank }} 名</strong>
            </div>
          </div>
          <div class="score-tip">继续挑战可提升排名</div>
        </div>
        <div class="result-side">
          <p class="muted">交卷成功，题目解析与错误率已展示在每道题下方。</p>
          <button class="btn btn-outline" type="button" @click="scrollToQuestions">查看题目详情</button>
        </div>
      </div>
    </section>

    <section class="grid grid-3 stats-grid">
      <div class="card stat-card leaderboard">
        <div class="leaderboard-head">
          <h3>个人积分榜</h3>
          <span class="muted">TOP 15</span>
        </div>
        <div class="leaderboard-list">
          <div v-for="(item, index) in leaderboardList" :key="item.userId" class="leaderboard-item">
            <div class="rank-badge" :class="rankClass(index)">{{ index + 1 }}</div>
            <div class="leaderboard-info">
              <strong>{{ item.username }}</strong>
            </div>
            <div class="leaderboard-score">{{ item.points }} 分</div>
          </div>
        </div>
      </div>
      <div class="card stat-card">
        <h3>学习提示</h3>
        <p class="muted">建议每周完成一次限时测试，及时复盘错题并参与讨论。</p>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, onBeforeUnmount, nextTick, computed } from "vue";
import { startTest, submitTest, listQuestionStats } from "../api/tests";
import { leaderboard } from "../api/user";
import { getUser } from "../utils/storage";

const user = getUser();
const mode = ref("RANDOM");
const categories = ref([]);
const selectedCategories = ref([]);
const questions = ref([]);
const submitted = ref(false);
const answers = reactive({});
const timeLimit = ref(0);
const remainingTime = ref(0);
const result = ref(null);
const timer = ref(null);
const startAt = ref(0);
const questionStats = ref([]);
const leaderboardList = ref([]);
const showEmptyWarning = ref(false);
const resultCardRef = ref(null);

const loadStats = async () => {
  const stats = await listQuestionStats();
  questionStats.value = stats || [];
  const unique = new Set(questionStats.value.map((item) => item.category).filter(Boolean));
  categories.value = Array.from(unique);
};

const loadLeaderboard = async () => {
  leaderboardList.value = (await leaderboard()) || [];
};

const start = async () => {
  result.value = null;
  submitted.value = false;
  showEmptyWarning.value = false;
  const payload = {
    userId: user.id,
    testType: mode.value,
    categories: mode.value === "PERSONALIZED" ? selectedCategories.value : []
  };
  const response = await startTest(payload);
  questions.value = response.questions || [];
  timeLimit.value = response.timeLimitSeconds || 0;
  remainingTime.value = timeLimit.value;
  startAt.value = Date.now();
  Object.keys(answers).forEach((key) => delete answers[key]);
  if (timeLimit.value > 0) {
    startTimer();
  } else {
    stopTimer();
  }
};

const hasAnyAnswer = () => {
  return questions.value.some((item) => {
    const answer = answers[item.id];
    return typeof answer === "string" && answer.length > 0;
  });
};

const handleSubmitClick = () => {
  if (!hasAnyAnswer()) {
    showEmptyWarning.value = true;
    window.alert("不能交白卷，请至少选择一题再提交");
    return;
  }
  showEmptyWarning.value = false;
  submit(false);
};

const wrongQuestionMap = computed(() => {
  const map = new Map();
  const wrongList = result.value?.wrongQuestions || [];
  wrongList.forEach((item) => {
    map.set(item.questionId, item);
  });
  return map;
});

const scoreRingStyle = computed(() => {
  if (!result.value) {
    return {};
  }
  const totalScore = Math.max(1, result.value.totalQuestions * 10);
  const ratio = Math.max(0, Math.min(1, result.value.score / totalScore));
  const degree = Math.round(360 * ratio);
  return {
    background: `conic-gradient(var(--primary) 0deg, #6dd7c1 ${degree}deg, #e7edf5 ${degree}deg)`
  };
});

const startTimer = () => {
  stopTimer();
  timer.value = setInterval(() => {
    remainingTime.value -= 1;
    if (remainingTime.value <= 0) {
      remainingTime.value = 0;
      stopTimer();
      submit(true);
    }
  }, 1000);
};

const stopTimer = () => {
  if (timer.value) {
    clearInterval(timer.value);
    timer.value = null;
  }
};

const submit = async (auto = false) => {
  if (questions.value.length === 0) {
    return;
  }
  if (!hasAnyAnswer()) {
    showEmptyWarning.value = true;
    if (!auto) {
      window.alert("不能交白卷，请至少选择一题再提交");
    }
    return;
  }
  showEmptyWarning.value = false;
  stopTimer();
  const durationSeconds = Math.floor((Date.now() - startAt.value) / 1000);
  const payload = {
    userId: user.id,
    testType: mode.value,
    durationSeconds,
    categories: mode.value === "PERSONALIZED" ? selectedCategories.value : [],
    answers: questions.value.map((item) => ({
      questionId: item.id,
      answer: answers[item.id] || ""
    }))
  };
  try {
    result.value = await submitTest(payload);
    submitted.value = true;
    await loadStats();
    await nextTick();
    if (resultCardRef.value) {
      resultCardRef.value.scrollIntoView({ behavior: "smooth", block: "start" });
    }
  } catch (err) {
    window.alert(err?.message || "提交失败");
  }
};

const formatTime = (seconds) => {
  const mins = Math.floor(seconds / 60)
    .toString()
    .padStart(2, "0");
  const secs = Math.floor(seconds % 60)
    .toString()
    .padStart(2, "0");
  return `${mins}:${secs}`;
};

const calcRate = (item) => {
  if (!item.totalAttempts) {
    return "0%";
  }
  return `${Math.round((item.wrongAttempts / item.totalAttempts) * 100)}%`;
};

const rateById = (id) => {
  const item = questionStats.value.find((q) => q.id === id);
  if (!item) {
    return "0%";
  }
  return calcRate(item);
};

const analysisById = (id) => {
  const item = questionStats.value.find((q) => q.id === id);
  return item?.analysis || "暂无解析";
};

const statusText = (id) => {
  if (!submitted.value) {
    return "";
  }
  const answer = answers[id] || "";
  if (!answer) {
    return "未作答";
  }
  return wrongQuestionMap.value.has(id) ? "回答错误" : "回答正确";
};

const statusClass = (id) => {
  const text = statusText(id);
  if (text === "回答正确") {
    return "is-correct";
  }
  if (text === "回答错误") {
    return "is-wrong";
  }
  return "is-empty";
};

const userAnswerText = (id) => {
  const wrong = wrongQuestionMap.value.get(id);
  if (wrong && wrong.userAnswer) {
    return wrong.userAnswer;
  }
  const answer = answers[id] || "";
  return answer || "未选择";
};

const correctOptionText = (id) => {
  const wrong = wrongQuestionMap.value.get(id);
  if (wrong && wrong.correctOption) {
    return wrong.correctOption;
  }
  const item = questionStats.value.find((q) => q.id === id);
  return item?.correctOption || "-";
};

const rankClass = (index) => {
  if (index === 0) return "rank-first";
  if (index === 1) return "rank-second";
  if (index === 2) return "rank-third";
  return "rank-default";
};

const scrollToQuestions = () => {
  const el = document.querySelector(".test-body");
  if (el) {
    el.scrollIntoView({ behavior: "smooth" });
  }
};

onMounted(() => {
  loadStats();
  loadLeaderboard();
});

onBeforeUnmount(() => {
  stopTimer();
});
</script>

<style scoped>
.test-setup {
  padding: 22px;
  display: grid;
  gap: 16px;
}

.mode-group {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
}

.mode {
  display: flex;
  align-items: center;
  gap: 8px;
  font-weight: 600;
}

.category-select {
  display: grid;
  gap: 10px;
}

.filter-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.checkbox {
  gap: 6px;
  cursor: pointer;
}

.actions {
  display: flex;
  align-items: center;
  gap: 16px;
  flex-wrap: wrap;
}

.test-body {
  margin-top: 20px;
  padding: 22px;
}

.test-body-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.right-timer {
  font-weight: 700;
  color: #0f172a;
  background: #eef6ff;
  border: 1px solid #cfe5ff;
  border-radius: 999px;
  padding: 6px 12px;
}

.question-list {
  display: grid;
  gap: 16px;
  margin-bottom: 20px;
  max-height: 520px;
  overflow-y: auto;
  padding-right: 4px;
}

.submit-row {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}

.empty-warning {
  margin: 0;
  color: #b91c1c;
  background: #fef2f2;
  border: 1px solid #fecaca;
  border-radius: 10px;
  padding: 8px 10px;
  font-size: 13px;
}

.question-card {
  padding: 14px;
  border-radius: 12px;
  background: #f9fbfd;
  border: 1px solid #edf2f7;
}

.options {
  margin-top: 10px;
  display: grid;
  gap: 8px;
}

.option {
  display: flex;
  gap: 8px;
  align-items: center;
}

.answer-status {
  margin-top: 10px;
  border-radius: 10px;
  padding: 8px 10px;
  font-size: 13px;
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
  align-items: center;
}

.answer-status strong {
  font-size: 13px;
}

.answer-status.is-correct {
  background: #ecfdf3;
  border: 1px solid #86efac;
  color: #166534;
}

.answer-status.is-wrong {
  background: #fef2f2;
  border: 1px solid #fca5a5;
  color: #991b1b;
}

.answer-status.is-empty {
  background: #f8fafc;
  border: 1px solid #e2e8f0;
  color: #475569;
}

.rate-line {
  margin-top: 12px;
  font-size: 13px;
  color: #0f172a;
  background: #eef6ff;
  border: 1px solid #cfe5ff;
  border-radius: 10px;
  padding: 6px 10px;
}

.analysis-line {
  margin-top: 8px;
  font-size: 13px;
  color: #0f172a;
  background: #fff7e6;
  border: 1px solid #ffe1a6;
  border-radius: 10px;
  padding: 8px 10px;
}

.result-card {
  margin-top: 20px;
  padding: 22px;
}

.result-highlight {
  display: flex;
  align-items: baseline;
  gap: 10px;
  flex-wrap: wrap;
  margin-bottom: 14px;
  padding: 14px 16px;
  border-radius: 14px;
  border: 1px solid #cfe5ff;
  background: linear-gradient(90deg, #f3f9ff 0%, #e8f4ff 100%);
}

.result-highlight-label {
  color: #334155;
  font-size: 14px;
}

.result-highlight-score {
  color: #0f172a;
  font-size: 28px;
  line-height: 1;
}

.result-highlight-total {
  color: #64748b;
  font-size: 13px;
}

.result-grid {
  display: grid;
  gap: 16px;
  grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
}

.score-card {
  background: linear-gradient(145deg, #f7fbff, #eef6ff);
  border-radius: 16px;
  padding: 20px;
  display: grid;
  gap: 16px;
}

.score-ring {
  width: 160px;
  height: 160px;
  border-radius: 50%;
  display: grid;
  place-items: center;
  margin: 0 auto;
  position: relative;
}

.score-ring::after {
  content: "";
  position: absolute;
  inset: 12px;
  background: #ffffff;
  border-radius: 50%;
}

.score-main {
  position: relative;
  font-size: 36px;
  font-weight: 700;
  color: var(--primary-dark);
}

.score-sub {
  position: relative;
  font-size: 12px;
  color: var(--muted);
}

.score-total {
  text-align: center;
  font-size: 12px;
  color: var(--muted);
  margin-top: -8px;
}

.score-meta {
  display: flex;
  justify-content: space-around;
  text-align: center;
  gap: 12px;
}

.score-meta strong {
  display: block;
  margin-top: 4px;
  font-size: 18px;
}

.score-tip {
  text-align: center;
  font-size: 13px;
  color: var(--primary-dark);
  background: rgba(27, 127, 107, 0.08);
  padding: 8px 12px;
  border-radius: 999px;
}

.result-side {
  display: grid;
  gap: 12px;
  align-content: center;
}

.stats-grid {
  margin-top: 20px;
}

.stat-card {
  padding: 20px;
}

.leaderboard {
  background: linear-gradient(160deg, #f8fbff 0%, #f1f7ff 100%);
}

.leaderboard-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.leaderboard-list {
  margin-top: 14px;
  display: grid;
  gap: 10px;
}

.leaderboard-item {
  display: flex;
  align-items: center;
  gap: 12px;
  background: #ffffff;
  border-radius: 12px;
  padding: 10px 12px;
  border: 1px solid #e8eff6;
}

.rank-badge {
  width: 32px;
  height: 32px;
  border-radius: 10px;
  display: grid;
  place-items: center;
  font-weight: 700;
  color: #ffffff;
}

.rank-first {
  background: linear-gradient(135deg, #f6c453, #f39c12);
}

.rank-second {
  background: linear-gradient(135deg, #9aa7b1, #6b7280);
}

.rank-third {
  background: linear-gradient(135deg, #d39c5c, #b7791f);
}

.rank-default {
  background: #8ab7aa;
}

.leaderboard-info {
  display: grid;
  gap: 2px;
}

.leaderboard-score {
  margin-left: auto;
  font-weight: 700;
  color: var(--primary-dark);
}
</style>
