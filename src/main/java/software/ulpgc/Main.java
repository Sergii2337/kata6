package software.ulpgc;

import software.ulpgc.application.GenreSummary;
import software.ulpgc.application.exception.VideoGameStorageException;
import software.ulpgc.application.port.in.SummarizeGenre;
import software.ulpgc.application.port.out.VideoGameRepository;
import software.ulpgc.application.usecase.SummarizeGenreUseCase;
import software.ulpgc.domain.VideoGame;
import software.ulpgc.infrastructure.adapter.out.SqliteVideoGameRepository;

import java.util.Locale;

public class Main {

    private static final String DATABASE = "jdbc:sqlite:file:db/sqlite/videogames.db?mode=ro";
    private static final String GENRE = "RPG";

    static void main(String[] args) {
        VideoGameRepository repository = new SqliteVideoGameRepository(DATABASE);
        SummarizeGenre summarizeGenre = new SummarizeGenreUseCase(repository);

        try {
            show(summarizeGenre.summarize(GENRE));
        } catch (VideoGameStorageException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void show(GenreSummary summary) {
        if (summary.games().isEmpty()) {
            System.out.println("There are no games of genre " + summary.genre());
            return;
        }
        System.out.println("Genre: " + summary.genre());
        for (VideoGame game : summary.games()) {
            System.out.println("- " + game.title() + " (" + game.year() + "): " + game.rating());
        }
        System.out.println("Games: " + summary.games().size());
        System.out.println(String.format(Locale.US, "Average rating: %.2f", summary.averageRating()));
    }
}
