package software.ulpgc.infrastructure.adapter.out;

import software.ulpgc.application.exception.VideoGameStorageException;
import software.ulpgc.application.port.out.VideoGameRepository;
import software.ulpgc.domain.VideoGame;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SqliteVideoGameRepository implements VideoGameRepository {

    private final String route;
    private final String consult = "SELECT title, year, rating FROM video_games WHERE genre = ? ORDER BY id";

    public SqliteVideoGameRepository(String route) {
        this.route = route;
    }

    @Override
    public List<VideoGame> findByGenre(String genre) {
        try (Connection connection = DriverManager.getConnection(route);
             PreparedStatement statement = connection.prepareStatement(consult)) {
            statement.setString(1, genre);
            try (ResultSet rs = statement.executeQuery()) {
                List<VideoGame> games = new ArrayList<>();
                while (rs.next()) {
                    games.add(readVideoGame(rs, genre));
                }
                return games;
            }
        } catch (SQLException e) {
            throw new VideoGameStorageException("Could not read the video games: " + e.getMessage(), e);
        }
    }

    private VideoGame readVideoGame(ResultSet rs, String genre) throws SQLException {
        return new VideoGame(rs.getString("title"), genre, rs.getInt("year"), rs.getDouble("rating"));
    }
}
