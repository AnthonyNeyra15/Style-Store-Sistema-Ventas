# Style Store – Sistema de Gestión de Ventas e Inventario

Aplicación de escritorio desarrollada en **Java** bajo el paradigma de **Programación Orientada a Objetos (POO)** y **arquitectura MVC por capas**, conectada a **Microsoft SQL Server**. Diseñada para digitalizar el control de inventario, gestión de clientes y emisión de comprobantes de venta en tiendas de prendas de vestir.

## Arquitectura y Patrones de Diseño
El proyecto está estructurado de forma modular para garantizar la escalabilidad, el bajo acoplamiento y el mantenimiento del código:
- **Arquitectura MVC + Capas:** Separación clara entre `Modelo` (entidades y clases de acceso a datos DAO, `Vista` (Java Swing), `Controlador`, `Conexión` y `Utilidades`.
- **Patrón Singleton:** Implementado en la clase de conexión a SQL Server para garantizar una única instancia activa y optimizar el uso de recursos.
- **Patrón DAO (Data Access Object):** Encapsulamiento de todas las consultas y operaciones CRUD hacia la base de datos.
- **Patrón Strategy:** Aplicado para gestionar dinámicamente el comportamiento de los distintos métodos de pago y reglas transaccionales.

## Funcionalidades Principales
- **Control de Acceso y Roles:** Autenticación segura con permisos diferenciados para Administradores y Empleados.
- **Módulos CRUD Completos:** Gestión integral de clientes, catálogo de prendas de vestir, categorías y control de stock en tiempo real.
- **Módulo de Ventas y Facturación PDF:** Registro de ventas con múltiples métodos de pago (Patrón Strategy) y **generación automática de boletas de venta en formato PDF** desde el paquete de utilidades.

## Tecnologías Utilizadas
- **Lenguaje:** Java (JDK)
- **Interfaz Gráfica:** Java Swing (Apache NetBeans)
- **Base de Datos:** Microsoft SQL Server (JDBC)
- **Generación de Documentos:** Exportación de comprobantes en PDF
- **Control de Versiones:** Git & GitHub

## Instalación y Ejecución
1. Clonar este repositorio:
   ```bash
   git clone [https://github.com/AnthonyNeyra15/style-store-sistema-ventas.git](https://github.com/AnthonyNeyra15/style-store-sistema-ventas.git)