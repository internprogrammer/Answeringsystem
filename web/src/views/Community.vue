<template>
  <div class="community">
    <section class="card post-editor">
      <div class="editor-head">
        <div>
          <h2 class="section-title">社区广场</h2>
          <p class="muted">像贴吧一样分享求助与讨论，别让骗局有机可乘</p>
        </div>
        <div class="editor-tip">文明交流，保护隐私</div>
      </div>
      <div class="form">
        <textarea v-model="postForm.content" class="input textarea" rows="4" placeholder="请输入求助或讨论内容"></textarea>
        <div class="upload-row">
          <label class="btn btn-outline small">
            选择截图
            <input type="file" @change="handleUpload" />
          </label>
          <span class="muted" v-if="uploading">上传中...</span>
          <span class="muted" v-if="postForm.imageUrl">已上传图片</span>
          <button class="btn btn-primary" type="button" @click="submitPost">发布</button>
        </div>
      </div>
    </section>

    <div class="community-grid">
      <section class="card post-feed">
        <div class="feed-head">
          <h3>最新帖子</h3>
          <div class="search-row">
            <input v-model="keyword" class="input" type="text" placeholder="搜索帖子内容关键词" />
          </div>
        </div>
        <p v-if="loading" class="muted">加载中...</p>
        <div class="post-list">
          <div v-for="item in pagedPosts" :key="item.id" class="post-item">
            <div class="post-avatar">{{ avatarLabel(item.userId) }}</div>
            <div class="post-body">
              <div class="post-title">
                <span class="tag" v-if="isHelp(item.content)">求助</span>
                <strong>同学 #{{ shortId(item.userId) }}</strong>
              </div>
              <p class="post-content">{{ item.content }}</p>
              <img v-if="item.imageUrl" class="post-image" :src="item.imageUrl" alt="截图" />
              <div class="post-meta">
                <span class="muted">发布时间：{{ item.createdAt }}</span>
                <button class="btn btn-outline small" type="button" @click="toggleComments(item.id)">
                  {{ opened[item.id] ? "收起评论" : "查看评论" }}
                </button>
              </div>
              <div v-if="opened[item.id]" class="comment-area">
                <div class="form">
                  <textarea
                    v-model="commentInputs[item.id]"
                    class="input textarea"
                    rows="2"
                    placeholder="发表评论"
                  ></textarea>
                  <button class="btn btn-primary small" type="button" @click="submitComment(item.id)">
                    发布评论
                  </button>
                </div>
                <div class="comment-list">
                  <div v-for="comment in comments[item.id] || []" :key="comment.id" class="comment-item">
                    <p>{{ comment.content }}</p>
                    <span class="muted">时间：{{ comment.createdAt }}</span>
                  </div>
                  <p v-if="(comments[item.id] || []).length === 0" class="muted">暂无评论。</p>
                </div>
              </div>
            </div>
          </div>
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
      </section>

      <aside class="card side-panel">
        <h3>热议话题</h3>
        <ul class="topic-list">
          <li># 冒充公检法怎么识别</li>
          <li># 刷单返利最新套路</li>
          <li># 校园贷风险提醒</li>
          <li># 快递退款诈骗</li>
          <li># 兼职群骗局揭秘</li>
        </ul>
        <div class="rule-box">
          <h4>发帖规范</h4>
          <p class="muted">禁止发布个人隐私、银行卡信息与验证码。遇紧急情况请报警。</p>
        </div>
      </aside>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref, computed, watch } from "vue";
import { createPost, listPosts, listComments, addComment } from "../api/community";
import { uploadFile } from "../api/files";
import { getUser } from "../utils/storage";

const user = getUser();
const posts = ref([]);
const loading = ref(false);
const uploading = ref(false);
const keyword = ref("");
const page = ref(1);
const pageSize = 6;
const postForm = reactive({
  content: "",
  imageUrl: ""
});
const comments = reactive({});
const commentInputs = reactive({});
const opened = reactive({});

const loadPosts = async () => {
  loading.value = true;
  posts.value = (await listPosts()) || [];
  loading.value = false;
};

const handleUpload = async (event) => {
  const file = event.target.files?.[0];
  if (!file) {
    return;
  }
  try {
    uploading.value = true;
    postForm.imageUrl = await uploadFile(file);
  } catch (err) {
    window.alert(err?.message || "上传失败");
  } finally {
    uploading.value = false;
  }
};

const submitPost = async () => {
  if (!postForm.content.trim()) {
    window.alert("请输入内容");
    return;
  }
  await createPost({
    userId: user.id,
    content: postForm.content.trim(),
    imageUrl: postForm.imageUrl
  });
  postForm.content = "";
  postForm.imageUrl = "";
  await loadPosts();
};

const toggleComments = async (postId) => {
  opened[postId] = !opened[postId];
  if (opened[postId]) {
    comments[postId] = await listComments(postId);
  }
};

const submitComment = async (postId) => {
  const text = (commentInputs[postId] || "").trim();
  if (!text) {
    return;
  }
  await addComment({
    userId: user.id,
    postId,
    content: text
  });
  commentInputs[postId] = "";
  comments[postId] = await listComments(postId);
};

const filteredPosts = computed(() => {
  if (!keyword.value.trim()) {
    return posts.value;
  }
  const kw = keyword.value.trim();
  return posts.value.filter((item) => item.content?.includes(kw));
});

watch(keyword, () => {
  page.value = 1;
});

const totalPages = computed(() => Math.ceil(filteredPosts.value.length / pageSize));
const pagedPosts = computed(() => {
  const start = (page.value - 1) * pageSize;
  return filteredPosts.value.slice(start, start + pageSize);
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

const shortId = (id) => String(id).slice(-4);

const avatarLabel = (id) => {
  const tail = shortId(id);
  return `同${tail}`;
};

const isHelp = (content) => {
  if (!content) {
    return false;
  }
  return content.includes("吗") || content.includes("是不是") || content.includes("?") || content.includes("？");
};

loadPosts();
</script>

<style scoped>
.community {
  display: grid;
  gap: 20px;
}

.post-editor {
  padding: 22px;
}

.editor-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
  margin-bottom: 10px;
}

.editor-tip {
  background: #f8fafc;
  border-radius: 12px;
  padding: 6px 12px;
  border: 1px solid #eef2f6;
  font-size: 12px;
  color: #475569;
}

.upload-row {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}

.upload-row input[type="file"] {
  display: none;
}

.community-grid {
  display: grid;
  grid-template-columns: minmax(0, 1fr) 260px;
  gap: 20px;
}

.post-feed {
  padding: 20px;
}

.feed-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}

.search-row {
  min-width: 220px;
}

.post-list {
  margin-top: 14px;
  display: grid;
  gap: 14px;
}

.post-item {
  display: grid;
  grid-template-columns: 52px 1fr;
  gap: 12px;
  background: #f9fbfd;
  border-radius: 14px;
  padding: 14px;
  border: 1px solid #e8eef6;
}

.post-avatar {
  width: 48px;
  height: 48px;
  border-radius: 14px;
  background: linear-gradient(135deg, #1b7f6b, #4fb59c);
  color: #ffffff;
  display: grid;
  place-items: center;
  font-weight: 700;
}

.post-title {
  display: flex;
  align-items: center;
  gap: 8px;
}

.post-content {
  margin: 8px 0;
  line-height: 1.7;
  color: #334155;
}

.post-image {
  max-width: 100%;
  border-radius: 12px;
  margin-bottom: 8px;
}

.post-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 10px;
  flex-wrap: wrap;
}

.comment-area {
  margin-top: 12px;
}

.comment-list {
  margin-top: 10px;
  display: grid;
  gap: 10px;
}

.comment-item {
  background: #ffffff;
  border-radius: 10px;
  padding: 10px 12px;
  border: 1px solid #edf1f5;
}

.side-panel {
  padding: 18px;
  height: fit-content;
  position: sticky;
  top: 80px;
}

.topic-list {
  margin: 10px 0 0;
  padding-left: 18px;
  color: #475569;
  line-height: 1.8;
}

.rule-box {
  margin-top: 16px;
  background: #f8fafc;
  border: 1px solid #eef2f6;
  border-radius: 12px;
  padding: 10px 12px;
}

@media (max-width: 980px) {
  .community-grid {
    grid-template-columns: 1fr;
  }

  .side-panel {
    position: static;
  }
}
</style>
