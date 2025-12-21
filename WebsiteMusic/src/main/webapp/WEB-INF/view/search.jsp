<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head><title>Kết quả tìm kiếm</title></head>
<body>
<h2>Kết quả tìm kiếm cho: "${param.q}"</h2>
<ul>
<c:forEach var="song" items="${results}">
    <li>
        <a href="playSong?id=${song.id}">
            ${song.title} - ${song.artist}
        </a>
    </li>
</c:forEach>
</ul>
<a href="home">Quay lại Trang chủ</a>
</body>
</html>