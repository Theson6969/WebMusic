<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head><title>Đăng ký</title></head>
<body>
<h2>Đăng ký tài khoản</h2>
<form action="register" method="post">
    Username: <input type="text" name="username" required /><br/>
    Password: <input type="password" name="password" required /><br/>
    Email: <input type="email" name="email" /><br/>
    <button type="submit">Đăng ký</button>
</form>
<c:if test="${param.registered == 1}">
    <p style="color:green;">Đăng ký thành công, vui lòng đăng nhập!</p>
</c:if>
</body>
</html>