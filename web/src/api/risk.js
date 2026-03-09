import http from "./http";

export function reportRisk(payload) {
  return http.post("/api/risk/report", payload);
}

export function listUserReports(userId) {
  return http.get(`/api/risk/user/${userId}`);
}
