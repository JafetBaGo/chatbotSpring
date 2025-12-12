# Georgie Chat (Spring Boot)

Backend de chat simple con endpoints REST y una UI estática para prueba rápida.

## Requisitos
- Java 17+
- Maven 3.9+

## Ejecutar
```bash
mvn spring-boot:run
```

La aplicación levanta en `http://localhost:8080`.

- UI de prueba: `http://localhost:8080/`
- Endpoint GET: `GET /api/chat/respuesta?pregunta=Hola`
- Endpoint POST: `POST /api/chat/message` body:
```json
{ "pregunta": "Hola" }
```

## Notas
- `CorsConfig` permite CORS para `/api/**` por defecto (útil si usarás un front aparte).
- Lógica actual: un mapa estático de preguntas/respuestas con normalización y tolerancia a acentos.
- Si quieres mover la lógica a un `@Service` o persistir conversaciones, lo añadimos fácilmente.
