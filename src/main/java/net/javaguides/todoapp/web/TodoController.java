package net.javaguides.todoapp.web;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

// --- Corrected Jakarta Imports ---
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
// ---------------------------------

import net.javaguides.todoapp.dao.TodoDao;
import net.javaguides.todoapp.dao.TodoDaoImpl;
import net.javaguides.todoapp.model.Todo;

@WebServlet({"/list", "/new", "/insert", "/delete", "/edit", "/update"})
@MultipartConfig
public class TodoController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private TodoDao todoDAO;

    public void init() {
        todoDAO = new TodoDaoImpl();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();

        try {
            switch (action) {
                case "/new":
                    showNewForm(request, response);
                    break;
                case "/insert":
                    insertTodo(request, response);
                    break;
                case "/delete":
                    deleteTodo(request, response);
                    break;
                case "/edit":
                    showEditForm(request, response);
                    break;
                case "/update":
                    updateTodo(request, response);
                    break;
                case "/list":
                    listTodo(request, response);
                    break;
                default:
                    listTodo(request, response);
                    break;
            }
            // Catch blocks must handle both SQLException (from code throwing it)
            // and RuntimeException (from JDBCUtils/DAO failing the connection)
        } catch (SQLException ex) {
            throw new ServletException(ex);
        } catch (RuntimeException ex) {
            // FIX: Catch RuntimeException for database connection failures
            ex.printStackTrace();
            // Redirect to a generic error page, or forward to the provided Error.jsp
            try {
                request.setAttribute("errorMessage", "A critical server error occurred (Database Failure). Check server logs.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/Error.jsp");
                dispatcher.forward(request, response);
            } catch (Exception e) {
                throw new ServletException("Failed to display error page.", e);
            }
        }
    }

    private void listTodo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {

        // FIX: Get username and pass it to the DAO
        String username = (String) request.getSession().getAttribute("username");

        // Ensure username is not null before proceeding (prevents NullPointerException if session expired)
        if (username == null) {
            // Redirect to login if session has expired
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        List < Todo > listTodo = todoDAO.selectAllTodos(username);
        request.setAttribute("listTodo", listTodo);
        RequestDispatcher dispatcher = request.getRequestDispatcher("todo/todo-list.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Todo newTodo = new Todo();
        request.setAttribute("todo", newTodo);
        RequestDispatcher dispatcher = request.getRequestDispatcher("todo/todo-form.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Todo existingTodo = todoDAO.selectTodo(id);
        RequestDispatcher dispatcher = request.getRequestDispatcher("todo/todo-form.jsp");
        request.setAttribute("todo", existingTodo);
        dispatcher.forward(request, response);
    }

    private void insertTodo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String title = request.getParameter("title");
        String username = (String) request.getSession().getAttribute("username"); // Get username from session
        String description = request.getParameter("description");

        // Handle targetDate, ensure it's not null before parsing
        LocalDate targetDate = LocalDate.parse(request.getParameter("targetDate"));

        boolean isDone = Boolean.parseBoolean(request.getParameter("isDone"));

        Todo newTodo = new Todo(title, username, description, targetDate, isDone);
        todoDAO.insertTodo(newTodo);

        // FIX: Redirect to the /list servlet mapping
        response.sendRedirect("list");
    }

    private void updateTodo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String title = request.getParameter("title");
        String username = (String) request.getSession().getAttribute("username"); // Get username from session
        String description = request.getParameter("description");
        LocalDate targetDate = LocalDate.parse(request.getParameter("targetDate"));
        boolean isDone = Boolean.parseBoolean(request.getParameter("isDone"));

        Todo todo = new Todo((long) id, title, username, description, targetDate, isDone);
        todoDAO.updateTodo(todo);

        // FIX: Redirect to the /list servlet mapping
        response.sendRedirect("list");
    }

    private void deleteTodo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        todoDAO.deleteTodo(id);
        response.sendRedirect("list");
    }
}