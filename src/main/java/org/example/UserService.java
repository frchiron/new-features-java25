package org.example;


// ❌ Imports verbeux et nombreux
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.sql.DataSource;

public class UserService {

    public List<User> loadUsersFromFile(String filename) throws IOException {
        Path path = Paths.get(filename);
        return Files.readAllLines(path).stream()
                .map(this::parseUser)
                .collect(Collectors.toList());
    }

    public Optional<User> findUserById(int id) throws SQLException {
        Connection conn = DriverManager.getConnection("jdbc:h2:mem:test");
        PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM users WHERE id = ?"
        );
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return Optional.of(mapResultSetToUser(rs));
        }
        return Optional.empty();
    }

    public int calculateAge(LocalDate birthDate) {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    private User parseUser(String line) {
        // Implementation
        return null;
    }

    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        // Implementation
        return null;
    }
}

record User(int id, String name, LocalDate birthDate) {}