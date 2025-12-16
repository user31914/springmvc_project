<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/12/16
  Time: 下午1:43
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>修改信息界面</title>
</head>
<body>
<h3>修改信息</h3>
<form action="${pageContext.request.contextPath}/update" method="get">
    <div>
       <input type="hidden" name="id" value="${teacher.id}">
    </div>
    <div>
        姓名:<input type="text" name="name" value="${teacher.name}">
    </div>
    <div>
        地址:<input type="text" name="addr" value="${teacher.addr}">
    </div>
    <div>
        年龄:<input type="number" name="age" value="${teacher.age}" required>
    </div>
    <div>
        岗位:<input type="text" name="job" value="${teacher.job}">
    </div>
    <div>
        薪资:<input type="number" name="sal" value="${teacher.sal}" required>
    </div>
    <div>
        <button type="submit">修改</button>
    </div>
</form>
</body>
</html>
