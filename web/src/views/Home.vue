<template>
  <div class="home">
    <section class="hero card">
      <div>
        <span class="tag">校园反诈专项</span>
        <h1>守护校园安全，从识别诈骗开始</h1>
        <p class="muted">
          通过知识科普、案例解析与互动测试，帮助同学们提升识诈、防诈、止诈能力。
        </p>
        <div class="hero-actions">
          <button class="btn btn-primary" type="button" @click="goArticles">开始学习</button>
          <button class="btn btn-outline" type="button" @click="goTests">进入测试</button>
        </div>
      </div>
      <div class="hero-panel">
        <div class="hero-metric">
          <strong>反诈提醒</strong>
          <span>遇到转账、中奖、刷单等信息要提高警惕</span>
        </div>
        <div class="hero-metric">
          <strong>学习路径</strong>
          <span>知识科普 → 案例库 → 互动测试 → 错题复习</span>
        </div>
      </div>
    </section>

    <section class="module">
      <h2 class="section-title">核心功能</h2>
      <div class="grid grid-3">
        <div class="card module-card">
          <h3>知识科普</h3>
          <p class="muted">按诈骗类型分类整理，帮助快速理解常见套路。</p>
        </div>
        <div class="card module-card">
          <h3>案例库</h3>
          <p class="muted">真实案例脱敏展示，拆解诈骗手段与防范要点。</p>
        </div>
        <div class="card module-card">
          <h3>互动测试</h3>
          <p class="muted">随机题、限时题与个性化训练，积分排名激励学习。</p>
        </div>
        <div class="card module-card">
          <h3>社区求助</h3>
          <p class="muted">可疑信息快速求助，交流最新诈骗手法。</p>
        </div>
        <div class="card module-card">
          <h3>预警通知</h3>
          <p class="muted">管理员发布预警，学生端弹窗提醒。</p>
        </div>
        <div class="card module-card">
          <h3>风险检测</h3>
          <p class="muted">关键词匹配初筛高风险内容，后台审核处理。</p>
        </div>
      </div>
    </section>

    <section class="guide card">
      <div>
        <h2 class="section-title">学习建议</h2>
        <p class="muted">
          每周至少完成一次测试，关注错题解析并在社区提问，保持反诈意识。
        </p>
      </div>
      <button class="btn btn-primary" type="button" @click="goArticles">立即开始</button>
    </section>
  </div>
</template>

<script setup>
import { useRouter } from "vue-router";

const router = useRouter();

const goArticles = () => {
  router.push("/articles");
};

const goTests = () => {
  router.push("/tests");
};
</script>

<style scoped>
.hero {
  padding: 32px;
  display: grid;
  gap: 24px;
  grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
  align-items: center;
}

.hero h1 {
  margin: 10px 0 12px;
  font-size: 28px;
}

.hero-actions {
  margin-top: 18px;
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
}

.hero-panel {
  display: grid;
  gap: 14px;
}

.hero-metric {
  background: #f8fafc;
  border-radius: 14px;
  padding: 14px 16px;
  display: grid;
  gap: 4px;
}

.module {
  margin-top: 32px;
}

.module-card {
  padding: 20px;
  min-height: 140px;
  display: grid;
  gap: 8px;
}

.guide {
  margin-top: 32px;
  padding: 24px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  flex-wrap: wrap;
}
</style>
