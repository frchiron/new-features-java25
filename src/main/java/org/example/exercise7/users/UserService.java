package org.example.exercise7.users;


import module java.base;
import module java.sql;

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

