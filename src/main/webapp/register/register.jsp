<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%-- Include the common header for consistent layout and CSS --%>
<%@ include file="../common/header.jsp" %>

<div class="container col-md-5">
    <div class="card">
        <div class="card-body">
            <h3 class="text-center">Register New User</h3>
            <hr>

            <%--
                The form's action is set to 'register', which will map to a User or Registration Controller servlet.
                The method is POST to send sensitive data.
            --%>
            <form action="<%=request.getContextPath()%>/register" method="post">

                <fieldset class="form-group">
                    <label>First Name</label>
                    <input type="text"
                           class="form-control"
                           name="firstName"
                           required="required">
                </fieldset>

                <fieldset class="form-group">
                    <label>Last Name</label>
                    <input type="text"
                           class="form-control"
                           name="lastName"
                           required="required">
                </fieldset>

                <fieldset class="form-group">
                    <label>Username</label>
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

                <button type="submit" class="btn btn-success">Register</button>
            </form>

            <div class="mt-3">
                <a href="<%=request.getContextPath()%>/login">Already have an account? Login here.</a>
            </div>
        </div>
    </div>
</div>

<%-- Include the common footer for closing tags and JavaScript --%>
<%@ include file="../common/footer.jsp" %>