<template>
  <div class="articles">
    <section class="card filter-card">
      <div class="filter-head">
        <h2 class="section-title">反诈知识科普</h2>
        <span class="muted">分类展示诈骗类型与防范技巧</span>
      </div>
      <div class="search-row">
        <input v-model="keyword" class="input" type="text" placeholder="搜索文章标题或内容关键词" />
      </div>
      <div class="filter-tags">
        <button
          v-for="item in categories"
          :key="item"
          class="tag"
          :class="{ active: selectedCategory === item }"
          type="button"
          @click="changeCategory(item)"
        >
          {{ item }}
        </button>
      </div>
    </section>

    <section class="content-grid">
      <div class="card list-card">
        <h3>知识文章列表</h3>
        <p v-if="loading" class="muted">加载中...</p>
        <p v-if="error" class="error">{{ error }}</p>
        <div class="list">
          <button
            v-for="item in pagedArticles"
            :key="item.id"
            class="list-item"
            type="button"
            @click="selectArticle(item)"
          >
            <div>
              <strong>{{ item.title }}</strong>
              <p class="muted">{{ item.category }} · 浏览 {{ item.viewCount }}</p>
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
            <p class="muted">{{ selected.category }} · 浏览 {{ selected.viewCount }}</p>
          </div>
          <button class="btn btn-outline" type="button" @click="favoriteArticle">
            收藏文章
          </button>
        </div>
        <div v-if="selected.imageUrl" class="article-cover">
          <img :src="selected.imageUrl" alt="文章配图" />
        </div>
        <div class="article-content">{{ selected.content }}</div>
        <p class="muted" v-if="selected.tags">关键词：{{ selected.tags }}</p>
      </div>

      <div class="card detail-card empty" v-else>
        <p class="muted">请选择一篇文章查看详细内容。</p>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted, computed, watch } from "vue";
import { listArticles, getArticle, addArticleFavorite } from "../api/articles";
import { getUser } from "../utils/storage";

const articles = ref([]);
const categories = ref(["全部"]);
const selectedCategory = ref("全部");
const selected = ref(null);
const loading = ref(false);
const error = ref("");
const keyword = ref("");
const page = ref(1);
const pageSize = 8;
const user = getUser();

const loadArticles = async () => {
  error.value = "";
  try {
    loading.value = true;
    const result = await listArticles(selectedCategory.value === "全部" ? "" : selectedCategory.value);
    articles.value = result || [];
    const unique = new Set(articles.value.map((item) => item.category).filter(Boolean));
    categories.value = ["全部", ...unique];
  } catch (err) {
    error.value = err?.message || "加载失败，请稍后再试";
  } finally {
    loading.value = false;
  }
};

const changeCategory = (category) => {
  selectedCategory.value = category;
  selected.value = null;
  page.value = 1;
  keyword.value = "";
  loadArticles();
};

const selectArticle = async (article) => {
  try {
    selected.value = await getArticle(article.id);
  } catch (err) {
    error.value = err?.message || "文章加载失败";
  }
};

const favoriteArticle = async () => {
  if (!user || !selected.value) {
    return;
  }
  try {
    await addArticleFavorite({
      userId: user.id,
      favoriteType: "ARTICLE",
      targetId: selected.value.id
    });
    window.alert("收藏成功");
  } catch (err) {
    window.alert(err?.message || "收藏失败");
  }
};

const filteredArticles = computed(() => {
  if (!keyword.value.trim()) {
    return articles.value;
  }
  const kw = keyword.value.trim();
  return articles.value.filter(
    (item) =>
      item.title?.includes(kw) ||
      item.content?.includes(kw) ||
      item.category?.includes(kw)
  );
});

watch(keyword, () => {
  page.value = 1;
});

const totalPages = computed(() => Math.ceil(filteredArticles.value.length / pageSize));
const pagedArticles = computed(() => {
  const start = (page.value - 1) * pageSize;
  return filteredArticles.value.slice(start, start + pageSize);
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

onMounted(loadArticles);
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

.article-cover {
  margin-bottom: 12px;
  border-radius: 14px;
  overflow: hidden;
  border: 1px solid #e2e8f0;
  background: #f8fafc;
}

.article-cover img {
  width: 100%;
  display: block;
  max-height: 260px;
  object-fit: cover;
}

.article-content {
  line-height: 1.8;
  white-space: pre-line;
  color: #334155;
  margin-bottom: 10px;
}

@media (max-width: 900px) {
  .content-grid {
    grid-template-columns: 1fr;
  }
}
</style>
