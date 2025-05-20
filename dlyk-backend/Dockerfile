FROM  openjdk:17-alpine

# 创建工作目录
WORKDIR /app

# 将本地的 JAR 文件和配置文件复制到容器
COPY dlyk-backend-0.0.1-SNAPSHOT.jar app.jar

# 设置 JVM 参数（按需调整）
ENV JAVA_OPTS="-Xms512m -Xmx1024m -Dspring.profiles.active=prod"

# 暴露端口（与你的 server.port 一致）
EXPOSE 8090

# 启动命令
ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -jar /app/app.jar"]