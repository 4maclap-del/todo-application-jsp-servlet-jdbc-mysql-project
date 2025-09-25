<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%-- Include the common header for consistent layout and CSS --%>
<%@ include file="../common/header.jsp" %>

<div class="container col-md-5">
    <div class="card">
        <div class="card-body">

            <%-- Display error message if it exists (from LoginController failure) --%>
            <c:if test="${errorMessage != null}">
                <div class="alert alert-danger" role="alert">
                    ${errorMessage}
                </div>
            </c:if>

            <h3 class="text-center">Login</h3>
            <hr>

            <%--
                The form's action is set to 'login', which maps to the LoginController servlet.
                The method is POST to send sensitive data.
            --%>
            <form action="<%=request.getContextPath()%>/login" method="post">

                <fieldset class="form-group">
                    <label>User Name</label>
                    <input type="text"
                           class="form-control"
                           name="username"
                           required="required">
                </fieldset>

                <fieldset class="form-group">
                    <label>Password</label>
                    <input type="password"
                           class="form-control"
                           name="password"
                           required="required">
                </fieldset>

                <button type="submit" class="btn btn-success">Login</button>
            </form>

            <div class="mt-3">
                <a href="<%=request.getContextPath()%>/register">New user? Register here.</a>
            </div>

        </div>
    </div>
</div>

<%-- Include the common footer for closing tags and JavaScript --%>
<%@ include file="../common/footer.jsp" %>