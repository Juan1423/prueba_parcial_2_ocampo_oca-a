# Etapa de construcción
FROM eclipse-temurin:17-jdk-jammy as builder

WORKDIR /app

# Copiar el archivo pom.xml y descargar las dependencias para aprovechar el cache de Maven
COPY pom.xml ./
RUN mvn dependency:go-offline

# Copiar el código fuente de la aplicación
COPY src ./src

# Construir la aplicación
RUN mvn clean install -DskipTests

# Etapa de ejecución
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# Copiar el JAR construido desde la etapa de construcción
COPY --from=builder /app/target/*.jar app.jar

# Exponer el puerto en el que la aplicación Spring Boot se ejecutará
EXPOSE 8080

# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]
