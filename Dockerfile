# Tomcat 10.1+ is required for Jakarta Servlet 6.0
FROM tomcat:10.1-jdk17
RUN rm -rf /usr/local/tomcat/webapps/*
COPY build/libs/calculator.war /usr/local/tomcat/webapps/calculator.war

EXPOSE 8080
CMD ["catalina.sh", "run"]
