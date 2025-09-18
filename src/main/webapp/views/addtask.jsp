<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head><title>Add Task</title></head>
<body>
<h2>Add Task</h2>
<form action="${pageContext.request.contextPath}/task/saveTask" method="post">
    Title: <input type="text" name="title" required/><br/><br/>
    Description: <textarea name="description" rows="3" cols="30"></textarea><br/><br/>
    Due Date: <input type="date" name="dueDate"/><br/><br/>
    Priority:
    <select name="priority">
        <option value="HIGH">HIGH</option>
        <option value="MEDIUM">MEDIUM</option>
        <option value="LOW">LOW</option>
    </select><br/><br/>
    Status:
    <select name="status">
        <option value="PENDING">PENDING</option>
        <option value="DONE">DONE</option>
    </select><br/><br/>
    <input type="submit" value="Save"/>
    <a href="${pageContext.request.contextPath}/task/list">Cancel</a>
</form>
</body>
</html>