# Proyecto de automatizacion con Serenity + Gradle

Este README explica como preparar el entorno y por que el build.gradle funciona en este proyecto.

## Requisitos
- JDK 17 o superior instalado (verificar con `java -version`).
- Acceso a internet para descargar dependencias con Gradle.
- Windows con certificados del sistema disponibles (para evitar errores SSL).

## Pasos rapidos (Windows)
1) Clona o abre el proyecto.
2) Verifica JDK: `java -version`.
3) Ejecuta: `./gradlew help`.
4) Si no hay errores, la configuracion esta correcta.

## Orden recomendado
1) Configurar Gradle (este archivo).
2) Crear el runner JUnit 5 con nombre `*Suite` (ej. `LoginSuite`), porque en este proyecto Gradle ejecuta clases que terminan en `Suite`.
   - El runner usa `@Suite` y `@SelectClasspathResource("features")` para apuntar a los `.feature`.
   - El `GLUE_PROPERTY_NAME` (`cucumber.glue`) define el paquete base donde estan los steps.
3) Crear un feature minimo y un step que abra la URL con `Open.url(...)` para validar que el navegador abre.
   - Este paso es solo de comprobacion inicial.
   - Luego se refactoriza a `@DefaultUrl` y `Open.browserOn(...)`.
4) Refactorizar a `@DefaultUrl` en una clase de `userinterface` y usar `Open.browserOn(...)`.
   - En este punto la URL queda en `@DefaultUrl` por simplicidad.
   - Mas adelante se mueve a `serenity.conf` para separar configuracion y codigo.

## Flujo basico (clase 1)
Runner `LoginSuite` → Feature `login.feature` → Step `LoginSteps` → `Open.browserOn(...)`.

## Si aparece error SSL (PKIX)
Este proyecto incluye en `gradle.properties`:

```
systemProp.javax.net.ssl.trustStoreType=Windows-ROOT
```

Esto le dice a Java que use el almacen de certificados de Windows. Asi se evita el error:
`PKIX path building failed`.

## Por que esta configurado asi
1) El plugin de Serenity se aplica con el bloque `plugins {}` (forma moderna de Gradle).
2) `settings.gradle` define repositorios de plugins para Gradle, por compatibilidad futura.
3) `junit5Version` se ajusto a una version real (`5.10.2`) para que Maven Central la pueda descargar.
4) El wrapper usa Gradle 8.7 por compatibilidad con plugins.

## Ejecutar pruebas
- Ejecutar pruebas (JUnit Platform): `./gradlew test`
- Ver tareas disponibles: `./gradlew tasks`
