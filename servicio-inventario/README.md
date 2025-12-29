# 🏪 Servicio de Inventario - Guía Rápida

# Clonar repositorio 

https://github.com/romerorafael-8/proyectoFinal


## 🐳 Construir e Ejecutar (3 Pasos)

```bash
# 1. Construir imagen
docker build -t servicio-inventario:1.0 .


# 2. Verificar que se haya construido la imagen
docker images

# 3. Ejecutar con persistencia
docker run -p 8080:8080 servicio-inventario:1.0



## 🧪 Ejemplos de Uso

```bash
# GET - Listar productos
curl --location --request GET 'http://localhost:8080/api/products' \
--header 'Content-Type: application/json' \

# POST - Crear producto
curl --location 'http://localhost:8080/api/products' \
--header 'Content-Type: application/json' \
--data '{"nombre":"Laptop Pro","precio":1299.99,"cantidad":3}'

# GET - Obtener producto específico
curl --location 'http://localhost:8080/api/products/1' \
--header 'Content-Type: application/json'

# PUT - Actualizar producto
curl --location --request PUT 'http://localhost:8080/api/products/1' \
--header 'Content-Type: application/json' \
-d '{"nombre":"Laptop HP I7","precio":1239.99,"cantidad":7}'

# DELETE - Eliminar producto
curl --location --request DELETE 'http://localhost:8080/api/products/1' \
--header 'Content-Type: application/json' \

```

## 🛑 Parar y Limpiar

```bash
docker stop inventory-service
docker rm inventory-service
docker volume rm inventory-data  # ⚠️ Borra datos
```

---
**Status:** ✅ Listo para Producción | **Java:** 21 | **Framework:** Spring Boot 3.3.2