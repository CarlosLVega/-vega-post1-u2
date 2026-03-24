# Creational Patterns – Taller Unidad 2

## Descripción

Este proyecto implementa los patrones de diseño creacionales **Singleton** y **Factory Method** en Java, utilizando una arquitectura desacoplada y extensible. El sistema simula un servicio de notificaciones multicanal (Email, SMS, Push), permitiendo además la incorporación dinámica de nuevos canales sin modificar el código existente.

El proyecto fue desarrollado con **Maven**, garantizando una estructura estándar, reproducibilidad en la construcción y correcta gestión de dependencias.

---

## Objetivos

* Aplicar el patrón Singleton para garantizar una única instancia compartida.
* Implementar el patrón Factory Method para desacoplar la creación de objetos.
* Cumplir el principio Open/Closed (OCP) mediante extensión sin modificación.
* Construir un sistema funcional verificable mediante ejecución.

---

## Patrones Implementados

### Singleton – NotificationLogger

El patrón Singleton se implementa mediante un `enum`, lo cual garantiza una única instancia en toda la JVM, seguridad en entornos concurrentes y protección frente a problemas de serialización.

Su responsabilidad es centralizar el registro de todas las notificaciones generadas por el sistema.

---

### Factory Method – NotifierFactory

El patrón Factory Method se implementa mediante un registro dinámico basado en un `Map<String, Supplier<Notifier>>`. Esto permite crear instancias de notificadores sin acoplar el cliente a clases concretas.

El diseño facilita la extensión del sistema mediante el registro de nuevos tipos de notificadores sin modificar la fábrica, cumpliendo el principio Open/Closed.

---

## Estructura del Proyecto

```
creational-patterns
 ├── pom.xml
 └── src/main/java/com/patrones/u2
     ├── Main.java
     ├── Notifier.java
     ├── NotificationLogger.java
     ├── NotifierFactory.java
     ├── EmailNotifier.java
     ├── SmsNotifier.java
     └── PushNotifier.java
```

---

## Requisitos

* Java 17 o superior
* Maven 3.8 o superior

---

## Compilación y Ejecución

Ubicado en la carpeta raíz del proyecto:

Compilación:

```
mvn compile
```

Ejecución:

```
mvn exec:java "-Dexec.mainClass=com.patrones.u2.Main"
```

---

## Resultado Esperado

Al ejecutar el programa, se obtiene una salida similar a la siguiente:

```
=== Demo: Singleton + Factory Method ===

Misma instancia: true
[fecha] [EMAIL] -> cliente@mail.com: Pedido confirmado
[fecha] [SMS] -> 3000000000: Pedido confirmado
[fecha] [PUSH] -> token123: Pedido listo
[fecha] [SLACK] -> #pedidos: Pedido procesado

=== Historial de Notificaciones ===
Total: 4 notificaciones
```

---

## Validación

El sistema cumple con los siguientes criterios:

* Uso correcto del patrón Singleton con instancia única.
* Implementación del patrón Factory Method con desacoplamiento.
* Extensibilidad mediante registro dinámico de nuevos tipos.
* Separación adecuada de responsabilidades.
* Ejecución funcional verificada mediante Maven.

---

## Principios de Diseño Aplicados

* Single Responsibility Principle (SRP)
* Open/Closed Principle (OCP)
* Bajo acoplamiento entre componentes
* Alta cohesión en las clases

---

## Extensibilidad

El diseño permite incorporar nuevos canales de notificación sin modificar las clases existentes. Por ejemplo, es posible registrar dinámicamente un nuevo tipo:

```
NotifierFactory.register("slack", () -> new Notifier() {
    public String channel() { return "SLACK"; }

    public void send(String r, String m) {
        NotificationLogger.INSTANCE.log(channel(), r, m);
    }
});
```

---

## Conclusión

El proyecto demuestra la correcta aplicación de patrones creacionales en un contexto práctico, asegurando flexibilidad, mantenibilidad y escalabilidad del sistema. La solución cumple con los principios fundamentales de diseño de software y permite su extensión sin afectar la estructura existente.