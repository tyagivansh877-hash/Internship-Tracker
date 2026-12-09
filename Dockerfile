# Production image: same-origin React UI and Spring Boot API
FROM node:22-alpine AS ui
WORKDIR /frontend
COPY frontend/package.json frontend/tsconfig.json frontend/index.html ./
COPY frontend/src ./src
RUN npm install --no-audit && npm run build

FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /backend
COPY backend/pom.xml ./
COPY backend/src ./src
COPY --from=ui /frontend/dist ./src/main/resources/static
RUN mvn -B -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /backend/target/interntrack-1.0.0.jar /app/app.jar
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=60 -XX:+UseSerialGC"
EXPOSE 8080
USER 10001
ENTRYPOINT ["java","-jar","/app/app.jar"]
