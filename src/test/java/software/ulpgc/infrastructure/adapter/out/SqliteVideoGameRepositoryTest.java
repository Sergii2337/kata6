package software.ulpgc.infrastructure.adapter.out;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import software.ulpgc.application.exception.VideoGameStorageException;
import software.ulpgc.application.port.out.VideoGameRepository;
import software.ulpgc.infrastructure.adapter.out.memory.InMemoryVideoGameRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SqliteVideoGameRepositoryTest {

    private static final String DATABASE = "jdbc:sqlite:file:db/sqlite/videogames.db?mode=ro";
    private static final String MISSING_DATABASE = "jdbc:sqlite:file:db/sqlite/missing.db?mode=ro";

    @ParameterizedTest
    @ValueSource(strings = {"RPG", "Platform", "Puzzle", "Adventure", "Racing", "' OR '1'='1"})
    void returnsTheSameGamesAsTheMemoryRepository(String genre) {
        VideoGameRepository sqlite = new SqliteVideoGameRepository(DATABASE);
        VideoGameRepository memory = new InMemoryVideoGameRepository();

        assertEquals(memory.findByGenre(genre), sqlite.findByGenre(genre));
    }

    @Test
    void missingDatabaseIsAnError() {
        VideoGameRepository repository = new SqliteVideoGameRepository(MISSING_DATABASE);

        assertThrows(VideoGameStorageException.class, () -> repository.findByGenre("RPG"));
    }
}
