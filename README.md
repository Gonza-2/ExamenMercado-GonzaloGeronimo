🧬 Mutant Detector API

Examen Técnico de MercadoLibre - Backend Developer

![Java 17](https://img.shields.io/badge/Java-17-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.0-brightgreen?style=flat-square)
![Coverage](https://img.shields.io/badge/Coverage-84%25-brightgreen?style=flat-square)
![Docker](https://img.shields.io/badge/Docker-Ready-blue?style=flat-square)





📋 Descripción del Proyecto

Magneto quiere reclutar la mayor cantidad de mutantes para luchar contra los X-Men.
Este proyecto es una API REST que detecta si un humano es mutante basándose en su secuencia de ADN.

El sistema recibe una matriz de secuencia de ADN (String[]) y determina si es mutante buscando secuencias de cuatro letras iguales en forma:

Horizontal

Vertical

Oblicua

🚀 Características Implementadas (Nivel 3 Experto)

✅ Algoritmo Optimizado: Detección eficiente con Early Termination y complejidad O(N).

✅ Base de Datos H2: Persistencia de ADNs ya verificados.

✅ Deduplicación: Hash SHA-256 para evitar re-procesar.

✅ Testing: Cobertura > 80% (Unitarios + Integración).

✅ Swagger UI para documentación interactiva.

✅ Bonus:

Endpoint /health para monitoreo

Endpoint DELETE /mutant/{hash} para mantenimiento

✅ Dockerfile Multi-Stage listo para producción.

🛠️ Tecnologías

Java 17

Spring Boot 3.2.0

H2 Database

JUnit 5 / Mockito / JaCoCo

OpenAPI - Swagger UI

Lombok

Docker

⚙️ Instalación y Ejecución
Prerrequisitos

Java 17

Gradle o el wrapper incluido (./gradlew)

▶️ Ejecutar Localmente
# Linux/Mac
./gradlew bootRun

# Windows
gradlew.bat bootRun


La aplicación iniciará en:
👉 http://localhost:8080

🧪 Ejecutar Tests y Ver Cobertura
# Linux/Mac
./gradlew test

# Windows
gradlew.bat test


El reporte HTML estará disponible en:

build/reports/jacoco/test/html/index.html

📘 Documentación de la API (Endpoints)

La documentación completa y navegable está en Swagger UI:

👉 http://localhost:8080/swagger-ui.html

🔎 Resumen de Servicios
Método	URL	Descripción
POST	/mutant	Envía un ADN para verificación. Retorna 200 OK si es mutante, 403 Forbidden si no.
GET	/stats	Devuelve un JSON con estadísticas globales.
GET	/health	Verifica el estado general de la API.
DELETE	/mutant/{hash}	Elimina un ADN desde la base usando su hash (Bonus).
📥 Ejemplo de JSON (POST /mutant)
{
"dna": [
"ATGCGA",
"CAGTGC",
"TTATGT",
"AGAAGG",
"CCCCTA",
"TCACTG"
]
}

🐳 Docker (Opcional)

El proyecto incluye un Dockerfile optimizado (Multi-Stage).

Construir la imagen
docker build -t mutant-detector .

Ejecutar el contenedor
docker run -p 8080:8080 mutant-detector

🎯 Notas Finales

Este proyecto cumple con todos los requisitos del desafío técnico de MercadoLibre, incluyendo optimización, testing robusto, documentación, deduplicación, persistencia y despliegue con Docker.