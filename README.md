# Kata 6 · Persistencia con SQLite

Consultar entidades `Book` desde SQLite o desde memoria usando el mismo puerto de salida `BookRepository`.

## Objetivo

- Definir un puerto de repositorio (`BookRepository`) desacoplado de SQLite y `ResultSet`.
- Implementar un adaptador `SqliteBooks` con consulta parametrizada (`PreparedStatement`), gestión explícita de `SQLException` y cierre de recursos con `try-with-resources`.
- Incluir un segundo adaptador en memoria (`MemoryBooks`) para demostrar que la lógica de aplicación no cambia al sustituir la persistencia.
- Versionar el script `schema.sql` en lugar de ficheros `.db` binarios.

## Entorno y dependencias

- JDK 17 (`ms-17`).
- Maven 3.9 o compatible.
- `org.xerial:sqlite-jdbc:3.46.1.0`
- `org.junit.jupiter:junit-jupiter:5.11.4` (scope `test`)

## Compilar y ejecutar

```powershell
mvn clean test
mvn exec:java
mvn exec:java -Dexec.args="biblioteca.db 2010"
```

Clase principal: `software.ulpgc.katas.Main`. Si el fichero `.db` no existe, `DatabaseSetup` lo crea a partir de `src/main/resources/schema.sql`. Los ficheros `*.db` están excluidos en `.gitignore`.

## Estructura

- `src/main/java/software/ulpgc/katas/Book.java` — modelo de dominio.
- `src/main/java/software/ulpgc/katas/BookRepository.java` — puerto de salida.
- `src/main/java/software/ulpgc/katas/BookReport.java` — lógica que depende solo del puerto.
- `src/main/java/software/ulpgc/katas/DatabaseSetup.java` — inicialización desde `schema.sql`.
- `src/main/java/software/ulpgc/katas/SqliteBooks.java` — adaptador SQLite en modo lectura (`mode=ro`) y consulta parametrizada.
- `src/main/java/software/ulpgc/katas/MemoryBooks.java` — adaptador en memoria.
- `src/main/java/software/ulpgc/katas/Main.java` — punto de entrada.
- `src/main/resources/schema.sql` — esquema y datos semilla.
- `src/test/java/software/ulpgc/katas/SqliteBooksTest.java` — pruebas con `@TempDir`.

## Verificación

- `mvn clean test` compara `SqliteBooks` y `MemoryBooks` para distintos filtros de año, comprueba un filtro sin resultados, una base de datos ausente y un fichero corrupto.

## Repeticiones

- Pendiente registrar las tres repeticiones personales en sesiones separadas.

## Vídeo

- Pendiente de grabar y enlazar (máximo 7 minutos).
