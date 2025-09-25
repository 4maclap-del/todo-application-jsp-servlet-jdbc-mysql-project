package net.javaguides.todoapp.dao;




import java.sql.SQLException;
import net.javaguides.todoapp.model.User;

public interface UserDao {

     void registerUser(User user) throws SQLException;
}