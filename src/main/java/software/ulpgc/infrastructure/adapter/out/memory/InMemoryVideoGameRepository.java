package software.ulpgc.infrastructure.adapter.out.memory;

import software.ulpgc.application.port.out.VideoGameRepository;
import software.ulpgc.domain.VideoGame;

import java.util.List;

public class InMemoryVideoGameRepository implements VideoGameRepository {

    private final List<VideoGame> games = List.of(
            new VideoGame("The Witcher 3: Wild Hunt", "RPG", 2015, 9.5),
            new VideoGame("Super Mario Odyssey", "Platform", 2017, 9.4),
            new VideoGame("Elden Ring", "RPG", 2022, 9.3),
            new VideoGame("Portal 2", "Puzzle", 2011, 9.2),
            new VideoGame("Hollow Knight", "Platform", 2017, 9.0),
            new VideoGame("Final Fantasy VII", "RPG", 1997, 9.1),
            new VideoGame("The Legend of Zelda: Breath of the Wild", "Adventure", 2017, 9.7),
            new VideoGame("Celeste", "Platform", 2018, 8.9)
    );

    @Override
    public List<VideoGame> findByGenre(String genre) {
        return games.stream()
                .filter(game -> game.genre().equals(genre))
                .toList();
    }
}
