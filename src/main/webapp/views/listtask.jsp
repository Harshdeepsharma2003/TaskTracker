<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head><title>Task List</title></head>
<body>
<h2>Task List</h2>
<a href="${pageContext.request.contextPath}/task/showForm">Add New Task</a>
<br/><br/>

<c:if test="${empty tasks}">
    <p>No tasks found. <a href="${pageContext.request.contextPath}/task/showForm">Add your first task!</a></p>
</c:if>

<c:if test="${not empty tasks}">
    <table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <th>Title</th>
            <th>Description</th>
            <th>Priority</th>
            <th>Status</th>
            <th>Due Date</th>
            <th>Action</th>
        </tr>
        <c:forEach var="task" items="${tasks}">
            <tr>
                <td>${task.title}</td>
                <td>${task.description}</td>
                <td>${task.priority}</td>
                <td>${task.status}</td>
                <td>
                    <c:if test="${not empty task.dueDate}">
                        <fmt:formatDate value="${task.dueDate}" pattern="yyyy-MM-dd"/>
                    </c:if>
                </td>
                <td>
                    <a href="${pageContext.request.contextPath}/task/delete?taskId=${task.id}"
                       onclick="return confirm('Are you sure you want to delete this task?')">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</c:if>
</body>
</html>