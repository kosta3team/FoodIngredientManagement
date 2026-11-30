# 1단계: Maven으로 Spring Boot 애플리케이션 빌드
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

# 프로젝트 전체 복사
COPY . .

# 테스트 실행은 배포 전에 별도로 진행한다고 가정하고 패키징
RUN mvn -B clean package -DskipTests

# 실행 가능한 JAR 파일을 app.jar로 복사
RUN set -eux; \
    JAR="$(find target -maxdepth 1 -type f -name '*.jar' ! -name '*.original' | head -n 1)"; \
    test -n "$JAR"; \
    cp "$JAR" /app/app.jar


# 2단계: 실제 실행 환경
FROM eclipse-temurin:21-jre

WORKDIR /app

# 빌드 단계에서 생성한 JAR 복사
COPY --from=build /app/app.jar app.jar

# Spring Boot 서버 포트
EXPOSE 8881

# 애플리케이션 실행
ENTRYPOINT ["java", "-jar", "app.jar"]
