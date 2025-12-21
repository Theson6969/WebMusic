<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ page import="model.User" %>
<html>
<head><title>Trang chủ</title></head>
<body>
<h2>Xin chào, ${sessionScope.user.username}!</h2>
<a href="logout">Đăng xuất</a>

<h3>Top 10 bài hát mới nhất</h3>
<ul>
<c:forEach var="song" items="${songs}">
    <li>
        <a href="playSong?id=${song.id}">
            ${song.title} - ${song.artist}
        </a>
    </li>
</c:forEach>
</ul>

<form action="search" method="get">
    <input type="text" name="q" placeholder="Tìm kiếm bài hát, ca sĩ, album, playlist"/>
    <button type="submit">Search</button>
</form>

<c:set var="now" value="<%= new java.util.Date() %>" />
<p>Ngày hôm nay: <fmt:formatDate value="${now}" pattern="dd/MM/yyyy HH:mm"/></p>
</body>
</html>