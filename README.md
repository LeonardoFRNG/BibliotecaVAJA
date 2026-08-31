#  Sistema de Gestión de Biblioteca - Java SE

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)
![JDBC](https://img.shields.io/badge/JDBC-Data_Access-lightgray?style=for-the-badge)
![Arquitectura](https://img.shields.io/badge/Arquitectura-Por_Capas-success?style=for-the-badge)

##  Descripción General
Este proyecto es un **Sistema de Gestión de Biblioteca** desarrollado en **Java SE**. Implementa una **arquitectura por capas** robusta, garantizando la separación de responsabilidades y la alta mantenibilidad del código. El sistema gestiona libros, usuarios y préstamos, utilizando **JDBC** para la persistencia de datos en una base de datos relacional (MySQL) y manejando transacciones seguras (Commit/Rollback). La interfaz de usuario está construida utilizando `JOptionPane` para una interacción rápida y amigable.

---

##  Características Principales
* **Gestión de Libros (CRUD):** Registro, actualización, eliminación y búsqueda de libros en el inventario.
* **Gestión de Usuarios (CRUD):** Administración de los usuarios registrados en el sistema de la biblioteca.
* **Gestión de Préstamos (Transaccional):** Asignación y devolución de libros. Utiliza transacciones JDBC para asegurar la integridad de los datos (ej. descontar stock solo si el préstamo y el registro se completan exitosamente).
* **Manejo de Excepciones Personalizadas:** Respuestas claras y controladas ante errores de reglas de negocio o fallos de base de datos.

---

##  Tecnologías y Patrones
* **Lenguaje:** Java 21
* **Base de Datos:** MySQL
* **Conectividad:** JDBC (Java Database Connectivity)
* **Gestor de Dependencias:** Maven (pom.xml)
* **Interfaz de Usuario:** `javax.swing.JOptionPane`
* **Patrones de Diseño:**
  * **DAO (Data Access Object):** Abstracción y encapsulamiento del acceso a datos.
  * **Arquitectura Multicapa:** Model, DAO, Service, Controller.

---

## ⚙️ Guía de Instalación

### 1. Prerrequisitos
Antes de iniciar, asegúrese de contar con el siguiente entorno configurado:
* **JDK 21** instalado en su sistema operativo (compatible con distribuciones Linux como Ubuntu, Windows o macOS).
* **MySQL Server** en ejecución.
* Un IDE compatible (recomendado: **NetBeans**, IntelliJ IDEA o VS Code).
* **Maven** instalado y configurado en el PATH.

### 2. Configuración de la Base de Datos
1. Inicie sesión en su gestor de base de datos MySQL.
2. Ejecute el script SQL (ubicado típicamente en `src/main/resources/database.sql`) para crear la base de datos y todas las tablas relacionales requeridas.
3. Asegúrese de tener un usuario con privilegios suficientes para realizar operaciones DML y DDL en dicha base de datos.

### 3. Configuración del Proyecto
1. Clone este repositorio o extraiga los archivos del proyecto.
2. Abra el proyecto en su IDE (ej. **NetBeans**).
3. Navegue hasta la clase encargada de la conexión (`DatabaseConnection.java`).
4. Actualice las credenciales de conexión para que coincidan con su entorno local:
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/biblioteca_db";
   private static final String USER = "tu_usuario_aqui";
   private static final String PASSWORD = "tu_password_aqui";
   ```
5. Permita que Maven descargue las dependencias necesarias. Verifique que el Driver JDBC de MySQL esté presente en su archivo `pom.xml`.

---

##  Guía de Uso

1. **Ejecución:** Compile y ejecute la clase principal (normalmente `Main.java` o `App.java`).
2. **Navegación:** Al iniciar, se desplegará un menú principal interactivo mediante ventanas de diálogo de `JOptionPane`.
3. **Operaciones:**
   * Utilice los inputs numéricos para navegar entre los módulos: **Gestión de Libros**, **Gestión de Usuarios** y **Préstamos**.
   * Al registrar un préstamo, la capa `Service` validará automáticamente la disponibilidad del libro, lanzando alertas visuales si el stock es 0 o si el usuario no existe.
4. **Cierre:** Utilice siempre la opción de "Salir" en el menú principal para asegurar que las conexiones abiertas a la base de datos se cierren correctamente.

---

##  Guía de Mantenimiento y Extensión del Sistema

El proyecto ha sido diseñado bajo principios de *Clean Code* y alta cohesión. Para mantener o escalar el sistema, es imperativo respetar la siguiente estructura de directorios:

### Estructura de Paquetes
```text
src/main/java/com/biblioteca
├── 📂 model        # Clases de dominio (POJOs: Libro, Usuario, Prestamo)
├── 📂 dao          # Interfaces DAO y sus implementaciones con consultas SQL
├── 📂 service      # Lógica de negocio, validaciones y control de transacciones
├── 📂 controller   # Enlace entre la interfaz (JOptionPane) y los servicios
├── 📂 exceptions   # Excepciones propias del dominio (ej. LibroNoDisponibleException)
└── 📂 utils        # Clases de utilidad transversal (ej. Conexión a BD)
```

### Flujo para agregar nuevas funcionalidades
Si requiere añadir una nueva entidad (por ejemplo, "Categoría"):
1. **Model:** Defina la clase `Categoria.java`.
2. **DAO:** Cree la interfaz `CategoriaDAO` y su implementación `CategoriaDAOImpl` para manejar el CRUD con SQL.
3. **Service:** Cree `CategoriaService` para las validaciones lógicas y manejo de excepciones.
4. **Controller:** Desarrolle `CategoriaController` para manejar los menús de entrada/salida.
5. **UI:** Integre el nuevo controlador en el menú de la aplicación principal.

### Control de Transacciones (JDBC)
Cualquier proceso que afecte más de una tabla debe ser tratado como una transacción indivisible. Al extender el sistema, asegúrese de manejar las transacciones en la capa `Service`:
```java
try {
    connection.setAutoCommit(false);
    // Operaciones (ej. insertar registro y actualizar stock)
    connection.commit();
} catch (SQLException e) {
    connection.rollback(); // Deshacer cambios en caso de error
    throw new CustomDatabaseException("Error en la operación", e);
} finally {
    connection.setAutoCommit(true);
}
```
