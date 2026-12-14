FROM openjdk:21-jdk-slim
EXPOSE 8080
ADD target/cicd-workflow.jar cicd-workflow.jar
ENTRYPOINT ["java", "-jar", "/cicd-workflow.jar"]
