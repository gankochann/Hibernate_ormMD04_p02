<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1>CHAO MUNG BAN DEN VOI TRANG QUAN LY</h1>
<a href="<%=request.getContextPath()%>/category/findall">CATEGORY MANAGEMENT</a>
<hr>
<a href="<%=request.getContextPath()%>/book/findall">BOOK MANAGEMENT</a>
</body>
</html>