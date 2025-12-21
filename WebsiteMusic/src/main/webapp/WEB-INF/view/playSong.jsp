<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head><title>Phát nhạc</title></head>
<body>
<h2>${song.title} - ${song.artist}</h2>
<audio controls autoplay>
    <source src="${song.filePath}" type="audio/mpeg"/>
    Trình duyệt không hỗ trợ phát nhạc.
</audio>
<br/>
<a href="home">Quay lại Trang chủ</a>
</body>
</html>