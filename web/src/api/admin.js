import http from "./http";

export function getStats(adminId) {
  return http.get("/api/admin/stats", { params: { adminId } });
}

export function listUsers(adminId) {
  return http.get("/api/admin/users", { params: { adminId } });
}

export function updateUser(payload) {
  return http.post("/api/admin/users/update", payload);
}

export function resetUserPassword(payload) {
  return http.post("/api/admin/users/reset-password", payload);
}

export function deleteUser(adminId, userId) {
  return http.delete(`/api/admin/users/${userId}`, { params: { adminId } });
}

export function createArticle(payload) {
  return http.post("/api/articles", payload);
}

export function updateArticle(id, payload) {
  return http.put(`/api/articles/${id}`, payload);
}

export function deleteArticle(id, adminId) {
  return http.delete(`/api/articles/${id}`, { params: { adminId } });
}

export function createCase(payload) {
  return http.post("/api/cases", payload);
}

export function updateCase(id, payload) {
  return http.put(`/api/cases/${id}`, payload);
}

export function deleteCase(id, adminId) {
  return http.delete(`/api/cases/${id}`, { params: { adminId } });
}

export function createQuestion(payload) {
  return http.post("/api/questions", payload);
}

export function updateQuestion(id, payload) {
  return http.put(`/api/questions/${id}`, payload);
}

export function deleteQuestion(id, adminId) {
  return http.delete(`/api/questions/${id}`, { params: { adminId } });
}

export function listRiskReports() {
  return http.get("/api/risk/reports");
}

export function reviewRisk(reportId, payload) {
  return http.post(`/api/risk/review/${reportId}`, payload);
}

export function publishAlert(payload) {
  return http.post("/api/alerts", payload);
}
