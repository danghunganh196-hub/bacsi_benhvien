<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 1/18/2026
  Time: 3:12 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>bvnhakhoa</title>
</head>
<body>
<form action="/bac-si/them" method="post">
    Id: <input type="number" readonly name="id" placeholder="ID TU SINH"><br>
    Ten bac si: <input type="text" name="tenBacSi" required><br>
    Tuoi: <input type="number" name="tuoi" required><br>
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

<table>
    <thead>
    <th>Id</th>
    <th>Ten bac si</th>
    <th>Tuoi</th>
    <th>Benh vien</th>
    <th>Gioi tinh</th>
    <th>Action</th>
    </thead>

    <tbody>
    <c:forEach items="${listBacSi}" var="bs">
        <tr>
            <td>${bs.id}</td>
            <td>${bs.tenBacSi}</td>
            <td>${bs.tuoi}</td>
            <td>${bs.benhVien.tenBenhVien}</td>
            <td>${bs.gioiTinh == false ? "Nữ" : "Nam"}</td>
            <td><a href="/bac-si/view-update?id=${bs.id}"><button>Update</button></a></td>
            <td><a href="/bac-si/xoa?id=${bs.id}"><button>Xoa</button></a></td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
