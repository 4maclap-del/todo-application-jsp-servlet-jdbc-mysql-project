<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<%-- Include the common header --%>
<%@ include file="../common/header.jsp"%>

<div class="container col-md-5">
    <div class="card">
        <div class="card-body">

            <%-- Determine if we are editing an existing todo (ID exists) or creating a new one --%>
            <%-- <c:if test="${todo != null}">
                <form action="update" method="post">
            </c:if> --%>
            <c:if test="${todo != null}">
                <form action="insert" method="post">
            </c:if>

                <%--
                    If editing, include a hidden field for the ID.
                    The ID is needed to find the record in the database during the update process.
                --%>
                <c:if test="${todo != null}">
                    <input type="hidden" name="id" value="<c:out value='${todo.id}' />" />
                </c:if>

                <h2 class="text-center">
                    <c:if test="${todo != null}">
                        Edit Todo
                    </c:if>
                    <c:if test="${todo == null}">
                        Add New Todo
                    </c:if>
                </h2>
                <hr>

                <%-- Title Field --%>
                <fieldset class="form-group">
                    <label>Title</label>
                    <input type="text"
                           value="<c:out value='${todo.title}' />"
                           class="form-control"
                           name="title"
                           required="required"
                    >
                </fieldset>

                <%-- Description Field --%>
                <fieldset class="form-group">
                    <label>Description</label>
                    <input type="text"
                           value="<c:out value='${todo.description}' />"
                           class="form-control"
                           name="description"
                           required="required"
                    >
                </fieldset>

                <%-- Target Date Field --%>
                <fieldset class="form-group">
                    <label>Target Date</label>
                    <input type="date"
                           value="<c:out value='${todo.targetDate}' />"
                           class="form-control"
                           name="targetDate"
                           required="required"
                    >
                </fieldset>

                <%-- Status Field (Is Done?) --%>
                <fieldset class="form-group">
                    <label>Is Completed?</label>
                    <select name="isDone" class="form-control">
                        <option value="false" <c:if test="${todo.status == false}">selected</c:if>>No</option>
                        <option value="true" <c:if test="${todo.status == true}">selected</c:if>>Yes</option>
                    </select>
                </fieldset>

                <button type="submit" class="btn btn-success">Save</button>
                <a href="list" class="btn btn-secondary">Cancel</a>
            </form>
        </div>
    </div>
</div>

<%-- Include the common footer --%>
<%@ include file="../common/footer.jsp"%>