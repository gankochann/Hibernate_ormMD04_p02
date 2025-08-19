<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 19/08/2025
  Time: 8:39 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>book</title>
</head>
<body>

<a href="<%=request.getContextPath()%>/book/init">ADD BOOK</a><br>
<h1>DANH SACH BOOKS</h1>
<table border="1px">
    <thead>
    <tr>
        <th>ID</th>
        <th>AUTHOR</th>
        <th>PRICE</th>
        <th>TITLE</th>
        <th>CATEGORY_ID</th>
        <th>HANH DONG</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${listBook}" var="book">
        <tr>
            <td>${book.id}</td>
            <td>${book.author}</td>
            <td>${book.price}</td>
            <td>${book.title}</td>
            <td>${book.category}</td>
            <td>
                <a href="<%=request.getContextPath()%>/book/edit?id=${book.id}" >EDIT</a>
                <a href="<%=request.getContextPath()%>/book/delete?id=${book.id}" onclick="return confirm('ban co chac muon xoa khong?')">DELETE</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
