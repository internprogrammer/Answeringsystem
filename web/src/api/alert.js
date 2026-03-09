import http from "./http";

export function getLatestAlert(userId) {
  return http.get(`/api/alerts/latest/${userId}`);
}

export function closeAlert(alertId, userId) {
  return http.post("/api/alerts/close", null, {
    params: { alertId, userId }
  });
}
