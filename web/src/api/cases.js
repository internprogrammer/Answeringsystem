import http from "./http";

export function listCases(fraudType) {
  return http.get("/api/cases", {
    params: fraudType ? { fraudType } : {}
  });
}

export function getCaseDetail(id) {
  return http.get(`/api/cases/${id}`);
}

export function listCaseComments(caseId) {
  return http.get(`/api/cases/${caseId}/comments`);
}

export function addCaseComment(payload) {
  return http.post("/api/cases/comment", payload);
}

export function addCaseFavorite(payload) {
  return http.post("/api/user/favorite", payload);
}
