package software.ulpgc.application.usecase;

import org.junit.jupiter.api.Test;
import software.ulpgc.application.GenreSummary;
import software.ulpgc.domain.VideoGame;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SummarizeGenreUseCaseTest {

    @Test
    void summaryHasTheGamesAndTheirAverageRating() {
        List<VideoGame> games = List.of(
                new VideoGame("First", "RPG", 2000, 8.0),
                new VideoGame("Second", "RPG", 2001, 9.0));

        GenreSummary summary = new SummarizeGenreUseCase(genre -> games).summarize("RPG");

        assertEquals("RPG", summary.genre());
        assertEquals(games, summary.games());
        assertEquals(8.5, summary.averageRating(), 0.001);
    }

    @Test
    void genreWithoutGamesHasAnEmptySummary() {
        GenreSummary summary = new SummarizeGenreUseCase(genre -> List.of()).summarize("Racing");

        assertTrue(summary.games().isEmpty());
        assertEquals(0, summary.averageRating());
    }
}
