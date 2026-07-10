# TechService S.A. — Consulta de Equipos

Aplicación de escritorio en Java para consultar el inventario de equipos tecnológicos de **TechService S.A.** a partir de su código, conectada a una base de datos **MariaDB**.

Este proyecto corresponde al Caso 1 del curso de Programación Cliente-Servidor. La consulta es de solo lectura: no se implementan inserciones, modificaciones ni eliminaciones.

## Tecnologías

- Java (JDK 17+)
- NetBeans (proyecto Ant/J2SE)
- Swing (`JFrame`) para la interfaz gráfica
- JDBC para la conexión a base de datos
- **MariaDB** como motor de base de datos (driver `mariadb-java-client`)
- Patrón DAO para separar el acceso a datos de la lógica de negocio

## Arquitectura

El proyecto está organizado por paquetes, separando responsabilidades:

```
src/
├── dominio/       -> Equipo.java (entidad del dominio)
├── interfaces/    -> IEquipo.java (contrato del DAO)
├── dao/           -> EquipoDAO.java (implementación del acceso a datos, SQL)
├── conexion/      -> Conexion.java (conexión JDBC a MariaDB)
├── vista/         -> FrmConsultaEquipo.java (interfaz gráfica, Swing)
└── imagenes/      -> Recursos gráficos (íconos y fondo del formulario)
```

- **`IEquipo`** define el contrato: `consultarPorCodigo(String codigo)`.
- **`EquipoDAO`** implementa esa interfaz y es la única clase que contiene lógica SQL (usa `PreparedStatement` para evitar inyección SQL).
- **`Conexion`** centraliza los datos de conexión (servidor, puerto, base de datos, usuario, contraseña).
- **`FrmConsultaEquipo`** es la vista: un campo para el código, un botón **Consultar** y campos de solo lectura para mostrar el resultado.

## Modelo de datos

Tabla `equipo` en la base de datos `techservice_db`:

| Campo | Tipo | Restricciones |
|---|---|---|
| `codigo` | `VARCHAR(10)` | `PRIMARY KEY`, `NOT NULL`, `UNIQUE` |
| `nombre` | `VARCHAR(100)` | `NOT NULL` |
| `marca` | `VARCHAR(50)` | `NOT NULL` |
| `numero_serie` | `VARCHAR(50)` | `NOT NULL`, `UNIQUE` |
| `estado` | `VARCHAR(20)` | `NOT NULL` |

## Configuración de la base de datos

El proyecto usa **MariaDB** (compatible con el protocolo de MySQL). Para crear la base de datos y los datos de prueba:

```bash
mariadb -u root -p < database/script_techservice_db.sql
```

Esto crea la base `techservice_db`, la tabla `equipo` y 3 registros de ejemplo.

Si tu servidor tiene otro usuario, contraseña, host o puerto, ajústalo en:

```
src/conexion/Conexion.java
```

## Cómo ejecutar

1. Abre la carpeta del proyecto en **NetBeans** (`File > Open Project`).
2. Verifica que MariaDB esté corriendo y que la base de datos exista (ver sección anterior).
3. Ejecuta el proyecto (F6). La clase principal es `vista.FrmConsultaEquipo`.
4. Ingresa un código de equipo (por ejemplo `EQ001`) y presiona **Consultar**.

### Validaciones incluidas

- No permite consultar con el código vacío.
- Muestra un aviso si el equipo no existe.
- Maneja errores de conexión sin exponer excepciones sin controlar.

## Estructura del repositorio

```
Caso1_DierickPena/
├── src/                          Código fuente
├── database/
│   └── script_techservice_db.sql Script de creación de la base de datos
├── lib/
│   └── mariadb-java-client.jar   Driver JDBC de MariaDB
├── nbproject/                    Configuración del proyecto NetBeans
├── build.xml                     Script de build (Ant)
└── manifest.mf
```

## Autor

Dierick Peña — Programación Cliente-Servidor.
