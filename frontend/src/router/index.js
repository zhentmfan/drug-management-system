import { createRouter, createWebHistory } from 'vue-router'
import { ElMessage } from 'element-plus'
import * as userService from '../api/User'  // 这个路径是正确的

const routes = [
    { 
        path: '/', 
        name: 'Home', 
        component: () => import('../views/Home.vue') 
    },
    { 
        path: '/category',  // 改为小写（重要！）
        name: 'Category', 
        component: () => import('../views/Category.vue') 
    },
    { 
        path: '/drug',      // 改为小写（重要！）
        name: 'Drug', 
        component: () => import('../views/Drug.vue') 
    },
    { 
        path: '/login',     // 改为小写（重要！）
        name: 'Login', 
        component: () => import('../views/security/Login.vue') 
    },
    // 添加一个通配符路由处理404
    {
        path: '/:pathMatch(.*)*',
        name: 'NotFound',
        redirect: '/'
    }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

router.beforeEach((to, from, next) => {
    // 设置页面标题
    document.title = '药品信息管理系统'
    
    // 统一转小写处理，避免大小写问题
    const path = to.path.toLowerCase()
    
    // 如果访问的是根路径，直接允许
    if (path === '/') {
        next()
        return
    }
    
    // 如果访问的是登录页
    if (path === '/login') {
        // 如果已经有token，跳转到首页
        const token = localStorage.getItem('token')
        const user = localStorage.getItem('user')
        if (token && user) {
            next('/')
        } else {
            next()
        }
        return
    }
    
    // 检查用户是否登录
    let user = JSON.parse(localStorage.getItem("user"))
    
    if (!user || !user.token) {
        ElMessage.warning("请先登录")
        next({ path: '/login' })
        return
    }
    
    // 验证token的有效性
    userService.isValidToken(user.token)
        .then(resp => {
            // 根据你的后端API调整
            // 如果token有效
            if (resp.data.code === 200) {
                const tokenRtn = resp.data.data
                
                // 如果返回了新token，更新本地存储
                if (tokenRtn && user.token !== tokenRtn) {
                    user.token = tokenRtn
                    localStorage.setItem("user", JSON.stringify(user))
                }
                
                next()
            } else {
                // token无效
                localStorage.removeItem("user")
                localStorage.removeItem("token")
                ElMessage.warning("登录已过期，请重新登录")
                next({ path: '/login' })
            }
        })
        .catch(error => {
            console.error('Token验证失败:', error)
            // 如果验证API出错，暂时允许访问（开发环境）
            // 生产环境应该跳转到登录页
            next()
            // 或者：
            // localStorage.removeItem("user")
            // localStorage.removeItem("token")
            // ElMessage.error("登录状态异常，请重新登录")
            // next({ path: '/login' })
        })
})

export default router