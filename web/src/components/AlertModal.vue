<template>
  <div class="alert-mask">
    <div class="alert-card">
      <div class="alert-header">
        <span class="tag">最新预警</span>
        <h3>{{ alert.title }}</h3>
      </div>
      <p class="alert-content">{{ alert.content }}</p>
      <button class="btn btn-primary" @click="$emit('close')">我已知晓并关闭</button>
    </div>
  </div>
</template>

<script setup>
defineProps({
  alert: {
    type: Object,
    required: true
  }
});
</script>

<style scoped>
.alert-mask {
  position: fixed;
  inset: 0;
  background: rgba(15, 23, 42, 0.45);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 30;
  padding: 24px;
}

.alert-card {
  max-width: 520px;
  width: 100%;
  background: #ffffff;
  border-radius: 18px;
  padding: 26px;
  border: 1px solid #f1f4f8;
  box-shadow: 0 20px 40px rgba(15, 23, 42, 0.2);
  animation: popIn 0.3s ease;
}

.alert-header h3 {
  margin: 10px 0 8px;
  font-size: 20px;
}

.alert-content {
  color: #4b5563;
  line-height: 1.7;
  margin-bottom: 18px;
}

@keyframes popIn {
  from {
    opacity: 0;
    transform: scale(0.96);
  }
  to {
    opacity: 1;
    transform: scale(1);
  }
}
</style>
