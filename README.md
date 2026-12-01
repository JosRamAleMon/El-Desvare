# El Desvare

Aplicación web para una tienda de barrio: control de inventario y registro de ventas, con dos perfiles de usuario (Administrador y Vendedor).

Proyecto individual del Corte 3 – B192 Programación en Java – Unidades Tecnológicas de Santander (UTS).

**Autor:** Ramírez Monsalve Joseph Alejandro

## Tecnologías

- Java 17
- Spring Boot 4.2.0 (Spring MVC, Spring Data JPA, Spring Security)
- Thymeleaf
- Bootstrap 5.3.3
- MariaDB 10.3.7 (HeidiSQL)
- Maven
- OpenPDF 2.0.3 (reportes en PDF)
- Spring Tools (Eclipse)

## Estructura del repositorio

| Carpeta / archivo | Contenido |
|---|---|
| `src/` | Código fuente del proyecto (paquete `uts.edu.java.eldesvare`) |
| `pom.xml` | Dependencias de Maven |
| `base-de-datos/eldesvare.sql` | Script que crea la base de datos `eldesvare` con datos de ejemplo |
| `documentos/` | Informe del proyecto e investigación de Spring Security |
| `documentos/informe-inicial/` | Informe inicial (Corte 3, primera entrega) |

## Cómo ejecutar el proyecto

1. **Crear la base de datos.** Abrir `base-de-datos/eldesvare.sql` en HeidiSQL y ejecutarlo completo. El script borra y vuelve a crear la base `eldesvare`.
2. **Configurar la conexión.** En `src/main/resources/application.properties`, revisar que el usuario y la contraseña de MariaDB sean los de tu equipo.
3. **Importar el proyecto** en Spring Tools, como Maven.
4. **Ejecutar:** como Spring Boot App.
5. **Abrir** `http://localhost:8080` en el navegador.

## Usuarios de prueba

| Usuario | Clave | Perfil |
|---|---|---|
| `admin` | `admin123` | Administrador |
| `vendedor1` | `ven123` | Vendedor |
| `vendedor2` | `ven456` | Vendedor |

## Funcionalidades

**Administrador**
- Gestión de productos, categorías y proveedores
- Gestión de usuarios y grupos
- Reportes en PDF (inventario con stock bajo, ventas)
- Consulta de ventas y gestión de clientes
- Cambio de clave propia

**Vendedor**
- Registro de ventas (el precio, el IVA y el total se calculan en el servidor)
- Consulta de ventas
- Gestión de clientes
- Cambio de clave propia

**Seguridad**
- Login con Spring Security y claves cifradas con BCrypt
- Acceso a cada ruta según el perfil (error 403 si no corresponde)
- Token CSRF en los formularios; cierre de sesión y eliminaciones por POST

## Limitaciones conocidas

- Cédulas, NIT y códigos de producto son números enteros (máximo 2.147.483.647).
- Los grupos nuevos solo tienen acceso básico; Administrador y Vendedor están protegidos y no se pueden modificar ni eliminar.
- Un registro con datos relacionados (por ejemplo, un cliente con ventas) no se puede eliminar.
- El error anterior se debe ya que se asume que la venta sigue en curso. Se podría solucionar al añadir una forma en la que se pueda modificar a la venta como completada o cancelada y así eliminarla apropiadamente. Lamentablemente, no esta configurada esa opción todavia.

## Documentos

- Informe del proyecto: `documentos/Informe_El_Desvare_Corte3.pdf`
- Investigación Spring Security: `documentos/Investigacion_Spring_Security.pdf`
- Informe inicial: `documentos/informe-inicial/`

Repositorio: https://github.com/JosRamAleMon/El-Desvare
