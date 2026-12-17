# PersonalPage

Aplicación web para registrar clientes y consultar los usuarios guardados en una base de datos. La interfaz permite capturar nombre, apellido, DNI y teléfono, y ofrece tema claro/oscuro.

## Funcionalidades

- Registro de usuarios.
- Listado de usuarios con ID, nombre completo, DNI y teléfono.
- Cambio entre tema claro y oscuro; la preferencia se guarda en el navegador.

## Tecnologías

- Java 25 (LTS)
- Jakarta EE 10 (Servlets y JSP)
- Jakarta Persistence (JPA) con EclipseLink
- MySQL
- Maven
- Apache Tomcat 10.1

## Requisitos

- JDK 25 o superior.
- Maven 3.9 o superior.
- MySQL disponible localmente.
- Apache Tomcat 10.1 para ejecutar el archivo WAR.

## Configuración de la base de datos

La unidad de persistencia `PersonalPagePU` usa MySQL en `localhost:3306`, con la base `javaweb` y el usuario `root` como valores predeterminados. La conexión puede sobrescribirse mediante las variables de entorno `DB_URL`, `DB_USER`, `DB_PASSWORD`, `DB_DRIVER` y, opcionalmente, `DB_PLATFORM`; `DATABASE_URL` también admite URLs PostgreSQL y URLs JDBC.

1. Crea la base de datos:

   ```sql
   CREATE DATABASE javaweb;
   ```

2. Ajusta la conexión predeterminada en [`persistence.xml`](src/main/resources/META-INF/persistence.xml) o configura las variables de entorno para tu entorno.
3. La configuración actual deja que JPA genere el esquema (`schema-generation.database.action=create`). Revisa este comportamiento antes de usar datos que quieras conservar.

No guardes credenciales reales en el repositorio.

## Ejecución local

Desde la raíz del proyecto, compila el archivo WAR:

```bash
mvn clean package
```

Despliega `target/PersonalPage-1.0-SNAPSHOT.war` en Apache Tomcat 10.1 y luego abre:

```text
http://localhost:8080/PersonalPage-1.0-SNAPSHOT/
```

Si renombras el WAR como `ROOT.war`, la aplicación estará disponible directamente en `http://localhost:8080/`.

## Ejecución con Docker

El repositorio incluye un `Dockerfile` que compila el proyecto y despliega la aplicación en Tomcat:

```bash
docker build -t personalpage .
docker run --name personalpage -p 8080:8080 -e PORT=8080 personalpage
```

Abre `http://localhost:8080/`. La aplicación dentro del contenedor no puede usar `localhost` para llegar a un MySQL instalado en tu máquina: `localhost` apunta al propio contenedor. Configura `DB_URL`, `DB_USER` y `DB_PASSWORD` con una base accesible desde el contenedor (por ejemplo, `host.docker.internal` en Docker Desktop). No guardes contraseñas reales en el repositorio.

## Pruebas y CI/CD

Las pruebas unitarias se ejecutan con:

```bash
mvn test
```

La suite completa incluye pruebas de persistencia con H2 en modo de compatibilidad MySQL y no requiere Docker:

```bash
mvn verify
```

Las pruebas con H2 no sustituyen una validación contra el servidor MySQL de producción. Para probar la aplicación localmente con MySQL y el contenedor incluido, ejecuta las pruebas de navegador con Docker y Node.js:

```bash
docker compose up --build --detach --wait
cd e2e
npm ci
npx playwright install chromium
npm test
cd ..
docker compose down --volumes
```

GitHub Actions ejecuta `mvn verify` y las pruebas E2E en cada pull request y push a `master`. Los pushes que pasan ambas suites publican el WAR como artefacto descargable de la ejecución. Para exigir los checks antes de integrar cambios, configura protección de rama en GitHub. El workflow no despliega a un proveedor de hosting.

## Estructura principal

```text
src/main/java/
  logica/       # Entidad de usuario y lógica de negocio
  persistencia/ # Acceso a datos con JPA
  servlets/     # Controlador HTTP de usuarios
src/main/resources/META-INF/
  persistence.xml
src/main/webapp/
  index.jsp
  mostrarUsuarios.jsp
  css/
  js/
```
