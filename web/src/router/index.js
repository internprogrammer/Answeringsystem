import { createRouter, createWebHistory } from "vue-router";
import { getUser } from "../utils/storage";
import Home from "../views/Home.vue";
import Login from "../views/Login.vue";
import Register from "../views/Register.vue";
import Articles from "../views/Articles.vue";
import Cases from "../views/Cases.vue";
import Tests from "../views/Tests.vue";
import Community from "../views/Community.vue";
import Risk from "../views/Risk.vue";
import Profile from "../views/Profile.vue";
import Admin from "../views/Admin.vue";

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: "/", name: "home", component: Home },
    { path: "/login", name: "login", component: Login },
    { path: "/register", name: "register", component: Register },
    { path: "/articles", name: "articles", component: Articles },
    { path: "/cases", name: "cases", component: Cases },
    { path: "/tests", name: "tests", component: Tests },
    { path: "/community", name: "community", component: Community },
    { path: "/risk", name: "risk", component: Risk },
    { path: "/me", name: "me", component: Profile },
    { path: "/admin", name: "admin", component: Admin }
  ]
});

router.beforeEach((to) => {
  const user = getUser();
  if (!user && to.name !== "login" && to.name !== "register") {
    return { name: "login" };
  }
  if (to.name === "admin" && user?.role !== "ADMIN") {
    return { name: "home" };
  }
  return true;
});

export default router;
