<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Nghe nhạc</title>
</head>
<body>
    <h2>${song.title} - ${song.artist}</h2>

    <audio controls autoplay>
        <source src="${pageContext.request.contextPath}${song.filePath}" type="audio/mpeg">
        Trình duyệt của bạn không hỗ trợ audio.
    </audio>

    <br><a href="${pageContext.request.contextPath}/home">Quay lại trang chủ</a>
</body>
</html>