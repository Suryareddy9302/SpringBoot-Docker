from openjdk:22-jdk
add target/student-app.jar student-app.jar
entrypoint ["java", "-jar", "/student-app.jar"]