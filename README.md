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

## Repeticiones

`repeticiones/01` y `repeticiones/02` son proyectos Maven independientes.
La versión final está en la raíz. Las variantes se prepararon con asistencia.
Para verificar una variante, entra en su carpeta y ejecuta `mvn clean test`.

## Verificación

La versión raíz pasó 2 pruebas con JDK 17. También se verificaron las dos variantes.

## Vídeo

Pendiente de grabar y enlazar un vídeo propio de hasta 7 minutos.
