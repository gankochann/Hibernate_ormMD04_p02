<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 18/08/2025
  Time: 11:43 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>categories</title>
</head>
<body>
<h1>DANH SACH DANH MUC</h1>
<a href="<%=request.getContextPath()%>/category/init">ADD CATEGORY</a>
<table border="1px">
    <thead>
    <tr>
        <th>ID</th>
        <th>CATENAME</th>
        <th>DESCRIPTION</th>
        <th>STATUS</th>
        <th>HANH DONG</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${list}" var="l">
        <tr>
            <td>${l.id}</td>
            <td>${l.cateName}</td>
            <td>${l.description}</td>
            <td>${l.status}</td>
            <td>
                <a href="<%=request.getContextPath()%>/category/edit?id=${l.id}">EDIT</a>
                <a href="<%=request.getContextPath()%>/category/delete?id=${l.id}" onclick="return confirm('ban co chac muon xoa khong?')">DELETE</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
