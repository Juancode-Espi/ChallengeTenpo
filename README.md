# Challenge Tenpo Backend

API REST para:
- Calcular `(num1 + num2)` aplicando un **porcentaje dinámico** obtenido de un servicio externo (mock).
- Cachear el porcentaje por **30 minutos** con **fallback** al último valor cacheado si el servicio externo falla.
- Registrar **asíncronamente** el historial de llamadas en **PostgreSQL**.
- Exponer documentación **OpenAPI/Swagger**.

---

## Requisitos

### Opción A: Ejecutar local (sin Docker para la API)
- Java 21
- Docker + Docker Compose (para PostgreSQL)
- Gradle Wrapper incluido (`./gradlew`)

### Opción B: Ejecutar todo con Docker
- Docker + Docker Compose

`docker compose up --build`

---

## Configuración de base de datos

El proyecto está configurado para usar PostgreSQL.

- **Local** (API en tu máquina): `jdbc:postgresql://localhost:5432/challenge`
- **Docker** (API en contenedor): `jdbc:postgresql://postgres:5432/challenge` (hostname por servicio)

---

## Ejecución 1: Local (API con Gradle + DB con Docker)

### 1) Levantar PostgreSQL
```bash
docker compose up -d postgres
