# ========================================
# ETAPA 1: BUILD (Compilación)
# ========================================
FROM alpine:latest as build

# Instalar Java 17
RUN apk update
RUN apk add openjdk17

# Establecer directorio de trabajo para mantener orden
WORKDIR /app

# Copiar todo el código
COPY . .

# Dar permisos al wrapper
RUN chmod +x ./gradlew

# Compilar omitiendo los tests (para que el deploy sea más rápido y seguro en la nube)
RUN ./gradlew bootJar --no-daemon -x test

# ========================================
# ETAPA 2: RUNTIME (Ejecución)
# ========================================
FROM openjdk:17-alpine

WORKDIR /app

# Exponer puerto (Documentación)
EXPOSE 8080

# --- CORRECCIÓN CLAVE AQUÍ ---
# Usamos *.jar para que copie cualquier JAR que se haya generado,
# sin importar si se llama Mutantes, ExamenMercado o lo que sea.
COPY --from=build /app/build/libs/*.jar app.jar

# Ejecutar
ENTRYPOINT ["java", "-jar", "app.jar"]