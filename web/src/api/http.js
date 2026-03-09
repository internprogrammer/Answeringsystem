import axios from "axios";

// 统一请求封装
const http = axios.create({
  baseURL: "",
  timeout: 10000
});

http.interceptors.response.use(
  (response) => {
    const result = response.data;
    if (result && typeof result.code !== "undefined") {
      if (result.code === 0) {
        return result.data;
      }
      return Promise.reject(new Error(result.message || "请求失败"));
    }
    return result;
  },
  (error) => {
    const message =
      error?.response?.data?.message ||
      error?.response?.data?.error ||
      error?.message ||
      "请求失败";
    return Promise.reject(new Error(message));
  }
);

export default http;
