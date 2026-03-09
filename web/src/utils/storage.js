// 本地存储工具
export function setUser(user) {
  localStorage.setItem("user", JSON.stringify(user));
  window.dispatchEvent(new Event("user-change"));
}

export function getUser() {
  const raw = localStorage.getItem("user");
  if (!raw) {
    return null;
  }
  try {
    return JSON.parse(raw);
  } catch (error) {
    return null;
  }
}

export function clearUser() {
  localStorage.removeItem("user");
  window.dispatchEvent(new Event("user-change"));
}
