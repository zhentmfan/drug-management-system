<script setup>
 import {ref} from 'vue'
 import router from './router'

 document.title = "药品信息管理系统"
 let user=ref(JSON.parse(localStorage.getItem("user")))
 
 const handleLogin=()=>{
  localStorage.removeItem("user")
  user.value=null
  router.push('/Login')
 }
 const handleLogout=()=>{
  handleLogin()
 }
</script>
<!-- 页面布局 -->
<template>
  <div class="common-layout">
    <el-container>
      <el-header>
        药品信息管理系统
        <div id="loginOut">
          <!-- 将 type="text" 改为 type="link" -->
          <template v-if="user==null">
            <el-button type="link" @click="handleLogin">
              <img src="../img/login.png">登录
            </el-button>
          </template>
          <template v-else>
            欢迎{{user.username}}
            <el-button type="link" @click="handleLogout">
              <img src="../img/logout.png">退出
            </el-button>
          </template>
        </div>
      </el-header>
      <div class="common-layout">
        <el-container>
          <el-aside width="200px">
            <router-link to="/Register" class="nav-link module">用户注册</router-link> 
            <router-link to="/Category" class="nav-link module">分类管理</router-link> 
            <router-link to="/Drug" class="nav-link module">药品管理</router-link>  
          </el-aside>
          <el-main><router-view /></el-main>
        </el-container>
      </div>
      <el-footer> Copyright © 2025 </el-footer>
    </el-container>
  </div>
</template>
 
<style scoped>
body {
  margin: 0;
  font-family: 微软雅黑;
  font-size: 14px;
}

/* 统一布局容器 */
.common-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  min-width: 1400px; /* 设置最小宽度，强制加宽 */
}

/* 头部样式 */
.el-header {
  width: 100%;
  height: 60px !important;
  background: linear-gradient(to right, #409EFF, #337ecc);
  color: white;
  text-align: center;
  line-height: 60px;
  font-size: 22px;
  font-weight: bold;
  position: relative;
  padding: 0 30px; /* 左右内边距增加 */
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

#loginOut {
  position: absolute;
  right: 30px; /* 向右移动一些 */
  top: 0px;
}

#loginOut .el-button--text {
  background-color: transparent;
  color: white;
  font-size: 16px;
  font-weight: normal;
}

#loginOut img {
  width: 18px;
  margin-right: 5px;
}

/* 主体布局 */
.common-layout > .el-container {
  flex: 1;
  min-height: calc(100vh - 120px);
}

/* 侧边栏 - 加宽 */
.el-aside {
  width: 280px !important; /* 从220px改为280px，加宽60px */
  min-height: calc(100vh - 120px);
  background: #f0f2f5;
  padding: 20px 0 0 0;
  border-right: 1px solid #e8e8e8;
}

/* 导航链接样式 - 加宽 */
.nav-link.module {
  text-decoration: none;
  background: #409EFF;
  color: white;
  display: block;
  margin: 10px auto;
  width: 240px !important; /* 从160px改为240px，加宽80px */
  height: 45px;
  line-height: 45px;
  text-align: center;
  border-radius: 6px;
  font-size: 16px;
  font-weight: 500;
  transition: all 0.3s ease;
}

.nav-link.module:hover {
  background: #337ecc;
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(64, 158, 255, 0.3);
}

.nav-link.module:active {
  transform: translateY(0);
}

/* 主要内容区 - 加宽（增加左右内边距） */
.el-main {
  padding: 20px 50px !important; /* 从30px改为50px，增加20px */
  background: #f5f7fa;
  min-height: calc(100vh - 120px);
  overflow-y: auto;
}

/* 页脚 */
.el-footer {
  width: 100%;
  height: 60px !important;
  background: #304156;
  color: #a0a0a0;
  text-align: center;
  line-height: 60px;
  font-size: 14px;
  border-top: 1px solid #e8e8e8;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .common-layout {
    min-width: 100%; /* 小屏幕上恢复100%宽度 */
  }
  
  .el-aside {
    width: 60px !important;
  }
  
  .nav-link.module span {
    display: none;
  }
  
  .nav-link.module {
    width: 40px !important;
    height: 40px;
    line-height: 40px;
    font-size: 0;
  }
  
  .el-main {
    padding: 20px 15px !important; /* 小屏幕上减少内边距 */
  }
}
</style>
