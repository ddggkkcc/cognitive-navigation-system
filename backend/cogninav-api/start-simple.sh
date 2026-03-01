#!/bin/bash
echo "🚀 启动认知导航系统测试应用..."

# 设置环境变量
export SPRING_PROFILES_ACTIVE=simple
export SERVER_PORT=8081

# 编译应用
echo "📦 编译应用..."
./mvnw clean package -DskipTests

# 启动应用
echo "🚀 启动应用..."
java -jar target/cogninav-api-0.0.1-SNAPSHOT.jar \
  --spring.profiles.active=simple \
  --server.port=8081 \
  --spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration,org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration,org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration \
  --spring.security.enabled=false