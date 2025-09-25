<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%-- Include the common header --%>
<%@ include file="../common/header.jsp"%>


<%



%>
<div class="container my-5">
    <h3 class="text-center">Welcome, <c:out value="${username}" />!</h3>
    <hr>

    <%-- Button to navigate to the 'New Todo' form --%>
    <a href="<%=request.getContextPath()%>/new" class="btn btn-success mb-3">Add New Todo</a>

    <div class="card">
        <div class="card-body">
            <table class="table table-striped table-bordered">
                <thead class="thead-dark">
                    <tr>
                        <th>Title</th>
                        <th>Description</th>
                        <th>Target Date</th>
                        <th>Is Done?</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <%-- JSTL <c:forEach> iterates over the list of todos passed from the controller --%>
                    <c:forEach var="todo" items="${listTodo}">
                        <tr>
                            <td><c:out value="${todo.title}" /></td>
                            <td><c:out value="${todo.description}" /></td>

                            <%-- Format the LocalDate object for display --%>
                            <td><fmt:formatDate pattern='yyyy-MM-dd' value='${todo.targetDate}' /></td>

                            <td>
                                <c:choose>
                                    <c:when test="${todo.status == true}">
                                        <span class="badge badge-success">YES</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge badge-warning">NO</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <%-- Links to trigger controller actions with the todo ID --%>
                                <a href="edit?id=<c:out value='${todo.id}' />" class="btn btn-sm btn-info">Edit</a>
                                <a href="delete?id=<c:out value='${todo.id}' />" class="btn btn-sm btn-danger"
                                   onclick="return confirm('Are you sure you want to delete this Todo?');">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>

<%-- Include the common footer --%>
<%@ include file="../common/footer.jsp"%>