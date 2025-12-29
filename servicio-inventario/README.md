# 🏪 Servicio de Inventario - Guía Rápida

## 🐳 Construir e Ejecutar (3 Pasos)

```bash
# 1. Construir imagen
docker build -t servicio-inventario:1.0 .

# 2. Ejecutar con persistencia
docker run -p 8080:8080 servicio-inventario:1.0



## 🧪 Ejemplos de Uso

```bash
# GET - Listar productos
curl http://localhost:8080/api/productos

# POST - Crear producto
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Laptop","precio":999.99,"cantidad":5}'

# GET - Obtener producto específico
curl http://localhost:8080/api/productos/1

# PUT - Actualizar producto
curl -X PUT http://localhost:8080/api/productos/1 \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Laptop Pro","precio":1299.99,"cantidad":3}'

# DELETE - Eliminar producto
curl -X DELETE http://localhost:8080/api/productos/1
```

## 🛑 Parar y Limpiar

```bash
docker stop inventory-service
docker rm inventory-service
docker volume rm inventory-data  # ⚠️ Borra datos
```

---
**Status:** ✅ Listo para Producción | **Java:** 21 | **Framework:** Spring Boot 3.3.2