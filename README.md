# 📝 TinkTask Manager

Aplicación web para gestión de tareas (Todo List) construida con **Spring Boot** en el backend y **HTML, CSS y JavaScript** puro en el frontend.

## 🎯 Características

- ✅ Crear nuevas tareas
- ✅ Marcar tareas como completadas/pendientes
- ✅ Eliminar tareas
- ✅ Ver estadísticas en tiempo real (total, pendientes, completadas)
- ✅ Interfaz moderna y responsiva
- ✅ Sin frameworks complicados en el frontend

## 🛠️ Tecnologías utilizadas

### Backend
- **Spring Boot 3.5.6**
- **Spring Data JPA**
- **H2 Database** (base de datos en memoria)
- **Java 21**

### Frontend
- **HTML5**
- **CSS3** (con diseño responsive)
- **JavaScript** (Vanilla JS, sin frameworks)

## 📁 Estructura del proyecto

```
TinkTask/
├── src/
│   └── main/
│       ├── java/com/crudactivity/tinytask/
│       │   ├── TinytaskApplication.java
│       │   ├── config/
│       │   │   └── WebConfig.java          # Configuración CORS
│       │   ├── controller/
│       │   │   └── TaskController.java     # Endpoints REST API
│       │   ├── model/
│       │   │   └── Task.java               # Entidad Task
│       │   ├── repository/
│       │   │   └── TaskRepository.java     # Acceso a datos
│       │   └── service/
│       │       └── TaskService.java        # Lógica de negocio
│       └── resources/
│           ├── application.properties
│           └── static/                      # Frontend estático
│               ├── index.html              # Estructura HTML
│               ├── style.css               # Estilos CSS
│               └── script.js               # Lógica JavaScript
├── pom.xml
└── README.md
```

## 🚀 Instalación y ejecución

### Prerrequisitos

- **Java 21** o superior
- **Maven** (incluido con el wrapper `mvnw`)

### Pasos para ejecutar

1. **Clona el repositorio** (o descarga el proyecto)
   ```bash
   git clone <url-del-repositorio>
   cd TinkTask
   ```

2. **Ejecuta la aplicación**

   En Linux/Mac:
   ```bash
   ./mvnw spring-boot:run
   ```

   En Windows:
   ```bash
   mvnw.cmd spring-boot:run
   ```

3. **Abre tu navegador**

   Ve a: `http://localhost:8080`

¡Y listo! La aplicación debería estar funcionando. 🎉

## 📡 API Endpoints

La API REST está disponible en `/api/tasks`:

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/api/tasks` | Obtener todas las tareas |
| `GET` | `/api/tasks/{id}` | Obtener una tarea por ID |
| `POST` | `/api/tasks` | Crear una nueva tarea |
| `PUT` | `/api/tasks/{id}/toggle` | Alternar estado de una tarea |
| `DELETE` | `/api/tasks/{id}` | Eliminar una tarea |

### Ejemplo de petición POST

```json
{
  "title": "Aprender Spring Boot",
  "done": false
}
```

### Ejemplo de respuesta

```json
{
  "id": 1,
  "title": "Aprender Spring Boot",
  "done": false
}
```

## 🎨 Capturas de pantalla

La interfaz incluye:

- **Header**: Título y estadísticas de tareas
- **Formulario**: Para agregar nuevas tareas
- **Lista de tareas**: Con opciones para completar/eliminar
- **Diseño responsive**: Se adapta a móviles y tablets

## ⚙️ Configuración

### Base de datos

El proyecto usa **H2 Database** en memoria. Los datos se pierden al reiniciar la aplicación.

Si quieres persistir los datos, puedes cambiar a una base de datos real editando `application.properties`.

### Puerto del servidor

Por defecto, la aplicación corre en el puerto **8080**.

Para cambiarlo, edita `src/main/resources/application.properties`:

```properties
server.port=3000
```

También deberás actualizar la URL en `script.js`:
```javascript
const API_BASE_URL = 'http://localhost:3000/api/tasks';
```

### CORS

La configuración CORS está en `WebConfig.java` y permite que el frontend se comunique con el backend.

Por defecto, permite conexiones desde cualquier origen (`*`). En producción, deberías especificar los orígenes permitidos:

```java
.allowedOrigins("http://localhost:8080", "https://tu-dominio.com")
```

## 🧪 Testing

El proyecto incluye tests unitarios. Para ejecutarlos:

```bash
./mvnw test
```

## 🔧 Solución de problemas

### El frontend no carga

1. Verifica que los archivos estén en `src/main/resources/static/`
2. Reinicia la aplicación
3. Limpia la caché del navegador (Ctrl + F5)

### Error de CORS

Si ves errores de CORS en la consola del navegador:

1. Verifica que `WebConfig.java` exista en el paquete `config`
2. Reinicia la aplicación

### La aplicación no inicia

1. Verifica que tienes Java 21 instalado: `java -version`
2. Verifica que el puerto 8080 no esté ocupado
3. Revisa los logs en la consola

## 📚 Aprendizajes del proyecto

Este proyecto es ideal para aprender:

- ✅ Arquitectura REST con Spring Boot
- ✅ Operaciones CRUD completas
- ✅ Integración frontend-backend
- ✅ Configuración de CORS
- ✅ Manejo de peticiones HTTP con Fetch API
- ✅ Manipulación del DOM con JavaScript vanilla

## 🚀 Mejoras futuras

Posibles mejoras que podrías implementar:

- [ ] Agregar filtros (todas/completadas/pendientes)
- [ ] Implementar búsqueda de tareas
- [ ] Agregar fechas de vencimiento
- [ ] Implementar categorías o etiquetas
- [ ] Persistencia en base de datos real (MySQL, PostgreSQL)
- [ ] Autenticación de usuarios
- [ ] Modo oscuro
- [ ] Drag & drop para reordenar tareas

## 👨‍💻 Autor

Proyecto desarrollado como parte de un ejercicio de aprendizaje de Spring Boot y desarrollo web.

## 📄 Licencia

Este proyecto es de código abierto y está disponible para uso educativo.

---

**¡Gracias por usar TinkTask Manager!** 🎉

Si tienes preguntas o sugerencias, no dudes en abrir un issue o contribuir al proyecto.