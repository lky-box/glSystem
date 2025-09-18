<template>
  <div class="dashboard">
    <h2>数据统计</h2>
    
    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stats-cards">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon user-icon">
              <i class="el-icon-user"></i>
            </div>
            <div class="stat-info">
              <div class="stat-number">{{ stats.totalUsers }}</div>
              <div class="stat-label">总用户数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon active-icon">
              <i class="el-icon-check"></i>
            </div>
            <div class="stat-info">
              <div class="stat-number">{{ stats.activeUsers }}</div>
              <div class="stat-label">活跃用户</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon disabled-icon">
              <i class="el-icon-close"></i>
            </div>
            <div class="stat-info">
              <div class="stat-number">{{ stats.disabledUsers }}</div>
              <div class="stat-label">禁用用户</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon new-icon">
              <i class="el-icon-plus"></i>
            </div>
            <div class="stat-info">
              <div class="stat-number">{{ stats.newUsers }}</div>
              <div class="stat-label">本月新增</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20" class="charts-row">
      <el-col :span="12">
        <el-card>
          <div slot="header">
            <span>用户状态分布</span>
          </div>
          <div ref="statusChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <div slot="header">
            <span>用户性别分布</span>
          </div>
          <div ref="genderChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 最近用户 -->
    <el-card class="recent-users">
      <div slot="header">
        <span>最近注册用户</span>
      </div>
      <el-table :data="recentUsers" style="width: 100%">
        <el-table-column prop="username" label="用户名" width="120"></el-table-column>
        <el-table-column prop="realName" label="真实姓名" width="120"></el-table-column>
        <el-table-column prop="email" label="邮箱" width="200"></el-table-column>
        <el-table-column prop="createTime" label="注册时间" width="180">
          <template slot-scope="scope">
            {{ formatDate(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="80">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script>
import * as echarts from 'echarts'

export default {
  name: 'Dashboard',
  data() {
    return {
      stats: {
        totalUsers: 0,
        activeUsers: 0,
        disabledUsers: 0,
        newUsers: 0
      },
      recentUsers: []
    }
  },
  created() {
    this.loadStats()
    this.loadRecentUsers()
  },
  mounted() {
    this.$nextTick(() => {
      this.initCharts()
    })
  },
  methods: {
    async loadStats() {
      try {
        const response = await this.$http.get('/api/users')
        if (response.data.code === 200) {
          const users = response.data.data
          this.stats.totalUsers = users.length
          this.stats.activeUsers = users.filter(user => user.status === 1).length
          this.stats.disabledUsers = users.filter(user => user.status === 0).length
          
          // 计算本月新增用户
          const now = new Date()
          const thisMonth = new Date(now.getFullYear(), now.getMonth(), 1)
          this.stats.newUsers = users.filter(user => {
            const createTime = new Date(user.createTime)
            return createTime >= thisMonth
          }).length
        }
      } catch (error) {
        this.$message.error('加载统计数据失败')
      }
    },
    async loadRecentUsers() {
      try {
        const response = await this.$http.get('/api/users/page', {
          params: {
            pageNum: 1,
            pageSize: 5
          }
        })
        if (response.data.code === 200) {
          this.recentUsers = response.data.data.list
        }
      } catch (error) {
        this.$message.error('加载最近用户失败')
      }
    },
    initCharts() {
      this.initStatusChart()
      this.initGenderChart()
    },
    initStatusChart() {
      const chart = echarts.init(this.$refs.statusChart)
      const option = {
        tooltip: {
          trigger: 'item'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        series: [
          {
            name: '用户状态',
            type: 'pie',
            radius: '50%',
            data: [
              { value: this.stats.activeUsers, name: '启用' },
              { value: this.stats.disabledUsers, name: '禁用' }
            ],
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      }
      chart.setOption(option)
    },
    initGenderChart() {
      const chart = echarts.init(this.$refs.genderChart)
      const option = {
        tooltip: {
          trigger: 'item'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        series: [
          {
            name: '用户性别',
            type: 'pie',
            radius: '50%',
            data: [
              { value: 0, name: '男' },
              { value: 0, name: '女' },
              { value: 0, name: '其他' }
            ],
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      }
      chart.setOption(option)
    },
    formatDate(dateStr) {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      return date.toLocaleString()
    }
  }
}
</script>

<style scoped>
.dashboard {
  padding: 20px;
}

.stats-cards {
  margin-bottom: 20px;
}

.stat-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.stat-content {
  display: flex;
  align-items: center;
  padding: 10px;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  font-size: 24px;
  color: white;
}

.user-icon {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.active-icon {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.disabled-icon {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.new-icon {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.stat-info {
  flex: 1;
}

.stat-number {
  font-size: 28px;
  font-weight: bold;
  color: #333;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #666;
}

.charts-row {
  margin-bottom: 20px;
}

.recent-users {
  margin-top: 20px;
}
</style>
