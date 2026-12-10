# Configuración y ejecución de SyncList

Para ejecutar SyncList y probar la comunicación entre la aplicación Android y el backend Spring Boot, es necesario configurar la base de datos, iniciar el servidor y establecer la dirección IP del ordenador donde se ejecuta el backend.

## 1. Configuración de la base de datos

El backend utiliza PostgreSQL como sistema gestor de bases de datos. La configuración se encuentra en el archivo `application.properties`:

```properties
spring.application.name=backend
server.port=8080

spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5434/synclist_db}
spring.datasource.username=${DB_USER:postgres}
spring.datasource.password=${DB_PASSWORD:}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Las propiedades de conexión utilizan variables de entorno con valores por defecto. Si no se definen dichas variables, Spring Boot utilizará los siguientes valores:

| Propiedad | Valor por defecto |
|---|---|
| DB_URL | jdbc:postgresql://localhost:5434/synclist_db |
| DB_USER | postgres |
| DB_PASSWORD | Vacío |

Antes de ejecutar el backend, es necesario:
1. Tener PostgreSQL instalado y en ejecución.
2. Crear una base de datos llamada `synclist_db`.
3. Comprobar que el puerto, el usuario y la contraseña coinciden con la configuración del equipo.

Si la configuración local es diferente, se pueden modificar los valores por defecto en `application.properties` o definir las variables de entorno `DB_URL`, `DB_USER` y `DB_PASSWORD`.


## 2. Iniciar el backend (Spring Boot)

1. Abrir el proyecto backend en IntelliJ IDEA.
2. Comprobar que la conexión con PostgreSQL está correctamente configurada.
3. Ejecutar la clase principal de Spring Boot.
4. Verificar que el servidor se ha iniciado correctamente en el puerto `8080`.

El backend estará disponible en: `http://localhost:8080`


## 3. Configurar la dirección IP en Android Studio

La aplicación Android necesita conocer la dirección IP del ordenador donde se está ejecutando el backend para poder comunicarse con él, por lo que es necesario modificar el archivo `ApiConfig.java`.

**Ruta:** `app/src/main/java/com/example/synclist/network/ApiConfig.java`

```java
public class ApiConfig {
    public static final String BASE_URL = "http://[IPv4_DEL_PC]:8080/";
}
```

Se debe sustituir `[IPv4_DEL_PC]` por la dirección IPv4 del ordenador donde se ejecuta Spring Boot.


## 4. Comprobar la conexión

Para que la comunicación entre Android y Spring Boot funcione correctamente:
- El backend debe estar ejecutándose.
- El emulador Android debe poder comunicarse con el ordenador donde se ejecuta Spring Boot.
- Si se utiliza la conexión Wi-Fi, ambos dispositivos deben estar conectados a una red que permita dicha comunicación.
- El firewall de Windows debe permitir las conexiones entrantes al puerto `8080`, si las bloquea.


## 5. Ejecutar la aplicación Android
1. Abrir el proyecto Android en Android Studio.
2. Comprobar que `ApiConfig.java` contiene la dirección IP correcta.
3. Iniciar un emulador Android.
4. Ejecutar la aplicación SyncList.

Una vez iniciados ambos proyectos, se podrán probar las funcionalidades de registro e inicio de sesión que se comunican con el backend mediante peticiones HTTP.
