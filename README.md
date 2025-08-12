# Tarefas – Java 17 + MongoDB (Consola)

App de consola para gestionar tareas (CRUD) usando **MongoDB** y el driver oficial **mongodb-driver-sync**.

## Requisitos
- Java 17
- Maven 3.9+
- Un MongoDB en `mongodb://localhost:27017` (o cambie `src/main/resources/application.properties`)
  - **Opciones**: MongoDB local, Docker Desktop, o MongoDB Atlas (URI SRV).

## Configuración (application.properties)
```properties
mongo.uri=mongodb://localhost:27017
mongo.db=tarefas_db
mongo.collection=tarefas
```

> Para Atlas, use algo como: `mongo.uri=mongodb+srv://usuario:clave@cluster/`

## Ejecutar
```bash
mvn -q clean compile exec:java
```
Menú interactivo:
```
1) Listar tareas
2) Añadir tarea
3) Marcar como concluida
4) Eliminar por ID
5) Limpiar todas
0) Salir
```

## Estructura
- `App.java` — menú y flujo de la consola
- `db/Mongo.java` — lectura de configuración y conexión
- `repo/TarefaRepository.java` — operaciones CRUD
- `application.properties` — configuración
