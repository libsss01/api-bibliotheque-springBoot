FROM maven:3-eclipse-temurin-17 AS builder

WORKDIR /home/app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src/ src/

RUN mvn clean package -DskipTests


FROM eclipse-temurin:17-jre AS runtime

WORKDIR /home/app

COPY --from=builder /home/app/target/api-0.0.1-SNAPSHOT.jar  /home/app/app.jar

CMD ["java", "-jar", "app.jar"]

