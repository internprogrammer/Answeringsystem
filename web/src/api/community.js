import http from "./http";

export function listPosts() {
  return http.get("/api/community/posts");
}

export function createPost(payload) {
  return http.post("/api/community/post", payload);
}

export function listComments(postId) {
  return http.get(`/api/community/comments/${postId}`);
}

export function addComment(payload) {
  return http.post("/api/community/comment", payload);
}
