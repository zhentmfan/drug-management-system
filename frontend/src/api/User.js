// src/api/User.js
import axios from "../utils/request"

export function login(user) {
  console.log('发送登录请求，数据:', user)
  // 确保使用正确的 Content-Type
  return axios.post("/login", user, {
    headers: {
      'Content-Type': 'application/json'
    }
  })
}

export function isValidToken(token) {
  return axios.get("/token/isValid", { params: { token: token } })
}