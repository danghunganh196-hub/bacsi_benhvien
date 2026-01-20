<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 1/18/2026
  Time: 3:44 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>vupd</title>
</head>
<body>
<form action="/bac-si/sua" method="post">
    Id: <input type="hidden" name="id" value="${bs.id}"><br>
    Ten bac si: <input type="text" name="tenBacSi" value="${bs.tenBacSi}"><br>
    Tuoi: <input type="number" name="tuoi" value="${bs.tuoi}"><br>
    Benh vien:
    <select name="idbv">
        <c:forEach items="${listBenhVien}" var="bv">
            <option value="${bv.id}" label="${bv.tenBenhVien}"></option>
        </c:forEach>
    </select><br>
    Gioi tinh:
    <input type="radio" name="gioiTinh" value="false">Nữ
    <input type="radio" name="gioiTinh" value="true">Nam <br>

    <button>Save</button>
</form>
</body>
</html>
