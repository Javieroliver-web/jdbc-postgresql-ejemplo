Proyecto de ejemplo: JPA (Jakarta) + Hibernate + PostgreSQL

Estado del proyecto:
- Código fuente organizado en la estructura Maven estándar:
	- `src/main/java/edu/jdbc/*.java`
	- `src/main/resources/META-INF/persistence.xml`

Requisitos (para ejecutar):
- Java JDK 17+
- Maven (recomendado) o, si no, un conjunto manual de JARs en `lib/` (más complejo)
- PostgreSQL (puedes levantarlo con Docker Compose incluido)

Instrucciones rápidas con Maven:
1. Asegúrate de que `persistence.xml` contiene las credenciales correctas para la BD (archivo en `src/main/resources/META-INF/persistence.xml`).
2. Desde la raíz del proyecto, compilar y ejecutar con Maven:

```powershell
mvn clean compile exec:java
```


Alternativa sin Maven (usa solo el driver en `lib/`):

1. Asegúrate de tener `lib/postgresql-42.7.8.jar` (ya está incluido en el repo).
2. Levanta PostgreSQL (por ejemplo con Docker Compose):

```powershell
docker-compose up -d
```

3. Ejecuta el script PowerShell que compila con `javac` y ejecuta con `java` (usa el driver en `lib/`):

```powershell
.\run.ps1
```

Este script compilará las clases en `src/main/java` y ejecutará `edu.jdbc.Inicio`. Si prefieres que yo cree un script que descargue automáticamente otras dependencias (sin Maven), dímelo.

Variables de entorno
--------------------
La aplicación lee tres variables de entorno opcionales:

- `DB_URL` (por defecto: `jdbc:postgresql://localhost:5432/mydb`)
- `DB_USER` (por defecto: `myuser`)
- `DB_PASS` (por defecto: `mypass`)

Ejemplo en PowerShell para ejecutar con credenciales personalizadas:

```powershell
$env:DB_URL = 'jdbc:postgresql://localhost:5432/mydb'
$env:DB_USER = 'myuser'
$env:DB_PASS = 'mypass'
.\run.ps1
```


Archivos importantes:
- `src/main/java/edu/jdbc/Persona.java` — entidad JPA
- `src/main/java/edu/jdbc/PersonaDAO.java` — DAO con operaciones CRUD (JPQL)
- `src/main/java/edu/jdbc/Inicio.java` — clase principal que demuestra CRUD
- `src/main/resources/META-INF/persistence.xml` — configuración de la unidad de persistencia
- `pom.xml` — dependencias y plugin para ejecución con Maven

