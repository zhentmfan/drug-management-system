<template>
  <div class="login-container">
    <div class="login-box">
      <div class="login-header">
        <h2>药品信息管理系统</h2>
        <p>用户登录</p>
      </div>
      
      <el-form
        ref="loginFormRef"
        :model="loginForm"
        :rules="loginRules"
        label-width="80px"
        @keyup.enter="handleLogin"
        class="login-form"
      >
        <el-form-item label="用户名" prop="username">
          <el-input
            v-model="loginForm.username"
            placeholder="请输入用户名"
            clearable
            size="large"
          >
            <template #prefix>
              <el-icon><User /></el-icon>
            </template>
          </el-input>
        </el-form-item>
        
        <el-form-item label="密码" prop="password">
          <el-input
            v-model="loginForm.password"
            type="password"
            placeholder="请输入密码"
            show-password
            clearable
            size="large"
          >
            <template #prefix>
              <el-icon><Lock /></el-icon>
            </template>
          </el-input>
        </el-form-item>
        
        <el-form-item>
          <el-button
            type="primary"
            :loading="loading"
            @click="handleLogin"
            class="login-btn"
            size="large"
          >
            {{ loading ? '登录中...' : '登录' }}
          </el-button>
        </el-form-item>
        
        <div class="login-footer">
          <p>测试账号：admin / 123456</p>
          <p>或：doctor / doctor123 | pharmacist / pharma123</p>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'
import * as UserService from '../../api/User'

const router = useRouter()
const loginFormRef = ref()

// 表单数据
const loginForm = reactive({
  username: '',
  password: ''
})

// 表单验证规则
const loginRules = reactive({
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '长度在 3 到 20 个字符', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '长度在 6 到 20 个字符', trigger: 'blur' }
  ]
})

// 加载状态
const loading = ref(false)

// 登录方法
const handleLogin = async () => {
  // 验证表单
  if (!loginFormRef.value) return
  
  try {
    const valid = await loginFormRef.value.validate()
    if (!valid) {
      ElMessage.warning('请正确填写表单信息')
      return
    }
    
    loading.value = true
    
    // 调用登录接口
    const response = await UserService.login(loginForm)
    
    if (response.data.code === 200) {
      // 保存 token 和用户信息
      localStorage.setItem('token', response.data.data.token)
      localStorage.setItem('user', JSON.stringify(response.data.data))
      
      ElMessage.success({
        message: '登录成功',
        duration: 1500,
        onClose: () => {
          // 跳转到首页
          router.push('/')
        }
      })
    } else {
      ElMessage.error(response.data.msg || '登录失败')
    }
  } catch (error) {
    console.error('登录失败:', error)
    
    // 根据错误类型显示不同的提示信息
    if (error.response) {
      // 服务器返回了错误状态码
      if (error.response.status === 401) {
        ElMessage.error('用户名或密码错误')
      } else if (error.response.status === 404) {
        ElMessage.error('登录接口不存在，请检查网络配置')
      } else if (error.response.data && error.response.data.msg) {
        ElMessage.error(error.response.data.msg)
      } else {
        ElMessage.error(`服务器错误: ${error.response.status}`)
      }
    } else if (error.request) {
      // 请求已发送但未收到响应
      ElMessage.error('网络连接失败，请检查服务器状态')
    } else {
      // 其他错误
      ElMessage.error(error.message || '登录失败，请重试')
    }
  } finally {
    loading.value = false
  }
}

// 页面加载时检查是否已登录
onMounted(() => {
  const token = localStorage.getItem('token')
  const user = localStorage.getItem('user')
  
  if (token && user) {
    // 验证 token 是否有效
    UserService.isValidToken(token).then(response => {
      if (response.data.code === 200) {
        // token 有效，跳转到首页
        router.push('/')
      } else {
        // token 无效，清除本地存储
        localStorage.removeItem('token')
        localStorage.removeItem('user')
      }
    }).catch(() => {
      // 验证失败，清除本地存储
      localStorage.removeItem('token')
      localStorage.removeItem('user')
    })
  }
  
  // 可以在这里设置默认的测试账号（开发环境下）
  if (process.env.NODE_ENV === 'development') {
    loginForm.username = 'admin'
    loginForm.password = '123456'
  }
})

// 如果需要支持回车键登录，可以添加这个
const handleKeyup = (e) => {
  if (e.key === 'Enter') {
    handleLogin()
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  background-image: url('../../public/img/bg.jpeg'); /* 使用你的背景图 */
  background-size: cover;
  background-position: center;
  background-blend-mode: overlay;
  background-color: rgba(102, 126, 234, 0.8);
}

.login-box {
  width: 600px;
  padding: 40px;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 12px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
  backdrop-filter: blur(10px);
}

.login-header {
  text-align: center;
  margin-bottom: 30px;
}

.login-header h2 {
  color: #2c3e50;
  margin: 0 0 10px 0;
  font-size: 24px;
  font-weight: 600;
}

.login-header p {
  color: #7f8c8d;
  margin: 0;
  font-size: 14px;
}

.login-form {
  margin-top: 20px;
}

.login-btn {
  width: 100%;
  height: 45px;
  font-size: 16px;
  font-weight: 500;
  margin-top: 10px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  transition: all 0.3s ease;
}

.login-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 10px 20px rgba(102, 126, 234, 0.3);
}

.login-btn:active {
  transform: translateY(0);
}

.login-footer {
  margin-top: 20px;
  padding-top: 15px;
  border-top: 1px solid #eee;
  text-align: center;
  font-size: 12px;
  color: #95a5a6;
}

.login-footer p {
  margin: 5px 0;
}

:deep(.el-input__wrapper) {
  border-radius: 8px;
}

:deep(.el-input__prefix) {
  display: flex;
  align-items: center;
  margin-left: 8px;
}

.el-icon {
  color: #c0c4cc;
}
</style>