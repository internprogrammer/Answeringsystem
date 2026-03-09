<template>
  <div class="cases">
    <section class="card filter-card">
      <div class="filter-head">
        <h2 class="section-title">反诈案例库</h2>
        <span class="muted">真实案例脱敏展示，支持评论交流</span>
      </div>
      <div class="search-row">
        <input v-model="keyword" class="input" type="text" placeholder="搜索案例标题或诈骗类型" />
      </div>
      <div class="filter-tags">
        <button
          v-for="item in types"
          :key="item"
          class="tag"
          :class="{ active: selectedType === item }"
          type="button"
          @click="changeType(item)"
        >
          {{ item }}
        </button>
      </div>
    </section>

    <section class="content-grid">
      <div class="card list-card">
        <h3>案例列表</h3>
        <p v-if="loading" class="muted">加载中...</p>
        <p v-if="error" class="error">{{ error }}</p>
        <div class="list">
          <button
            v-for="item in pagedCases"
            :key="item.id"
            class="list-item"
            type="button"
            @click="selectCase(item)"
          >
            <div>
              <strong>{{ item.title }}</strong>
              <p class="muted">{{ item.fraudType }} · 浏览 {{ item.viewCount }}</p>
            </div>
            <span class="tag">查看</span>
          </button>
        </div>
        <div class="pagination" v-if="totalPages > 1">
          <button class="page-btn" type="button" @click="prevPage" :disabled="page === 1">上一页</button>
          <button
            v-for="p in totalPages"
            :key="p"
            class="page-btn"
            :class="{ active: page === p }"
            type="button"
            @click="page = p"
          >
            {{ p }}
          </button>
          <button class="page-btn" type="button" @click="nextPage" :disabled="page === totalPages">下一页</button>
        </div>
      </div>

      <div class="card detail-card" v-if="selected">
        <div class="detail-head">
          <div>
            <h3>{{ selected.title }}</h3>
            <p class="muted">{{ selected.fraudType }} · 浏览 {{ selected.viewCount }}</p>
          </div>
          <button class="btn btn-outline" type="button" @click="favoriteCase">收藏案例</button>
        </div>

        <div v-if="selected.imageUrl" class="case-cover">
          <img :src="selected.imageUrl" alt="案例配图" />
        </div>

        <div class="case-section">
          <h4>案情描述</h4>
          <p>{{ selected.description }}</p>
        </div>
        <div class="case-section">
          <h4>诈骗手段</h4>
          <p>{{ selected.method }}</p>
        </div>
        <div class="case-section">
          <h4>被骗经过</h4>
          <p>{{ selected.process }}</p>
        </div>
        <div class="case-section">
          <h4>防范要点</h4>
          <p>{{ selected.prevention }}</p>
        </div>
        <p class="muted" v-if="selected.source">来源：{{ selected.source }}</p>

        <div class="comment-area">
          <h4>学生评论</h4>
          <div class="form">
            <textarea v-model="commentText" class="input textarea" rows="3" placeholder="写下你的评论"></textarea>
            <button class="btn btn-primary" type="button" @click="submitComment">发布评论</button>
          </div>
          <div class="comment-list">
            <div v-for="comment in comments" :key="comment.id" class="comment-item">
              <p class="comment-content">{{ comment.content }}</p>
              <span class="muted">评论时间：{{ comment.createdAt }}</span>
            </div>
            <p v-if="comments.length === 0" class="muted">暂无评论，欢迎发表看法。</p>
          </div>
        </div>
      </div>

      <div class="card detail-card empty" v-else>
        <p class="muted">请选择一个案例查看详细内容。</p>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted, computed, watch } from "vue";
import {
  listCases,
  getCaseDetail,
  listCaseComments,
  addCaseComment,
  addCaseFavorite
} from "../api/cases";
import { getUser } from "../utils/storage";

const cases = ref([]);
const types = ref(["全部"]);
const selectedType = ref("全部");
const selected = ref(null);
const loading = ref(false);
const error = ref("");
const keyword = ref("");
const page = ref(1);
const pageSize = 8;
const comments = ref([]);
const commentText = ref("");
const user = getUser();

const loadCases = async () => {
  error.value = "";
  try {
    loading.value = true;
    const result = await listCases(selectedType.value === "全部" ? "" : selectedType.value);
    cases.value = result || [];
    const unique = new Set(cases.value.map((item) => item.fraudType).filter(Boolean));
    types.value = ["全部", ...unique];
  } catch (err) {
    error.value = err?.message || "加载失败，请稍后再试";
  } finally {
    loading.value = false;
  }
};

const changeType = (type) => {
  selectedType.value = type;
  selected.value = null;
  comments.value = [];
  page.value = 1;
  keyword.value = "";
  loadCases();
};

const selectCase = async (item) => {
  try {
    selected.value = await getCaseDetail(item.id);
    comments.value = await listCaseComments(item.id);
  } catch (err) {
    error.value = err?.message || "案例加载失败";
  }
};

const submitComment = async () => {
  if (!commentText.value.trim() || !selected.value) {
    return;
  }
  try {
    await addCaseComment({
      userId: user.id,
      caseId: selected.value.id,
      content: commentText.value.trim()
    });
    commentText.value = "";
    comments.value = await listCaseComments(selected.value.id);
  } catch (err) {
    window.alert(err?.message || "评论失败");
  }
};

const favoriteCase = async () => {
  if (!user || !selected.value) {
    return;
  }
  try {
    await addCaseFavorite({
      userId: user.id,
      favoriteType: "CASE",
      targetId: selected.value.id
    });
    window.alert("收藏成功");
  } catch (err) {
    window.alert(err?.message || "收藏失败");
  }
};

const filteredCases = computed(() => {
  if (!keyword.value.trim()) {
    return cases.value;
  }
  const kw = keyword.value.trim();
  return cases.value.filter(
    (item) =>
      item.title?.includes(kw) ||
      item.fraudType?.includes(kw) ||
      item.description?.includes(kw)
  );
});

watch(keyword, () => {
  page.value = 1;
});

const totalPages = computed(() => Math.ceil(filteredCases.value.length / pageSize));
const pagedCases = computed(() => {
  const start = (page.value - 1) * pageSize;
  return filteredCases.value.slice(start, start + pageSize);
});

const prevPage = () => {
  if (page.value > 1) {
    page.value -= 1;
  }
};

const nextPage = () => {
  if (page.value < totalPages.value) {
    page.value += 1;
  }
};

onMounted(loadCases);
</script>

<style scoped>
.filter-card {
  padding: 20px;
  margin-bottom: 20px;
}

.filter-head {
  display: flex;
  justify-content: space-between;
  align-items: baseline;
  gap: 12px;
  flex-wrap: wrap;
}

.filter-tags {
  margin-top: 16px;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.filter-tags .tag {
  border: none;
}

.search-row {
  margin-top: 12px;
}

.tag.active {
  background: rgba(27, 127, 107, 0.18);
  color: var(--primary-dark);
  border: none;
}

.content-grid {
  display: grid;
  grid-template-columns: minmax(240px, 1fr) minmax(320px, 2fr);
  gap: 20px;
}

.list-card {
  padding: 18px;
}

.list {
  margin-top: 12px;
  display: grid;
  gap: 12px;
}

.list-item {
  text-align: left;
  background: #f9fbfd;
  border-radius: 12px;
  padding: 12px 14px;
  border: 1px solid #eef2f6;
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
  cursor: pointer;
}

.detail-card {
  padding: 22px;
}

.detail-card.empty {
  display: grid;
  place-items: center;
}

.detail-head {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  flex-wrap: wrap;
  margin-bottom: 12px;
}

.case-cover {
  margin-bottom: 12px;
  border-radius: 14px;
  overflow: hidden;
  border: 1px solid #e2e8f0;
  background: #f8fafc;
}

.case-cover img {
  width: 100%;
  display: block;
  max-height: 260px;
  object-fit: cover;
}

.case-section {
  margin-bottom: 12px;
}

.case-section h4 {
  margin: 0 0 6px;
}

.comment-area {
  margin-top: 18px;
}

.textarea {
  resize: vertical;
  min-height: 80px;
}

.comment-list {
  margin-top: 14px;
  display: grid;
  gap: 12px;
}

.comment-item {
  background: #f8fafc;
  border-radius: 12px;
  padding: 10px 12px;
  border: 1px solid #edf1f5;
}

.comment-content {
  margin: 0 0 4px;
}

@media (max-width: 900px) {
  .content-grid {
    grid-template-columns: 1fr;
  }
}
</style>
