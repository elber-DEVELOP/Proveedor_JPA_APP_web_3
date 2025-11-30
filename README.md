# Sistema de Gestión de Proveedores - Sabor Paisa

## 📋 Descripción
Aplicación Web Java EE que implementa operaciones CRUD completas para la gestión de proveedores del restaurante "Sabor Paisa", utilizando:
- **Java Persistence API (JPA)** para el mapeo objeto-relacional
- **Enterprise Java Beans (EJB)** para la lógica de negocio
- **Servlets** para el control de peticiones HTTP
- **JSP + Bootstrap 5** para la interfaz de usuario
- **PostgreSQL** como base de datos

---

## 🚀 Características Principales

### Operaciones CRUD Implementadas:
- ✅ **CREATE (INSERT)**: Registrar nuevos proveedores
- ✅ **READ (SELECT)**: Listar y buscar proveedores
- ✅ **UPDATE**: Editar información de proveedores existentes
- ✅ **DELETE**: Eliminar proveedores del sistema

### Funcionalidades Adicionales:
- 🔍 Búsqueda de proveedores por nombre
- 📊 Estadísticas en tiempo real
- 💾 Validación de datos con Bean Validation
- 🎨 Interfaz moderna y responsiva con Bootstrap 5
- ⚠️ Manejo de errores y páginas personalizadas
- 🔐 Validación de NIT único

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión |
|-----------|---------|
| Java | 17 (JavaSE-17 LTS) |
| Java EE | 8.0 |
| JPA/Hibernate | 5.6.15 |
| PostgreSQL | 42.7.1 (Driver) |
| Servlet API | 4.0 |
| JSP | 2.3 |
| JSTL | 1.2 |
| Bootstrap | 5.3.0 |
| Font Awesome | 6.4.0 |
| Maven | 3.x |

---

## 📦 Requisitos Previos

1. **JDK 17** o superior instalado
2. **Apache Tomcat 9.x** o **GlassFish 6.x** (servidor de aplicaciones)
3. **PostgreSQL 13** o superior
4. **Apache Maven 3.6** o superior
5. **NetBeans IDE 17** o superior (recomendado)

---

## 🔧 Configuración de la Base de Datos

### Paso 1: Crear la base de datos
```sql
CREATE DATABASE sabor_paisa
    WITH 
    OWNER = postgres
    ENCODING = 'UTF8'
    CONNECTION LIMIT = -1;
```

### Paso 2: Crear la tabla PROVEEDOR
```sql
CREATE TABLE PROVEEDOR (
    ID_PROVEEDOR SERIAL PRIMARY KEY,
    NOMBRE VARCHAR(100) NOT NULL,
    NIT VARCHAR(20) UNIQUE,
    TELEFONO VARCHAR(15),
    DIRECCION VARCHAR(150)
);
```

### Paso 3: Insertar datos de prueba (opcional)
```sql
INSERT INTO PROVEEDOR (NOMBRE, NIT, TELEFONO, DIRECCION) VALUES
('DistriCarne S.A.', '900123456-1', '6045551234', 'Calle 10 #25-30, Guayabal'),
('Frutas del Valle', '901234567-2', '6046669876', 'Carrera 80 #12-45, Itagüí'),
('Lácteos La Vaquita', '902345678-3', '6047778901', 'Calle 50 #60-20, Belén'),
('Café de la Montaña', '903456789-4', '6048889012', 'Cra 43A #1-50, Centro'),
('Verduras Frescas', '904567890-5', '6049990123', 'Calle 30 #70-15, Laureles');
```

---

## ⚙️ Configuración del Proyecto en NetBeans

### Opción 1: Configuración Automática (Recomendada)

1. **Abrir el proyecto en NetBeans:**
   - File → Open Project
   - Navegar a la carpeta del proyecto
   - Seleccionar y abrir

2. **Configurar el servidor:**
   - Click derecho en el proyecto → Properties
   - Run → Server: Seleccionar Apache Tomcat o GlassFish
   - Click OK

3. **Actualizar credenciales de base de datos:**
   - Abrir `src/main/resources/META-INF/persistence.xml`
   - En la unidad de persistencia `SaborPaisaPU-Local`, actualizar:
     ```xml
     <property name="javax.persistence.jdbc.url" value="jdbc:postgresql://localhost:5432/sabor_paisa"/>
     <property name="javax.persistence.jdbc.user" value="TU_USUARIO"/>
     <property name="javax.persistence.jdbc.password" value="TU_CONTRASEÑA"/>
     ```

4. **Construir el proyecto:**
   - Click derecho en el proyecto → Clean and Build
   - Maven descargará automáticamente todas las dependencias

5. **Ejecutar la aplicación:**
   - Click derecho en el proyecto → Run
   - O presionar **F6**
   - La aplicación se abrirá automáticamente en el navegador

### Opción 2: Configurar DataSource en el Servidor (Producción)

#### Para Apache Tomcat:

1. Editar `conf/context.xml`:
```xml
<Resource name="jdbc/SaborPaisaDS" 
          auth="Container"
          type="javax.sql.DataSource"
          maxTotal="20" 
          maxIdle="5"
          maxWaitMillis="10000"
          username="postgres" 
          password="tu_password"
          driverClassName="org.postgresql.Driver"
          url="jdbc:postgresql://localhost:5432/sabor_paisa"/>
```

2. Copiar el driver de PostgreSQL a `lib/` de Tomcat

#### Para GlassFish:

1. Crear Connection Pool:
   - Resources → JDBC → JDBC Connection Pools → New
   - Pool Name: `SaborPaisaPool`
   - Resource Type: `javax.sql.DataSource`
   - Database Driver: `org.postgresql.Driver`

2. Crear JDBC Resource:
   - Resources → JDBC → JDBC Resources → New
   - JNDI Name: `jdbc/SaborPaisaDS`
   - Pool Name: `SaborPaisaPool`

---

## 📁 Estructura del Proyecto

```
Proveedor_JPA_APP_web_3/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── restaurante/
│   │   │           ├── entity/
│   │   │           │   └── Proveedor.java          (Entidad JPA)
│   │   │           ├── ejb/
│   │   │           │   └── ProveedorFacade.java    (EJB Session Bean)
│   │   │           └── servlet/
│   │   │               └── ProveedorServlet.java   (Controlador HTTP)
│   │   ├── resources/
│   │   │   └── META-INF/
│   │   │       └── persistence.xml                  (Configuración JPA)
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   └── web.xml                          (Descriptor de despliegue)
│   │       ├── index.jsp                            (Interfaz principal)
│   │       ├── error404.jsp                         (Página de error 404)
│   │       └── error500.jsp                         (Página de error 500)
│   └── test/
│       └── java/
├── pom.xml                                           (Configuración Maven)
└── README.md                                         (Este archivo)
```

---

## 🎯 Uso de la Aplicación

### Crear un Proveedor (INSERT)
1. Completar el formulario "Registrar Nuevo Proveedor"
2. Los campos obligatorios están marcados con *
3. Click en "Guardar Proveedor"

### Listar Proveedores (SELECT)
- Automáticamente se muestra la lista completa al cargar la página
- Incluye ID, Nombre, NIT, Teléfono y Dirección

### Buscar Proveedores
1. Ingresar el nombre o parte del nombre en el campo de búsqueda
2. Click en "Buscar"
3. Click en "Mostrar todos" para regresar a la lista completa

### Editar un Proveedor (UPDATE)
1. Click en el botón "Editar" del proveedor deseado
2. El formulario se carga con los datos actuales
3. Modificar los campos necesarios
4. Click en "Actualizar Proveedor"

### Eliminar un Proveedor (DELETE)
1. Click en el botón "Eliminar" del proveedor deseado
2. Confirmar la acción en el diálogo
3. El proveedor será eliminado permanentemente

---

## 🔍 Validaciones Implementadas

### Entidad Proveedor:
- ✅ Nombre: Obligatorio, mínimo 3 caracteres, máximo 100
- ✅ NIT: Único en la base de datos, máximo 20 caracteres
- ✅ Teléfono: Opcional, máximo 15 caracteres
- ✅ Dirección: Opcional, máximo 150 caracteres

### Validaciones a nivel de EJB:
- ✅ No permitir proveedores nulos
- ✅ Validar unicidad del NIT antes de insertar/actualizar
- ✅ Verificar existencia del proveedor antes de eliminar

---

## 🐛 Solución de Problemas Comunes

### Error: "Cannot load driver class: org.postgresql.Driver"
**Solución:** Verificar que el driver de PostgreSQL esté en el classpath. Maven debe descargarlo automáticamente, pero si no:
1. Descargar el driver desde https://jdbc.postgresql.org/
2. Agregarlo a las librerías del proyecto

### Error: "Connection refused"
**Solución:** 
1. Verificar que PostgreSQL esté ejecutándose
2. Confirmar el puerto (por defecto 5432)
3. Verificar credenciales en `persistence.xml`
4. Verificar que la base de datos `sabor_paisa` exista

### Error: "Servlet.service() threw exception"
**Solución:** 
1. Verificar los logs del servidor en la pestaña Output de NetBeans
2. Confirmar que todas las dependencias estén descargadas
3. Hacer Clean and Build del proyecto

### La aplicación no se despliega
**Solución:**
1. Verificar que el servidor esté configurado correctamente
2. Asegurarse de que el puerto no esté ocupado (8080 para Tomcat)
3. Revisar que el JDK sea compatible (mínimo Java 17)

---

## 📊 Características de la Base de Datos

### Named Queries Implementadas:
- `Proveedor.findAll`: Lista todos los proveedores ordenados por nombre
- `Proveedor.findById`: Busca un proveedor por ID
- `Proveedor.findByNombre`: Busca proveedores por nombre (búsqueda parcial)
- `Proveedor.findByNit`: Busca un proveedor por NIT exacto

### Estrategia de Generación de IDs:
- Utiliza `GenerationType.IDENTITY`
- PostgreSQL maneja automáticamente la secuencia con `SERIAL`

---

## 🎨 Interfaz de Usuario

### Características del Diseño:
- 🎨 Diseño moderno con gradientes y sombras
- 📱 Totalmente responsivo (móvil, tablet, desktop)
- 🌈 Paleta de colores profesional
- ⚡ Animaciones suaves en botones y tarjetas
- 🔔 Alertas con auto-cierre después de 5 segundos
- 🎯 Iconos de Font Awesome para mejor UX

---

## 📝 Licencia
Este proyecto es de código abierto y está disponible para fines educativos.

---

## 👨‍💻 Autor
**Sistema de Gestión Sabor Paisa**  
Desarrollado como parte de la Unidad 2 - Evidencia de Aprendizaje 2  
Curso: Java Persistence API (JPA)

---

## 📞 Soporte
Para problemas o preguntas sobre la aplicación:
1. Revisar este README.md
2. Consultar la documentación oficial de JPA
3. Verificar los logs del servidor en NetBeans

---

## ✅ Checklist de Verificación

Antes de ejecutar la aplicación, asegúrate de:

- [ ] PostgreSQL instalado y ejecutándose
- [ ] Base de datos `sabor_paisa` creada
- [ ] Tabla `PROVEEDOR` creada con la estructura correcta
- [ ] Credenciales actualizadas en `persistence.xml`
- [ ] JDK 17 configurado en NetBeans
- [ ] Servidor (Tomcat/GlassFish) configurado en el proyecto
- [ ] Proyecto compilado sin errores (Clean and Build)
- [ ] Dependencias de Maven descargadas correctamente

---

## 🎓 Conceptos JPA Aplicados

Este proyecto demuestra:
- ✅ Mapeo de entidades con anotaciones JPA
- ✅ Named Queries para consultas reutilizables
- ✅ EntityManager para operaciones de persistencia
- ✅ Transacciones JTA con EJB
- ✅ Bean Validation para validación de datos
- ✅ Estrategias de generación de claves primarias
- ✅ Relación con base de datos relacional (PostgreSQL)

---

**¡Listo para ejecutar! Presiona F6 en NetBeans o click derecho → Run**
