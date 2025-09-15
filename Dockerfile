FROM openjdk:24-jdk
WORKDIR /opt
COPY target/*.jar /opt/app.jar
#ENTRYPOINT exec java $JAVA_OPTS -jar app.jar -- gives the below warning:
#JSONArgsRecommended: JSON arguments recommended for ENTRYPOINT to prevent unintended behavior related to OS signals (line 4)
ENTRYPOINT ["java", "-jar", "app.jar"]