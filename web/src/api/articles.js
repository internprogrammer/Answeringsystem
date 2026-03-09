import http from "./http";

export function listArticles(category) {
  return http.get("/api/articles", {
    params: category ? { category } : {}
  });
}

export function getArticle(id) {
  return http.get(`/api/articles/${id}`);
}

export function addArticleFavorite(payload) {
  return http.post("/api/user/favorite", payload);
}
