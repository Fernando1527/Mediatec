# Mediatec
Inventario de libros basico ADD - List

# Sistema de Gestión de Mediateca

## Descripción

El presente proyecto consiste en el desarrollo de una aplicación de escritorio orientada a la gestión de materiales de una mediateca. El sistema permite administrar información relacionada con libros, revistas, CDs de audio y DVDs, facilitando el almacenamiento y consulta de datos mediante una base de datos relacional.

La aplicación ha sido desarrollada en Java, aplicando los principios de la Programación Orientada a Objetos, interfaces gráficas mediante Swing, conexión a bases de datos con JDBC y manejo de registros de errores utilizando Log4J.

---

## Objetivo

Desarrollar un sistema que permita gestionar materiales de una mediateca, proporcionando funcionalidades básicas de almacenamiento y consulta de información, integrando una interfaz gráfica y persistencia de datos en una base de datos MySQL.

---

## Funcionalidades

* Registro de materiales (libros)
* Visualización de materiales almacenados en una tabla
* Persistencia de datos en base de datos MySQL
* Interfaz gráfica de usuario desarrollada con Swing
* Manejo de errores mediante registros con Log4J

---

## Tecnologías utilizadas

* Lenguaje de programación: Java
* Interfaz gráfica: Swing
* Base de datos: MySQL
* Conectividad: JDBC
* Registro de errores: Log4J

---

## Estructura del proyecto

El proyecto está organizado en paquetes de la siguiente manera:

* modelo: Contiene las clases que representan las entidades del sistema
* dao: Contiene las clases encargadas del acceso a datos y consultas a la base de datos
* vista: Contiene las interfaces gráficas del sistema
* util: Contiene clases de utilidad, como la conexión a la base de datos

---

## Base de datos

El sistema utiliza una base de datos relacional compuesta por las siguientes tablas:

* material
* libro
* revista
* cd
* dvd

La tabla material almacena la información general, mientras que las demás tablas contienen atributos específicos de cada tipo de material, relacionadas mediante claves foráneas.

---

## Ejecución del sistema

Para ejecutar el sistema se deben seguir los siguientes pasos:

1. Abrir el proyecto en el entorno de desarrollo IntelliJ IDEA
2. Configurar los parámetros de conexión a la base de datos en la clase correspondiente
3. Ejecutar la clase principal Main

---

## Manejo de errores

El sistema implementa el uso de Log4J para el registro de errores, permitiendo almacenar información relevante en archivos de log para facilitar el análisis y mantenimiento del sistema.

---

## Conclusión

El desarrollo del sistema permitió aplicar conocimientos relacionados con programación orientada a objetos, diseño de interfaces gráficas, conexión a bases de datos y manejo de errores, logrando una solución funcional para la gestión de materiales en una mediateca.
