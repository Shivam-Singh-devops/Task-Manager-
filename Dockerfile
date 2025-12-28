FROM openjdk:26-trixie
ADD /target/Todo-app.jar Todo-app.jar
ENTRYPOINT ["java","-jar","/Todo-app.jar"]