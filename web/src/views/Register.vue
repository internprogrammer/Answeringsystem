<template>
  <div class="register-page">
    <div class="card register-card">
      <div class="register-header">
        <span class="tag">新生注册</span>
        <h2>创建学生账号</h2>
        <p class="muted">请输入学号、用户名、初始密码与验证码</p>
      </div>
      <form class="form" @submit.prevent="handleRegister">
        <input v-model="form.studentNo" class="input" type="text" placeholder="请输入学号" />
        <input v-model="form.username" class="input" type="text" placeholder="请输入用户名" />
        <input v-model="form.password" class="input" type="password" placeholder="请输入初始密码" />
        <input v-model="form.captcha" class="input" type="text" placeholder="请输入验证码" />
        <p class="hint">验证码由管理员提供，示例默认值为 1234</p>
        <p v-if="error" class="error">{{ error }}</p>
        <button class="btn btn-primary" type="submit" :disabled="loading">
          {{ loading ? "正在注册..." : "注册" }}
        </button>
        <button class="btn btn-outline" type="button" @click="toLogin">已有账号，去登录</button>
      </form>
    </div>
    <div class="card register-side">
      <h3>注册提示</h3>
      <ul class="register-list">
        <li>用户名建议使用真实姓名，便于班级管理</li>
        <li>初始密码请自行修改，避免重复使用常见口令</li>
        <li>注册后即可参与测试并累计积分</li>
      </ul>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import { useRouter } from "vue-router";
import { register } from "../api/auth";

const router = useRouter();
const form = reactive({
  studentNo: "",
  username: "",
  password: "",
  captcha: ""
});
const error = ref("");
const loading = ref(false);

const handleRegister = async () => {
  error.value = "";
  if (!form.studentNo || !form.username || !form.password || !form.captcha) {
    error.value = "请完整填写注册信息";
    return;
  }
  try {
    loading.value = true;
    await register(form);
    window.alert("注册成功，请登录");
    router.push("/login");
  } catch (err) {
    error.value = err?.message || "注册失败，请稍后再试";
  } finally {
    loading.value = false;
  }
};

const toLogin = () => {
  router.push("/login");
};
</script>

<style scoped>
.register-page {
  display: grid;
  gap: 24px;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  align-items: start;
}

.register-card {
  padding: 28px;
}

.register-header h2 {
  margin: 10px 0 6px;
}

.register-side {
  padding: 26px;
}

.register-list {
  margin: 14px 0 0;
  padding-left: 18px;
  color: var(--muted);
  line-height: 1.7;
}
</style>
