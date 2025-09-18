# 贡献指南

感谢您对用户管理系统项目的关注！我们欢迎任何形式的贡献，包括但不限于：

- 🐛 Bug 报告
- ✨ 新功能建议
- 📝 文档改进
- 🔧 代码优化
- 🧪 测试用例

## 如何贡献

### 1. Fork 项目

1. 点击项目页面右上角的 "Fork" 按钮
2. 将项目克隆到本地：
```bash
git clone https://github.com/your-username/user-management-system.git
cd user-management-system
```

### 2. 创建分支

```bash
git checkout -b feature/your-feature-name
# 或者
git checkout -b fix/your-bug-fix
```

### 3. 进行开发

- 编写代码
- 添加测试用例
- 更新文档
- 确保代码质量

### 4. 提交更改

```bash
git add .
git commit -m "feat: 添加新功能描述"
# 或者
git commit -m "fix: 修复bug描述"
```

### 5. 推送并创建 Pull Request

```bash
git push origin feature/your-feature-name
```

然后在 GitHub 上创建 Pull Request。

## 代码规范

### Java 代码规范

- 使用 4 个空格缩进
- 类名使用 PascalCase
- 方法名和变量名使用 camelCase
- 常量使用 UPPER_SNAKE_CASE
- 添加适当的注释和文档

### Vue 代码规范

- 使用 2 个空格缩进
- 组件名使用 PascalCase
- 文件名使用 kebab-case
- 遵循 Vue 官方风格指南

### 提交信息规范

使用 [Conventional Commits](https://www.conventionalcommits.org/) 规范：

- `feat:` 新功能
- `fix:` Bug修复
- `docs:` 文档更新
- `style:` 代码格式调整
- `refactor:` 代码重构
- `test:` 测试相关
- `chore:` 构建过程或辅助工具的变动

## 开发环境设置

### 后端开发

1. 安装 JDK 8+
2. 安装 Maven 3.6+
3. 安装 MySQL 8.0+
4. 导入数据库脚本
5. 修改数据库连接配置
6. 运行 `mvn clean compile`

### 前端开发

1. 安装 Node.js 14+
2. 进入 frontend 目录
3. 运行 `npm install`
4. 运行 `npm run serve`

## 测试要求

- 新功能必须包含单元测试
- 测试覆盖率不低于 80%
- 所有测试必须通过

## 问题报告

在报告问题时，请包含以下信息：

1. 问题描述
2. 重现步骤
3. 预期行为
4. 实际行为
5. 环境信息（操作系统、Java版本、浏览器版本等）
6. 相关截图或日志

## 功能建议

在提出新功能建议时，请包含：

1. 功能描述
2. 使用场景
3. 实现方案（可选）
4. 相关截图或原型（可选）

## 代码审查

所有 Pull Request 都会经过代码审查，审查要点包括：

- 代码质量和可读性
- 测试覆盖率
- 文档完整性
- 性能影响
- 安全性

## 联系方式

如有任何问题，可以通过以下方式联系：

- 创建 Issue
- 发送邮件到项目维护者
- 参与项目讨论

感谢您的贡献！🎉
