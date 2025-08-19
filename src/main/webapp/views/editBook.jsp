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
    <title>editBook</title>
</head>
<body>
<h1>FORM EDIT BOOK</h1>
<form action="<%=request.getContextPath()%>/book/update" method="post">
    <label for="id">ID</label>
    <input type="text" name="id" id="id" value="${book.id}" readonly>

    <label for="author">author</label>
    <input type="text" id="author" name="author" value="${book.title}"><br>

    <label for="price">price</label>
    <input type="number" id="price" name="price" value="${book.price}"><br>

    <label for="title">title</label>
    <input type="text" name="title" id="title" value="${book.title}"><br>

    <label for="category_id">category_id</label>
    <input type="text" name="category_id" id="category_id" value="${book.category}"><br>

    <input type="submit" value="UPDATE">
</form>
</body>
</html>
