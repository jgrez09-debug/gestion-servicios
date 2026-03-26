# Sistema de Gestión de Servicios — TeleCom Chile

Evaluación Final del Módulo 4 — Programación Orientada a Objetos en Java.

## Descripción

Aplicación de consola en Java que permite gestionar los servicios contratados por clientes de una empresa de telecomunicaciones (internet, telefonía y televisión).

## Tecnologías utilizadas

- **Java 8+** — Lenguaje principal
- **JUnit 5** — Pruebas unitarias
- **Mockito** — Simulación (mocks) del Notificador

## Estructura del proyecto

```
gestion-servicios/
├── Servicio.java           → Clase abstracta base (POO)
├── Internet.java           → Extiende Servicio (cargo extra > 500 Mbps)
├── Telefonia.java          → Extiende Servicio (cargo si incluye internacional)
├── Television.java         → Extiende Servicio (descuento básico / cargo premium)
├── Cliente.java            → Entidad cliente con lista de servicios
├── Notificador.java        → Interface para notificaciones (facilita mocks)
├── NotificadorConsola.java → Implementación concreta del Notificador
├── GestorClientes.java     → Gestión del registro de clientes (SRP)
├── Main.java               → Menú principal de consola
└── ClienteTest.java        → Suite de pruebas JUnit con Mockito (TDD)
```

## Principios de diseño aplicados

- **Encapsulamiento** — Todos los atributos son privados con getters/setters
- **Herencia** — Internet, Telefonia y Television extienden Servicio
- **Polimorfismo** — Cada servicio sobrescribe calcularCosto()
- **Composición** — Cliente contiene una lista de Servicios
- **SRP** — GestorClientes solo gestiona clientes, Main solo gestiona flujo
- **TDD** — Tests escritos antes que el código de producción

## Funcionalidades

1. Registrar nuevo cliente (RUT + nombre)
2. Agregar servicios a un cliente (Internet, Telefonía, Televisión)
3. Ver resumen del cliente (servicios y total mensual)
4. Listar todos los clientes registrados
5. Notificar total mensual al cliente

## Cómo ejecutar

```bash
# Compilar todos los archivos
javac *.java

# Ejecutar la aplicación
java Main
```

## Cómo ejecutar las pruebas

Requiere JUnit 5 y Mockito en el classpath:

```bash
javac -cp .:junit-5.jar:mockito.jar ClienteTest.java
java -cp .:junit-5.jar:mockito.jar org.junit.platform.console.ConsoleLauncher --select-class=ClienteTest
```

## Autor

**Jonathan Alexis Grez Parada**  
Kibernum IT Academy — Módulo 4 · 2026
