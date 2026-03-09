<template>
  <div class="login-page">
    <div class="card login-card">
      <div class="login-header">
        <span class="tag">学生入口</span>
        <h2>欢迎回来</h2>
        <p class="muted">请使用学号和密码登录系统</p>
      </div>
      <form class="form" @submit.prevent="handleLogin">
        <input v-model="form.studentNo" class="input" type="text" placeholder="请输入学号" />
        <input v-model="form.password" class="input" type="password" placeholder="请输入密码" />
        <p v-if="error" class="error">{{ error }}</p>
        <button class="btn btn-primary" type="submit" :disabled="loading">
          {{ loading ? "正在登录..." : "登录" }}
        </button>
        <button class="btn btn-outline" type="button" @click="toRegister">没有账号，去注册</button>
      </form>
    </div>
    <div class="login-side card">
      <h3>系统提醒</h3>
      <p class="muted">请妥善保管账号信息，避免外泄导致风险。</p>
      <div class="login-list">
        <div class="login-tip">
          <strong>学习反诈知识</strong>
          <span>了解诈骗类型与防范技巧</span>
        </div>
        <div class="login-tip">
          <strong>查看真实案例</strong>
          <span>从案例中识别诈骗套路</span>
        </div>
        <div class="login-tip">
          <strong>参与互动测试</strong>
          <span>练习错题并提升积分</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import { useRouter } from "vue-router";
import { login } from "../api/auth";
import { setUser } from "../utils/storage";

const router = useRouter();
const form = reactive({
  studentNo: "",
  password: ""
});
const error = ref("");
const loading = ref(false);

const handleLogin = async () => {
  error.value = "";
  if (!form.studentNo || !form.password) {
    error.value = "请填写完整的学号和密码";
    return;
  }
  try {
    loading.value = true;
    const user = await login(form);
    setUser(user);
    router.push("/");
  } catch (err) {
    error.value = err?.message || "学号或密码错误";
  } finally {
    loading.value = false;
  }
};

const toRegister = () => {
  router.push("/register");
};
</script>

<style scoped>
.login-page {
  display: grid;
  gap: 24px;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  align-items: start;
}

.login-card {
  padding: 28px;
}

.login-header h2 {
  margin: 10px 0 6px;
}

.login-side {
  padding: 26px;
}

.login-list {
  margin-top: 16px;
  display: grid;
  gap: 12px;
}

.login-tip {
  background: #f8fafc;
  border-radius: 12px;
  padding: 12px 14px;
  display: flex;
  flex-direction: column;
  gap: 4px;
}
</style>
