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

## Estado y repeticiones

La raíz de `develop` contiene un proyecto base preparado con asistencia para estudiar la kata. No es todavía la versión final de entrega: faltan las repeticiones personales de Miguel en sesiones separadas, con registro de tiempo, errores, atajos y ayuda recibida.

Cuando se realicen, se enlazarán aquí como `repeticiones-personales/01`, `02` y `03`. La integración en `main` se hará al cerrar la kata, tras el vídeo y la clonación limpia final.

## Verificación

El proyecto base de la raíz pasó sus pruebas con JDK 17 según la verificación registrada al prepararlo. La verificación final se repetirá desde una clonación limpia antes de integrar en `main`.

## Vídeo

Pendiente de grabar y enlazar un vídeo propio de hasta 7 minutos.
