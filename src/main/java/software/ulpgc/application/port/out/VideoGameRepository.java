package software.ulpgc.application.port.out;

import software.ulpgc.domain.VideoGame;

import java.util.List;

public interface VideoGameRepository {
    List<VideoGame> findByGenre(String genre);
}
