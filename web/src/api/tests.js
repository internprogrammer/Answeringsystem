import http from "./http";

export function startTest(payload) {
  return http.post("/api/tests/start", payload);
}

export function submitTest(payload) {
  return http.post("/api/tests/submit", payload);
}

export function listQuestionStats() {
  return http.get("/api/tests/question-stats");
}

export function listWrongQuestions(userId) {
  return http.get(`/api/tests/wrong-questions/${userId}`);
}

export function listDiscussions(questionId) {
  return http.get(`/api/tests/discussion/${questionId}`);
}

export function addDiscussion(payload) {
  return http.post("/api/tests/discussion", payload);
}
