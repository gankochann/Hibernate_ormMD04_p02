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
    <title>addCategori</title>
</head>
<body>
<h1>add category</h1>
<form method="post" action="<%=request.getContextPath()%>/category/add">
    <label for="cateName">Categori name</label>
    <input type=text name="cateName" id="cateName"><br>

    <label for="description">description</label>
    <input type="text" name="description" id="description"><br>

    <label for="active">status</label>
    <input type="radio" id="active" name="status" value="true" checked><label for="active">Active</label>
    <input type="radio" id="InActive" name="status" value="false"><label for="InActive">InActive</label>
    <input type="submit" value="ADD">
</form>

<a href="<%=request.getContextPath()%>/category/findall">BACK</a>
</body>
</html>
