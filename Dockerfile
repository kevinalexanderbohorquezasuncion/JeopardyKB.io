FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY src ./src
RUN javac -encoding UTF-8 -d out src/main/java/jeopardy/Main.java
EXPOSE 8080
CMD ["java", "-cp", "out", "jeopardy.Main"]
