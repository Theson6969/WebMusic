<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head><title>Đăng nhập</title></head>
<body>
<h2>Đăng nhập</h2>
<form action="login" method="post">
    Username: <input type="text" name="username" required /><br/>
    Password: <input type="password" name="password" required /><br/>
    <button type="submit">Đăng nhập</button>
</form>
<c:if test="${param.error == '1'}">
    <p style="color:red;">Sai tên đăng nhập hoặc mật khẩu!</p>
</c:if>
<c:if test="${param.auth == 'required'}">
    <p style="color:red;">Bạn cần đăng nhập để tiếp tục.</p>
</c:if>
</body>
</html></html>