FROM eclipse-temurin:17
Copy target/jenkins.jar jenkins.jar
CMD ["java","-jar","jenkins.jar"]