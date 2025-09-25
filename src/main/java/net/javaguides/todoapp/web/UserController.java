package net.javaguides.todoapp.web;

import java.io.IOException;

// --- Corrected Jakarta Imports ---
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
// ---------------------------------

import net.javaguides.todoapp.dao.UserDao;
import net.javaguides.todoapp.dao.UserDaoImpl;
import net.javaguides.todoapp.model.User;

@WebServlet({"/register", "/UserServlet"})
public class UserController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDao userDao;

    public void init() {
        // NOTE: In a complete application, you would initialize an implementation of UserDao here,
        // like 'userDao = new UserDaoImpl();'
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Displays the registration form (register.jsp)
        RequestDispatcher dispatcher = request.getRequestDispatcher("register/register.jsp");
        dispatcher.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = new User(firstName, lastName, username, password);

        try {
            userDao = new UserDaoImpl();
            // NOTE: You must implement the UserDAO logic to register the user in the database.
             userDao.registerUser(user);

            // Redirect the user to the login page upon successful submission
            response.sendRedirect("login/login.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            // Redirect to an error page if the database insertion fails
            response.sendRedirect("Error.jsp");
        }
    }
}