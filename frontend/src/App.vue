<template>
  <div id="app">
    <el-container>
      <el-header>
        <div class="header">
          <h1>用户管理系统</h1>
          <div class="user-info" v-if="user">
            <span>欢迎，{{ user.realName || user.username }}</span>
            <el-button type="text" @click="logout">退出</el-button>
          </div>
        </div>
      </el-header>
      <el-container>
        <el-aside width="200px" v-if="user">
          <el-menu
            :default-active="$route.path"
            class="el-menu-vertical"
            router
          >
            <el-menu-item index="/users">
              <i class="el-icon-user"></i>
              <span>用户管理</span>
            </el-menu-item>
            <el-menu-item index="/dashboard">
              <i class="el-icon-data-line"></i>
              <span>数据统计</span>
            </el-menu-item>
          </el-menu>
        </el-aside>
        <el-main>
          <router-view/>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script>
import { mapState, mapMutations } from 'vuex'

export default {
  name: 'App',
  computed: {
    ...mapState(['user'])
  },
  methods: {
    ...mapMutations(['setUser']),
    logout() {
      this.setUser(null)
      this.$router.push('/login')
      this.$message.success('退出成功')
    }
  }
}
</script>

<style>
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  color: #2c3e50;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 100%;
  background-color: #409EFF;
  color: white;
  padding: 0 20px;
}

.header h1 {
  margin: 0;
  font-size: 24px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 10px;
}

.el-menu-vertical {
  height: 100%;
}

.el-main {
  padding: 20px;
}
</style>
