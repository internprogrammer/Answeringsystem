import http from "./http";

export function getProfile(userId) {
  return http.get(`/api/user/${userId}`);
}

export function updateProfile(payload) {
  return http.post("/api/user/update-profile", payload);
}

export function updateAvatar(payload) {
  return http.post("/api/user/update-avatar", payload);
}

export function updatePassword(payload) {
  return http.post("/api/user/update-password", payload);
}

export function listFavorites(userId) {
  return http.get(`/api/user/${userId}/favorites`);
}

export function removeFavorite(payload) {
  return http.post("/api/user/favorite/remove", payload);
}

export function leaderboard() {
  return http.get("/api/user/leaderboard");
}
