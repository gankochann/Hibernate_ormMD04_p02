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
    <title>addBook</title>
</head>
<body>
<h1>FORM ADD BOOK</h1>
<form action="<%=request.getContextPath()%>/book/add" method="post">
    <label for="author">author</label>
    <input type="text" id="author" name="author"><br>

    <label for="price">price</label>
    <input type="number" id="price" name="price"><br>

    <label for="title">title</label>
    <input type="text" name="title" id="title"><br>

    <label for="category_id">category_id</label>
    <input type="text" name="category_id" id="category_id"><br>

    <input type="submit" value="ADD">
</form>
</body>
</html>
