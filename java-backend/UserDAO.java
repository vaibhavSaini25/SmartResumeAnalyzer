
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // USER REGISTRATION
    public boolean registerUser(
            String fullName,
            String email,
            char[] password) throws SQLException {

        String sql = "INSERT INTO users "
                   + "(full_name, email, password_hash) "
                   + "VALUES (?, ?, ?)";

        String passwordHash =
                PasswordUtil.hashPassword(password);

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, fullName);
            statement.setString(2, email);
            statement.setString(3, passwordHash);

            int rowsInserted = statement.executeUpdate();

            return rowsInserted == 1;
        }
    }

    // USER LOGIN
    public boolean loginUser(
            String email,
            char[] password) throws SQLException {

        String sql =
                "SELECT password_hash FROM users WHERE email = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    String storedHash =
                            result.getString("password_hash");

                    return PasswordUtil.verifyPassword(
                            password, storedHash);
                }

                return false;
            }
        }
    }

    // GET USER ID USING EMAIL
    public int getUserIdByEmail(String email) throws SQLException {

        String sql = "SELECT user_id FROM users WHERE email = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getInt("user_id");
                }

                return -1;
            }
        }
    }

}
