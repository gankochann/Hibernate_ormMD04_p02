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
    <title>editCategori</title>
</head>
<body>
<h1>EDIT CATEGORY</h1>
<form method="post" action="<%=request.getContextPath()%>/category/update">
    <label for="id">ID</label>
    <input type="text" name="id" id="id" value="${category.id}" readonly >

    <label for="cateName">Categori name</label>
    <input type=text name="cateName" id="cateName" value="${category.cateName}"><br>

    <label for="description">description</label>
    <input type="text" name="description" id="description" value="${category.description}"><br>

    <label for="active">status</label>
    <input type="radio" id="active" name="status" value="true" ${category.status?"checked":""}><label for="active">Active</label>
    <input type="radio" id="InActive" name="status" value="false" ${category.status?"":"checked"}><label for="InActive">InActive</label>
    <input type="submit" value="UPDATE">
</form>
</body>
</html>
