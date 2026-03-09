import { defineConfig } from "vite";
import vue from "@vitejs/plugin-vue";

// Vite 配置：开发阶段转发 /api 到后端
export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173,
    host: true,
    proxy: {
      "/api": {
        target: "http://localhost:8080",
        changeOrigin: true
      },
      "/uploads": {
        target: "http://localhost:8080",
        changeOrigin: true
      }
    }
  }
});
