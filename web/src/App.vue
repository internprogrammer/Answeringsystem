<template>
  <div class="app-shell">
    <header class="topbar">
      <div class="topbar-inner">
        <div class="brand">
          <div class="brand-logo">反诈</div>
          <span>校园反诈知识科普系统</span>
        </div>
        <nav class="nav">
          <RouterLink class="nav-link" to="/">首页</RouterLink>
          <RouterLink class="nav-link" to="/articles">知识科普</RouterLink>
          <RouterLink class="nav-link" to="/cases">案例库</RouterLink>
          <RouterLink class="nav-link" to="/tests">互动测试</RouterLink>
          <RouterLink class="nav-link" to="/community">社区</RouterLink>
          <RouterLink class="nav-link" to="/risk">风险检测</RouterLink>
          <RouterLink class="nav-link" to="/me">我的</RouterLink>
          <RouterLink v-if="isAdmin" class="nav-link" to="/admin">后台管理</RouterLink>
        </nav>
        <div class="user-info">
          <div v-if="user" class="avatar-sm">
            <img v-if="avatarUrl" :src="avatarUrl" alt="头像" />
            <span v-else>{{ avatarText }}</span>
          </div>
          <span v-if="user">您好，{{ user.username }}</span>
          <RouterLink v-if="!user" class="btn btn-outline" to="/login">登录</RouterLink>
          <button v-else class="btn btn-outline" @click="logout">退出登录</button>
        </div>
      </div>
    </header>

    <main class="main-content">
      <RouterView />
    </main>

    <AlertModal v-if="alertVisible" :alert="alertData" @close="closeAlert" />
  </div>
</template>

<script setup>
import { ref, onMounted, onBeforeUnmount, computed } from "vue";
import { useRouter } from "vue-router";
import AlertModal from "./components/AlertModal.vue";
import { getUser, clearUser } from "./utils/storage";
import { getLatestAlert, closeAlert as closeAlertApi } from "./api/alert";

const router = useRouter();
const user = ref(getUser());
const isAdmin = ref(user.value?.role === "ADMIN");

const avatarText = computed(() => {
  if (!user.value?.username) {
    return "我";
  }
  return user.value.username.slice(0, 1);
});

const avatarUrl = computed(() => user.value?.avatarUrl || "");

const alertVisible = ref(false);
const alertData = ref(null);

const refreshUser = () => {
  user.value = getUser();
  isAdmin.value = user.value?.role === "ADMIN";
};

const loadAlert = async () => {
  if (!user.value) {
    return;
  }
  try {
    const latest = await getLatestAlert(user.value.id);
    if (latest) {
      alertData.value = latest;
      alertVisible.value = true;
    }
  } catch (error) {
    // 忽略拉取失败，避免影响主流程
  }
};

const closeAlert = async () => {
  if (!user.value || !alertData.value) {
    return;
  }
  await closeAlertApi(alertData.value.id, user.value.id);
  alertVisible.value = false;
  alertData.value = null;
};

const logout = () => {
  clearUser();
  user.value = null;
  router.push("/login");
};

onMounted(() => {
  refreshUser();
  loadAlert();
  window.addEventListener("user-change", refreshUser);
});

onBeforeUnmount(() => {
  window.removeEventListener("user-change", refreshUser);
});
</script>
