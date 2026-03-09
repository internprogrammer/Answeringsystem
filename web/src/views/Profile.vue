<template>
  <div class="profile">
    <section class="card profile-card">
      <div class="profile-head">
        <div class="avatar">
          <img v-if="avatarUrl" :src="avatarUrl" alt="头像" />
          <span v-else>{{ avatarText }}</span>
        </div>
        <div>
          <h2 class="section-title">我的信息</h2>
          <p class="muted">完善个人信息，便于系统统计与学习记录</p>
          <div class="avatar-actions">
            <label class="btn btn-outline small">
              {{ uploading ? "上传中..." : "更换头像" }}
              <input type="file" accept="image/*" @change="onAvatarChange" />
            </label>
          </div>
        </div>
      </div>
      <div v-if="profile" class="profile-info">
        <div>
          <p>学号：{{ profile.studentNo }}</p>
          <p>用户名：{{ profile.username }}</p>
          <p>院系：{{ profile.college || "未填写" }}</p>
          <p>班级：{{ profile.clazz || "未填写" }}</p>
          <p>积分：{{ profile.points }}</p>
        </div>
        <div class="form">
          <input v-model="form.username" class="input" type="text" placeholder="修改用户名" />
          <input v-model="form.college" class="input" type="text" placeholder="修改院系" />
          <input v-model="form.clazz" class="input" type="text" placeholder="修改班级" />
          <button class="btn btn-primary" type="button" @click="saveProfile">保存信息</button>
        </div>
      </div>
    </section>

    <section class="card password-card">
      <h3>修改密码</h3>
      <div class="form">
        <input v-model="passwordForm.oldPassword" class="input" type="password" placeholder="旧密码" />
        <input v-model="passwordForm.newPassword" class="input" type="password" placeholder="新密码" />
        <button class="btn btn-outline" type="button" @click="changePassword">修改密码</button>
      </div>
    </section>

    <section class="card favorite-card">
      <h3>我的收藏</h3>
      <div class="favorite-list">
        <div v-for="item in favoriteDetails" :key="item.key" class="favorite-item">
          <div>
            <strong>{{ item.title }}</strong>
            <p class="muted">{{ item.typeLabel }}</p>
          </div>
          <button class="btn btn-outline small" type="button" @click="remove(item)">取消收藏</button>
        </div>
        <p v-if="favoriteDetails.length === 0" class="muted">暂无收藏。</p>
      </div>
    </section>

    <section class="card wrong-card">
      <h3>错题复习</h3>
      <div class="wrong-list">
        <div v-for="item in wrongQuestions" :key="item.questionId" class="wrong-item">
          <p><strong>{{ item.content }}</strong></p>
          <p class="muted">正确答案：{{ item.correctOption }}</p>
          <p class="analysis">解析：{{ item.analysis }}</p>
        </div>
        <p v-if="wrongQuestions.length === 0" class="muted">暂无错题。</p>
      </div>
    </section>
  </div>
</template>

<script setup>
import { reactive, ref, computed } from "vue";
import { getProfile, updateProfile, updatePassword, updateAvatar, listFavorites, removeFavorite } from "../api/user";
import { listArticles } from "../api/articles";
import { listCases } from "../api/cases";
import { listWrongQuestions } from "../api/tests";
import { uploadFile } from "../api/files";
import { getUser, setUser } from "../utils/storage";

const currentUser = getUser();
const profile = ref(null);
const form = reactive({
  username: "",
  college: "",
  clazz: ""
});
const passwordForm = reactive({
  oldPassword: "",
  newPassword: ""
});
const favoriteDetails = ref([]);
const wrongQuestions = ref([]);
const uploading = ref(false);

const avatarText = computed(() => {
  if (!profile.value?.username) {
    return "我";
  }
  return profile.value.username.slice(0, 1);
});

const avatarUrl = computed(() => profile.value?.avatarUrl || "");

const loadProfile = async () => {
  profile.value = await getProfile(currentUser.id);
  form.username = profile.value.username;
  form.college = profile.value.college || "";
  form.clazz = profile.value.clazz || "";
  setUser(profile.value);
};

const onAvatarChange = async (event) => {
  const file = event.target.files?.[0];
  if (!file) {
    return;
  }
  try {
    uploading.value = true;
    const url = await uploadFile(file);
    const updated = await updateAvatar({
      userId: currentUser.id,
      avatarUrl: url
    });
    profile.value = updated;
    setUser(updated);
  } catch (err) {
    window.alert(err?.message || "头像更新失败");
  } finally {
    uploading.value = false;
  }
};

const saveProfile = async () => {
  const username = form.username.trim();
  const usernameValid = /^[\u4e00-\u9fa5A-Za-z0-9_]{2,20}$/.test(username);
  if (!usernameValid) {
    window.alert("用户名需为2-20位中文、字母、数字或下划线");
    return;
  }
  if (form.college && form.college.length > 64) {
    window.alert("院系长度不能超过64位");
    return;
  }
  if (form.clazz && form.clazz.length > 64) {
    window.alert("班级长度不能超过64位");
    return;
  }
  try {
    const updated = await updateProfile({
      userId: currentUser.id,
      username,
      college: form.college,
      clazz: form.clazz
    });
    profile.value = updated;
    setUser(updated);
    window.alert("保存成功");
  } catch (err) {
    window.alert(err?.message || "保存失败");
  }
};

const changePassword = async () => {
  if (!passwordForm.oldPassword || !passwordForm.newPassword) {
    window.alert("请输入完整密码");
    return;
  }
  if (passwordForm.newPassword.length < 6 || passwordForm.newPassword.length > 32) {
    window.alert("新密码长度需为6-32位");
    return;
  }
  if (passwordForm.oldPassword === passwordForm.newPassword) {
    window.alert("新密码不能与旧密码相同");
    return;
  }
  try {
    await updatePassword({
      userId: currentUser.id,
      oldPassword: passwordForm.oldPassword,
      newPassword: passwordForm.newPassword
    });
    passwordForm.oldPassword = "";
    passwordForm.newPassword = "";
    window.alert("密码修改成功");
  } catch (err) {
    window.alert(err?.message || "密码修改失败");
  }
};

const loadFavorites = async () => {
  const favorites = (await listFavorites(currentUser.id)) || [];
  const articles = await listArticles("");
  const cases = await listCases("");
  const articleMap = new Map((articles || []).map((item) => [item.id, item.title]));
  const caseMap = new Map((cases || []).map((item) => [item.id, item.title]));
  favoriteDetails.value = favorites.map((item) => ({
    key: `${item.favoriteType}-${item.targetId}`,
    id: item.targetId,
    type: item.favoriteType,
    typeLabel: item.favoriteType === "ARTICLE" ? "反诈文章" : "反诈案例",
    title:
      item.favoriteType === "ARTICLE"
        ? articleMap.get(item.targetId) || "文章已删除"
        : caseMap.get(item.targetId) || "案例已删除"
  }));
};

const remove = async (item) => {
  await removeFavorite({
    userId: currentUser.id,
    favoriteType: item.type,
    targetId: item.id
  });
  await loadFavorites();
};

const loadWrongQuestions = async () => {
  wrongQuestions.value = (await listWrongQuestions(currentUser.id)) || [];
};

loadProfile();
loadFavorites();
loadWrongQuestions();
</script>

<style scoped>
.profile {
  display: grid;
  gap: 20px;
}

.profile-card {
  padding: 22px;
}

.profile-head {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 16px;
}

.avatar {
  width: 56px;
  height: 56px;
  border-radius: 16px;
  background: linear-gradient(135deg, #1b7f6b, #4fb59c);
  color: #ffffff;
  display: grid;
  place-items: center;
  font-weight: 700;
  font-size: 20px;
  overflow: hidden;
}

.avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.avatar-actions {
  margin-top: 6px;
}

.avatar-actions input[type="file"] {
  display: none;
}

.profile-info {
  display: grid;
  gap: 16px;
  grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
}

.password-card,
.favorite-card,
.wrong-card {
  padding: 22px;
}

.favorite-list,
.wrong-list {
  margin-top: 12px;
  display: grid;
  gap: 12px;
  max-height: 320px;
  overflow-y: auto;
  padding-right: 4px;
}

.favorite-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px;
  background: #f9fbfd;
  border-radius: 12px;
  border: 1px solid #eef2f6;
}

.wrong-item {
  padding: 12px;
  border-radius: 12px;
  background: #f8fafc;
  border: 1px solid #edf1f5;
}

.analysis {
  color: #475569;
}

.small {
  padding: 6px 12px;
  font-size: 12px;
}
</style>
