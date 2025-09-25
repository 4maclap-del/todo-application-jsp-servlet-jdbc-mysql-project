package net.javaguides.todoapp.dao;




import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import net.javaguides.todoapp.model.User;
import net.javaguides.todoapp.utils.JDBCUtils;

// NOTE: This class implements UserDAO, assuming you defined an interface
// If UserDao is a concrete class, just remove 'implements UserDao'
public class UserDaoImpl implements UserDao {

    private static final String INSERT_USERS_SQL = "INSERT INTO users" +
            " (first_name, last_name, username, password) VALUES " +
            " (?, ?, ?, ?);";

    public UserDaoImpl() {
        // Constructor
    }

    // This method handles saving a new user to the database
    @Override
    public void registerUser(User user) {
        int result = 0;

        // JDBCUtils.getConnection() will throw a RuntimeException if the connection fails
        try (Connection connection = JDBCUtils.getConnection();
             // Step 2: Create a statement using the connection object
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USERS_SQL)) {

            preparedStatement.setString(1, user.getFirstName());
            preparedStatement.setString(2, user.getLastName());
            preparedStatement.setString(3, user.getUsername());
            preparedStatement.setString(4, user.getPassword());

            System.out.println(preparedStatement);

            // Step 3: Execute the query
            result = preparedStatement.executeUpdate();

        } catch (SQLException e) {
            // Step 4: Handle potential SQL exceptions (e.g., duplicate username)
            JDBCUtils.printSQLException(e);
            throw new RuntimeException("Error registering new user.", e);
        }
    }
}