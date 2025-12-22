// src/api/Drug.js
import axios from "../utils/request"

// 获取药品列表
export function list(queryParams) { 
    // queryParams 应该是普通对象，不是 ref
    return axios.get("/drug/list", {
        params: queryParams  // 直接传递，不需要 .value
    })
}

// 获取单个药品详情
export function getById(id) {
    return axios.get(`/drug/${id}`)
}

// 添加药品
export function add(drug) { 
    // drug 应该是普通对象，不是 ref
    return axios.post("/drug/add", drug)  // 不需要 .value
}

// 编辑药品
export function edit(drug) { 
    return axios.put("/drug/edit", drug)  // 不需要 .value
}

// 删除药品（批量）
export function del(ids) { 
    // 根据你的 Controller，应该是 DELETE /drug/delete 并传递数组
    return axios.delete("/drug/delete", {
        data: { ids }  // 传递数组
    })
}

// 或者如果你想让路径更 RESTful：
export function delById(id) {
    return axios.delete(`/drug/${id}`)
}