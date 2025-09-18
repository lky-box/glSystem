# 多阶段构建 - 后端
FROM maven:3.8.4-openjdk-8-slim AS backend-builder

WORKDIR /app
COPY pom.xml .
COPY src ./src

# 下载依赖并构建
RUN mvn clean package -DskipTests

# 多阶段构建 - 前端
FROM node:14-alpine AS frontend-builder

WORKDIR /app/frontend
COPY frontend/package*.json ./
RUN npm install

COPY frontend/ .
RUN npm run build

# 最终镜像
FROM tomcat:9.0-jdk8-openjdk-slim

# 安装MySQL客户端（可选）
RUN apt-get update && apt-get install -y mysql-client && rm -rf /var/lib/apt/lists/*

# 复制后端war包
COPY --from=backend-builder /app/target/*.war /usr/local/tomcat/webapps/ROOT.war

# 复制前端构建文件
COPY --from=frontend-builder /app/frontend/dist /usr/local/tomcat/webapps/ROOT

# 复制数据库初始化脚本
COPY database/schema.sql /docker-entrypoint-initdb.d/

# 设置环境变量
ENV MYSQL_HOST=mysql
ENV MYSQL_PORT=3306
ENV MYSQL_DATABASE=user_management
ENV MYSQL_USER=root
ENV MYSQL_PASSWORD=123456

# 暴露端口
EXPOSE 8080

# 启动脚本
COPY docker-entrypoint.sh /usr/local/bin/
RUN chmod +x /usr/local/bin/docker-entrypoint.sh

ENTRYPOINT ["docker-entrypoint.sh"]
CMD ["catalina.sh", "run"]
