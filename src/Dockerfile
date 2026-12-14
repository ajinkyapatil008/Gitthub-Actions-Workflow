FROM eclipse-temurin:21-jdk

EXPOSE 8080

ADD target/cicd-workflow.jar cicd-workflow.jar

ENTRYPOINT ["java", "-jar", "/cicd-workflow.jar"]
