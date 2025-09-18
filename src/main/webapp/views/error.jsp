<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head><title>Error</title></head>
<body>
<h2>An Error Occurred</h2>
<p style="color: red;">${error}</p>
<a href="${pageContext.request.contextPath}/task/list">Try Again</a>
<br/>
<a href="${pageContext.request.contextPath}/debug">Debug Info</a>
</body>
</html>