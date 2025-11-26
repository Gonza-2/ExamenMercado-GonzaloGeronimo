# ========================================
# ETAPA 1: BUILD (Compilación)
# ========================================
# Usamos una imagen oficial de Java 17 (JDK) para compilar
FROM eclipse-temurin:17-jdk-alpine as build

WORKDIR /app

# Copiar todo el código
COPY . .

# Dar permisos al wrapper
RUN chmod +x ./gradlew

# Compilar omitiendo los tests para agilizar el deploy
RUN ./gradlew bootJar --no-daemon -x test

# ========================================
# ETAPA 2: RUNTIME (Ejecución)
# ========================================
# Usamos una imagen oficial de Java 17 (JRE) liviana para correr la app
# ESTA ES LA LÍNEA QUE CORRIGE TU ERROR
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Exponer puerto 8080
EXPOSE 8080

# Copiar el JAR generado en la etapa anterior
# El comodín *.jar asegura que funcione sin importar el nombre del archivo
COPY --from=build /app/build/libs/*.jar app.jar

# Comando de arranque
ENTRYPOINT ["java", "-jar", "app.jar"]