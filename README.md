# 📚 Sistema de Gestión de Biblioteca (Biblioteca Express) - Java SE

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)
![JDBC](https://img.shields.io/badge/JDBC-Data_Access-lightgray?style=for-the-badge)
![Arquitectura](https://img.shields.io/badge/Arquitectura-Por_Capas-success?style=for-the-badge)

## 📖 Descripción General
Este proyecto es un Sistema de Gestión de Biblioteca desarrollado en Java SE. Implementa una arquitectura por capas robusta, garantizando la separación de responsabilidades y la alta mantenibilidad del código. El sistema gestiona un catálogo de libros, usuarios y préstamos de material bibliográfico, utilizando JDBC para la persistencia de datos en una base de datos relacional (MySQL) y manejando transacciones seguras (Commit/Rollback). La interfaz de usuario está construida utilizando JOptionPane para una interacción rápida y amigable, integrando además un sistema de seguridad basado en roles.

---

## 🚀 Características Principales
* **Autenticación y Roles:** Sistema de inicio de sesión con control de acceso restrictivo dependiendo del tipo de usuario (Administrador vs. Lector).
* **Gestión de Inventario Bibliográfico (CRUD):** Registro, actualización y visualización del catálogo de libros y sus copias disponibles.
* **Préstamos de Libros (Transaccional):** Asignación de libros a usuarios. Utiliza transacciones JDBC para asegurar la integridad de los datos (descontar el stock de un libro solo si el registro del préstamo se completa exitosamente en la base de datos).
* **Manejo de Excepciones Personalizadas:** Respuestas claras y controladas (`UnauthorizedException`, `InsufficientStockException`, `IllegalArgumentException`) ante violaciones de reglas de negocio o fallos de base de datos.

---

## 🛠️ Tecnologías y Patrones
* **Lenguaje:** Java 21
* **Base de Datos:** MySQL 8.0+
* **Conectividad:** JDBC (Java Database Connectivity)
* **Gestor de Dependencias:** Maven (pom.xml)
* **Interfaz de Usuario:** `javax.swing.JOptionPane`
* **Patrones de Diseño:**
  * **Singleton:** Aplicado para asegurar una única instancia de conexión a la base de datos.
  * **Repository:** Abstracción y encapsulamiento del acceso a datos.
  * **Arquitectura Multicapa:** Model, Repository, Service, Controller, View.

---

## ⚙️ Guía de Instalación

### 1. Prerrequisitos
Antes de iniciar, asegúrese de contar con el siguiente entorno configurado:
* JDK 21 instalado en su sistema operativo.
* MySQL Server en ejecución.
* Un IDE compatible (recomendado: Apache NetBeans).
* Maven instalado y configurado.

### 2. Configuración de la Base de Datos
1. Inicie sesión en su gestor de base de datos (ej. MySQL Workbench).
2. Ejecute el script SQL provisto en el proyecto para crear la base de datos `biblioteca_db`, todas las tablas relacionales requeridas (Users, Books, Loans) y la data de prueba inicial.
3. Asegúrese de tener un usuario con privilegios suficientes para realizar operaciones DML y DDL en dicha base de datos.

### 3. Configuración del Proyecto
1. Clone este repositorio o extraiga los archivos del proyecto.
2. Abra el proyecto en su IDE.
3. Navegue hasta la clase encargada de la conexión (`src/main/java/config/DatabaseConnection.java`).
4. Actualice las credenciales de conexión para que coincidan con su entorno local:
```java
private static final String URL = "jdbc:mysql://localhost:3306/biblioteca_db";
private static final String USER = "tu_usuario_aqui";
private static final String PASSWORD = "tu_password_aqui";
```
5. Permita que Maven descargue las dependencias necesarias. Verifique que la dependencia de `mysql-connector-j` esté presente en su archivo `pom.xml`.

---

## 💻 Guía de Uso

### 1. Ejecución y Autenticación
Compile y ejecute la clase principal (`Main.java` en el paquete view). El sistema solicitará credenciales de acceso de inmediato.

| Usuario | Contraseña | Rol | Permisos |
| :--- | :--- | :--- | :--- |
| **admin** | 1234 | ADMIN | Acceso total: registrar nuevos libros, realizar préstamos y ver catálogo. |
| **juan** | 1234 | LECTOR | Acceso limitado: solo visualización del catálogo de libros disponibles. |

### 2. Operaciones y Flujo Básico
* **Navegación:** Una vez autenticado, se desplegará un menú principal interactivo validando su rol. Utilice los inputs numéricos para seleccionar módulos.
* **Reglas de Negocio:** Al registrar un préstamo de un libro, la capa Service validará automáticamente la disponibilidad de copias. Si el stock es 0 o negativo, lanzará una alerta visual y la transacción se detendrá sin afectar la base de datos.
* **Cierre de Sesión:** Utilice siempre la opción de "Salir" en el menú principal para cerrar el ciclo de ejecución correctamente.

---

## 🔧 Guía de Mantenimiento y Arquitectura

El proyecto ha sido diseñado bajo principios de Clean Code y alta cohesión (SRP). Para mantener o escalar el sistema, es imperativo respetar la siguiente estructura de directorios:

### Estructura de Paquetes
```text
src/main/java/
├── 📂 config       # Configuración Singleton de conexión a la base de datos
├── 📂 controller   # Enlace de comunicación entre la Vista y los Servicios
├── 📂 exception    # Excepciones propias del dominio
├── 📂 model        # Entidades del dominio (POJOs: User, Book, Loan, LoanStatus)
├── 📂 repository   # Interfaces e implementaciones con lógica SQL pura
├── 📂 service      # Lógica de negocio, validaciones y reglas (El cerebro)
└── 📂 view         # Capa de presentación (JOptionPane) y clase Main
```

### Flujo para agregar nuevas funcionalidades (Ej. Categorías de Libros)
Si requiere añadir un nuevo módulo:
1. **Model:** Defina la clase `Category.java` con sus atributos.
2. **Repository:** Cree `CategoryRepositoryImpl` para manejar el INSERT y SELECT con SQL.
3. **Service:** Cree `CategoryServiceImpl` para las validaciones lógicas (ej. evitar nombres de categorías duplicados). Inyecte el repositorio a través de su constructor.
4. **Controller:** Desarrolle `CategoryController` para recibir la data "cruda" del usuario.
5. **View:** Integre la llamada al nuevo controlador en la estructura switch del `Main.java`.

### Control de Transacciones (JDBC)
Cualquier proceso que afecte más de una tabla debe ser tratado como una transacción indivisible dentro del Repositorio. Al extender el sistema (por ejemplo, para procesar devoluciones), asegúrese de utilizar este patrón:

```java
Connection conn = null;
try {
    conn = DatabaseConnection.getConnection();
    conn.setAutoCommit(false); // 1. Apagar auto-guardado
    
    // 2. Ejecutar Operaciones A y B (ej. insertar préstamo y actualizar stock de libro)
    
    conn.commit(); // 3. Confirmar guardado definitivo
} catch (SQLException e) {
    if (conn != null) {
        conn.rollback(); // 4. Deshacer cambios en caso de error
    }
} finally {
    if (conn != null) {
        conn.setAutoCommit(true); // 5. Limpiar el estado de la conexión
        conn.close();
    }
}
```

---
*Desarrollado con un enfoque profesional en Ingeniería de Software, Patrones de Diseño y Arquitectura de Datos.*
