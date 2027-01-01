package software.ulpgc.application;

import software.ulpgc.domain.VideoGame;

import java.util.List;

public record GenreSummary(String genre, List<VideoGame> games, double averageRating) {
}
