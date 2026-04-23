# 📢 Sistema de Notificaciones - Universidad

## 📌 Descripción

Este proyecto consiste en el desarrollo de un sistema informático para el envío de notificaciones dentro de una universidad.  
El sistema permite gestionar distintos tipos de notificaciones y enviarlas a través de diferentes canales, cumpliendo con principios de diseño orientado a objetos y arquitectura en capas.

---

## 🎯 Objetivo

Diseñar e implementar un sistema escalable que permita:

- Enviar notificaciones según diferentes situaciones académicas
- Utilizar múltiples canales de comunicación
- Permitir la extensión futura sin modificar el código existente

---

## 🧠 Conceptos Aplicados

En este proyecto se aplicaron los siguientes conceptos:

### ✔ Programación Orientada a Objetos (POO)
- Herencia
- Encapsulamiento
- Polimorfismo

### ✔ Patrón de Diseño
- **Strategy Pattern**: utilizado para manejar los diferentes canales de envío (Email, SMS, App)

### ✔ Arquitectura
- Arquitectura en capas:
  - Controller
  - Service
  - Repository
  - Model
  - Strategy

---

## 🧩 Tipos de Notificación

El sistema maneja los siguientes tipos:

- 📊 Publicación de calificaciones
- 💰 Recordatorio de pago de matrícula
- ❌ Cancelación de clases
- 🎓 Inscripción a eventos académicos

---

## 📡 Canales de Envío

Las notificaciones pueden enviarse a través de:

- 📧 Correo electrónico
- 📱 Mensaje de texto (SMS)
- 📲 Notificación en aplicación móvil

---

## 🏗️ Diseño del Sistema

Se diseñó un **diagrama de clases UML** que incluye:

- Clase abstracta `Notificacion`
- Clases hijas para cada tipo de notificación
- Interfaz `CanalEnvio`
- Implementaciones concretas:
  - EmailEnvio
  - SMSEnvio
  - AppEnvio

El sistema permite agregar nuevos canales sin modificar el código existente.

---

## 🗄️ Base de Datos

Se utilizó **PostgreSQL** como sistema de base de datos.

### Configuración:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/notificaciones
spring.datasource.username=postgres
spring.datasource.password=*****
spring.jpa.hibernate.ddl-auto=update


Jack Anderson Limas Solarte
Ingenieria de Software
Sexto semestre