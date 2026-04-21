# 🍬 Locuras Dulces – Backend

API REST desarrollada con Spring Boot para el sistema e-commerce **Locuras Dulces**.

Este proyecto corresponde al backend de la aplicación, encargado de la lógica de negocio, persistencia de datos y exposición de endpoints consumidos por el frontend desarrollado en React.

---

## 🚀 Descripción

Locuras Dulces es una tienda virtual de productos de confitería que permite gestionar:

- Usuarios (registro y autenticación)
- Catálogo de productos
- Pedidos
- Mensajes de contacto
- Funcionalidades administrativas

El backend expone una API REST robusta y documentada para la interacción completa del sistema.

---

## 🏗️ Arquitectura

El sistema sigue una arquitectura en capas:

- **Controller** → Manejo de endpoints REST  
- **Service** → Lógica de negocio  
- **Repository** → Acceso a datos (JPA / Hibernate)  
- **Model / Entity** → Representación de datos  

Comunicación mediante HTTP (JSON).

---

## 🛠️ Tecnologías utilizadas

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Base de datos SQL (MySQL / PostgreSQL)
- Maven
- Swagger (documentación de API)
- Mockito (testing)
- Postman (pruebas de endpoints)

---

## ⚙️ Funcionalidades principales

- CRUD de productos  
- Gestión de usuarios  
- Creación y consulta de pedidos  
- Manejo de base de datos relacional  
- Exposición de endpoints REST documentados  

---

## 🧪 Testing

El proyecto incluye pruebas unitarias utilizando **Mockito**, lo que permite validar la lógica de negocio de manera aislada.

---

## 📄 Documentación API

La API está documentada utilizando **Swagger**, lo que permite explorar y probar los endpoints de forma interactiva.

Una vez ejecutado el proyecto, puedes acceder a la documentación en:

```
http://localhost:8080/swagger-ui.html
```

*(La ruta puede variar dependiendo de la configuración)*

---

## ▶️ Ejecución del proyecto

1️⃣ Clonar el repositorio:

```bash
git clone https://github.com/vicequiroz/locuras-dulces-backend.git
```

2️⃣ Configurar la base de datos en `application.properties`

3️⃣ Ejecutar el proyecto:

```bash
mvn spring-boot:run
```

El backend se ejecutará en:
```
http://localhost:8080
```

---

## 🔗 Integración con Frontend

Este backend está diseñado para integrarse con el frontend desarrollado en React:

https://github.com/vicequiroz/locuras-dulces-frontend

---

## 🧠 Aprendizajes clave

- Diseño y desarrollo de APIs REST  
- Estructuración de aplicaciones backend en capas  
- Integración con base de datos relacional  
- Implementación de testing con Mockito  
- Documentación de APIs con Swagger  
- Buenas prácticas en desarrollo backend  

---

## 📈 Estado del proyecto

🔄 Proyecto en mejora continua como portafolio profesional.

### Próximas mejoras:
- Implementación de autenticación con JWT  
- Validación avanzada de datos  
- Manejo global de errores  
- Deploy en la nube (AWS / Render / Railway)  

---

## 📌 Ejemplos de endpoints

- GET /api/productos  
- POST /api/usuarios  
- GET /api/pedidos  

---

## 👨‍💻 Autor

Vicente Quiroz  
Ingeniero en transición a desarrollo de software y análisis de datos  

Proyecto iniciado como trabajo académico y actualmente evolucionado como proyecto de portafolio profesional.
