# Kata 6 · Persistencia SQLite

Consultar libros desde SQLite o memoria mediante el mismo puerto.

## Entorno

JDK 17 y Maven 3.9 o compatible. Abre `pom.xml` en IntelliJ IDEA y selecciona JDK 17.

## Compilar y ejecutar

```powershell
mvn clean test
mvn exec:java
```

La clase de entrada es `software.ulpgc.katas.Main`.

## Ejecución
`mvn exec:java` crea kata6.db a partir de schema.sql si no existe y consulta desde el año 2000.
Para elegir fichero y año usa `mvn exec:java -Dexec.args="biblioteca.db 2010"`.
SqliteBooks usa una consulta parametrizada y abre una base existente en modo lectura.
MemoryBooks implementa el mismo puerto. La prueba compara ambos adaptadores y comprueba una base ausente.

## Estructura

- `src/main/java` contiene `Book`, `BookReport`, `BookRepository`, `DatabaseSetup`, `Main`, `MemoryBooks`, `SqliteBooks`.
- `src/main/resources` contiene los datos de ejemplo cuando se necesitan.
- `src/test/java` contiene las pruebas JUnit.

## Estado

Proyecto base en `develop` para preparar la kata. Aún faltan mis repeticiones personales, el vídeo y la verificación final desde una clonación limpia antes de pasar a `main`.

## Verificación

Probado con JDK 17 ejecutando `mvn clean test` y `mvn exec:java`.

## Vídeo

Pendiente de grabar y enlazar.
