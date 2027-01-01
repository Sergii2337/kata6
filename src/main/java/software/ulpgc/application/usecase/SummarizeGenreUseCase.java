package software.ulpgc.application.usecase;

import software.ulpgc.application.GenreSummary;
import software.ulpgc.application.port.in.SummarizeGenre;
import software.ulpgc.application.port.out.VideoGameRepository;
import software.ulpgc.domain.VideoGame;

import java.util.List;

public class SummarizeGenreUseCase implements SummarizeGenre {

    private final VideoGameRepository repository;

    public SummarizeGenreUseCase(VideoGameRepository repository) {
        this.repository = repository;
    }

    @Override
    public GenreSummary summarize(String genre) {
        List<VideoGame> games = repository.findByGenre(genre);
        return new GenreSummary(genre, games, averageRating(games));
    }

    private double averageRating(List<VideoGame> games) {
        return games.stream().mapToDouble(VideoGame::rating).average().orElse(0);
    }
}
