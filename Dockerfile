# Etapa 1: Compilar el proyecto con Maven
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests -B

# Etapa 2: Ejecutar en Apache Tomcat 10.1 (Jakarta EE 10)
FROM tomcat:10.1-jdk25-temurin

# Eliminar apps por defecto y permitir puerto dinámico de Render ($PORT)
RUN rm -rf /usr/local/tomcat/webapps/* \
    && sed -i 's/port="8080"/port="${port.http}"/' /usr/local/tomcat/conf/server.xml

COPY --from=build /app/target/PersonalPage-1.0-SNAPSHOT.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080

CMD ["sh", "-c", "CATALINA_OPTS=\"-Dport.http=${PORT:-8080}\" catalina.sh run"]
