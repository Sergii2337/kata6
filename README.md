# Kata 6 - Persistencia con SQLite

## Objetivo

Esta aplicación lee videojuegos de una base de datos SQLite, busca los de un género y muestra un resumen: cuáles son, cuántos hay y su nota media.

La idea principal es que solo una clase sepa que existe SQLite. El resto del programa trabaja con videojuegos y con una interfaz, así que se puede cambiar la base de datos por otro almacenamiento sin tocar el dominio ni el caso de uso.

## Vídeo explicativo

PENDIENTE: enlace al vídeo (máximo 7 minutos)

## Dependencias y versión de JDK

- JDK 27
- Maven, que gestiona la compilación y descarga las dependencias a través del pom.xml
- IntelliJ IDEA Community
- sqlite-jdbc 3.55.0.0, el driver que permite a Java abrir una base SQLite
- slf4j-simple 2.0.20, para los mensajes internos del driver
- JUnit 6.1.3, solo para las pruebas

No hay que instalar SQLite: el driver lo lleva incluido.

## Cómo compilar y ejecutar

1. Abrir la carpeta del proyecto en IntelliJ IDEA.
2. Esperar a que IntelliJ cargue el proyecto Maven y descargue las dependencias.
3. Abrir src/main/java/software/ulpgc/Main.java.
4. Ejecutar con Shift + F10 o con el botón verde que aparece junto al método main.

La ruta de la base es relativa, así que el programa debe ejecutarse desde la carpeta del proyecto, que es lo que hace IntelliJ por defecto.

Con el JDK 27 aparecen al principio unas líneas de WARNING del driver de SQLite sobre "restricted method". Son avisos y no afectan al resultado.

El género que se busca está en la constante GENRE de Main.

## Base de datos

La base está incluida en db/sqlite/videogames.db. El script db/sqlite/videogames.sql contiene la misma tabla y los mismos datos, y sirve para volver a crearla.

Tabla video_games:

| Columna | Tipo | Contenido |
| --- | --- | --- |
| id | INTEGER | Clave primaria |
| title | TEXT | Título |
| genre | TEXT | Género |
| year | INTEGER | Año |
| rating | REAL | Nota, sobre 10 |

Tiene 8 videojuegos de 4 géneros: RPG, Platform, Puzzle y Adventure. Las notas son datos de ejemplo.

## Consulta y resultado

```sql
SELECT title, year, rating FROM video_games WHERE genre = ? ORDER BY id
```

Resultado con el género RPG:

```
Genre: RPG
- The Witcher 3: Wild Hunt (2015): 9.5
- Elden Ring (2022): 9.3
- Final Fantasy VII (1997): 9.1
Games: 3
Average rating: 9.30
```

## Estructura

```
kata6/
├── pom.xml
├── README.md
├── .gitignore
├── db/sqlite/
│   ├── videogames.db
│   └── videogames.sql
└── src/
    ├── main/java/software/ulpgc/
    │   ├── domain/
    │   │   └── VideoGame.java
    │   ├── application/
    │   │   ├── GenreSummary.java
    │   │   ├── exception/
    │   │   │   └── VideoGameStorageException.java
    │   │   ├── port/
    │   │   │   ├── in/
    │   │   │   │   └── SummarizeGenre.java
    │   │   │   └── out/
    │   │   │       └── VideoGameRepository.java
    │   │   └── usecase/
    │   │       └── SummarizeGenreUseCase.java
    │   ├── infrastructure/adapter/out/
    │   │   ├── SqliteVideoGameRepository.java
    │   │   └── memory/
    │   │       └── InMemoryVideoGameRepository.java
    │   └── Main.java
    └── test/java/software/ulpgc/
        ├── application/usecase/
        │   └── SummarizeGenreUseCaseTest.java
        └── infrastructure/adapter/out/
            └── SqliteVideoGameRepositoryTest.java
```

### Clases

- VideoGame: record con el título, el género, el año y la nota de un videojuego.
- GenreSummary: record con el género, sus videojuegos y la nota media.
- SummarizeGenre: interfaz con la operación que ofrece la aplicación. Es el puerto de entrada.
- SummarizeGenreUseCase: pide los videojuegos de un género al repositorio y calcula la nota media.
- VideoGameRepository: interfaz con lo que el caso de uso necesita, los videojuegos de un género. Es el puerto de salida.
- SqliteVideoGameRepository: implementa VideoGameRepository leyendo de la base de datos. Es el adaptador de SQLite.
- InMemoryVideoGameRepository: implementa VideoGameRepository con una lista en memoria que tiene los mismos datos. Es el segundo adaptador.
- VideoGameStorageException: el error que se lanza cuando no se pueden leer los videojuegos.
- Main: elige el adaptador, lo conecta con el caso de uso y muestra el resultado o el error.

### Decisiones de diseño

- Connection, PreparedStatement, ResultSet y SQLException solo aparecen en SqliteVideoGameRepository. De esa clase salen objetos VideoGame, nunca un ResultSet.
- El género se pasa con un parámetro (?) y no se pega al texto de la consulta, para evitar la inyección SQL.
- La conexión, la consulta y el resultado se abren con try-with-resources, así que se cierran siempre, también si hay un error.
- Una SQLException se convierte en VideoGameStorageException, con un mensaje y el error original. No se devuelve una lista vacía, porque parecería que no hay videojuegos.
- La base se abre en modo de solo lectura (mode=ro). Sin eso, si el archivo no existe, SQLite crea uno vacío.

### Cambiar de almacenamiento

En Main basta con cambiar la línea que crea el repositorio, y su import:

```java
VideoGameRepository repository = new InMemoryVideoGameRepository();
```

Para usar otro almacenamiento habría que escribir otra clase que implemente VideoGameRepository. El dominio y el caso de uso no cambian.

## Verificación

### Pruebas automatizadas

Se ejecutan con el botón verde que aparece junto al nombre de cada clase de prueba, o con mvn test.

| Prueba | Qué demuestra |
| --- | --- |
| summaryHasTheGamesAndTheirAverageRating | El resumen contiene los videojuegos y su nota media |
| genreWithoutGamesHasAnEmptySummary | Un género sin videojuegos da un resumen vacío |
| returnsTheSameGamesAsTheMemoryRepository | SQLite y memoria devuelven lo mismo en los 4 géneros, en uno que no existe y con un texto de inyección SQL |
| missingDatabaseIsAnError | Si la base no existe, se lanza VideoGameStorageException |

### Comprobaciones manuales

- Consulta contra la base incluida: muestra el resultado del apartado "Consulta y resultado".
- Mismo programa con InMemoryVideoGameRepository: muestra el mismo resultado.
- Base renombrada temporalmente: el programa muestra este error y no crea ningún archivo.

```
Error: Could not read the video games: [SQLITE_CANTOPEN] Unable to open the database file (unable to open database file)
```

Al devolver su nombre a la base, vuelve a funcionar.

## Flujo Git y GitHub

- master: versión final que funciona.
- develop: rama donde se trabaja. Solo se pasa a master cuando todo funciona.
- repetition-1, repetition-2, repetition-3: una rama por repetición, creada al terminarla, con el estado del código en ese momento.

Los commits de cada repetición empiezan por su número (por ejemplo, "Repetition 1: ...").

## Repeticiones de la kata

- Repetición 1 (01/01/2027): videojuegos de un género leídos desde SQLite, con un segundo adaptador en memoria.
- Repetición 2: PENDIENTE
- Repetición 3: PENDIENTE

## Uso de IA

He usado Claude (Anthropic) como apoyo en esta repetición. Esto es lo que ha hecho la IA:

- Hizo el Main, las pruebas y este README.
- Me explicó cómo leer de SQLite con JDBC.
- Ejecutó el programa y las pruebas.
