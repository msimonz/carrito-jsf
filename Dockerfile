# ============================
# STAGE 1 - Construcción con Maven
# ============================
FROM maven:3.9.9-eclipse-temurin-21 AS build

# Copiar pom.xml y dependencias primero (para usar cache)
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiar el código fuente
COPY src ./src

# Compilar y generar el WAR
RUN mvn clean package -DskipTests

# ============================
# STAGE 2 - Despliegue con Tomcat
# ============================
FROM tomcat:9.0-jdk21-temurin

# Limpiar las apps por defecto
RUN rm -rf /usr/local/tomcat/webapps/*

# Copiar el WAR generado desde la fase anterior
COPY --from=build /app/target/carrito-jsf.war /usr/local/tomcat/webapps/ROOT.war

# Exponer el puerto del servidor
EXPOSE 8080

# Iniciar Tomcat
CMD ["catalina.sh", "run"]
