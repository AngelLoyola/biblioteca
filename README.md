# 📚 Proyecto Biblioteca — Spring Boot (Java 21)

Aplicación REST API para la gestión de una biblioteca digital: permite registrar libros, realizar reservas, convertirlas en préstamos y registrar devoluciones.  
Desarrollado como práctica académica con **Spring Boot**, **JPA/Hibernate** y **MySQL**.

---

## 🚀 Tecnologías utilizadas

- ☕ **Java 21**
- 🌱 **Spring Boot 3.3**
- 🧩 **Spring Data JPA / Hibernate**
- 🐬 **MySQL**
- 🔗 **Lombok**
- 📬 **Postman** (para pruebas de endpoints)
- 🧠 **Maven**

---

## ⚙️ Configuración del proyecto

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/Angelloyola/biblioteca.git
   cd biblioteca
   ```

2. Crear un archivo `application.properties` dentro de `src/main/resources/` con tus credenciales locales:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=tu_password

   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   spring.jpa.properties.hibernate.format_sql=true

   server.port=8080
   ```

3. Ejecutar el proyecto:
    - Desde IntelliJ → ▶️ `BibliotecaApplication`
    - O con Maven:
      ```bash
      mvn spring-boot:run
      ```

4. Acceder desde navegador o Postman:
   ```
   http://localhost:8080/libros
   ```

---

## 🧭 Endpoints principales

| Método | Endpoint | Descripción |
|:-------|:----------|:------------|
| `GET` | `/libros` | Obtiene la lista de libros |
| `POST` | `/reservas` | Crea una nueva reserva |
| `POST` | `/prestamos/convertir` | Convierte una reserva en préstamo |
| `POST` | `/prestamos/devolver` | Registra la devolución de un préstamo |

---

## 🧩 Diagrama general del flujo (Mermaid)

```mermaid
flowchart TD
    A[📚 Libro] --> B[📖 Ejemplar]
    B --> C[📅 Reserva]
    C -->|Se convierte| D[💼 Préstamo]
    D -->|Se devuelve| E[✅ Ejemplar disponible]
    C -->|Expira| F[❌ Reserva vencida]
    D -->|Pasan 10 días| G[⚠️ Préstamo vencido]

    subgraph Usuarios
    U1[👤 Socio]
    U2[👩‍💼 Bibliotecario]
    end

    U1 --> C
    U2 --> D
    U2 --> E
```

---

## 🧠 Lógica del sistema

- Un **socio** puede tener hasta **3 préstamos activos**.
- Las **reservas** duran **3 días** y se convierten en préstamos activos.
- Los **préstamos** duran **10 días** y pueden marcarse como `DEVUELTO` o `VENCIDO`.
- Cada **ejemplar** puede estar en estado: `DISPONIBLE`, `RESERVADO`, o `PRESTADO`.

---

## 🧑‍💻 Autor

Desarrollado por **Enzo Arjona**  
---
