<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%-- Include the common header to maintain site structure --%>
<%@ include file="../common/header.jsp" %>

<div class="container col-md-5">
    <div class="card">
        <div class="card-body">
            <h2 class="text-danger">Oops! Something went wrong.</h2>
            <hr>

            <p>We're sorry, an unexpected error occurred. Please try again later.</p>

            <%-- Optional: You can display specific error details if they are set in the request scope --%>
            <c:if test="${requestScope['javax.servlet.error.message'] != null}">
                <p><strong>Details:</strong> <c:out value="${requestScope['javax.servlet.error.message']}" /></p>
            </c:if>

            <a href="<%=request.getContextPath()%>/list" class="btn btn-primary mt-3">Go to Home</a>
        </div>
    </div>
</div>

<%-- Include the common footer --%>
<%@ include file="../common/footer.jsp" %>