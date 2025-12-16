<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/12/16
  Time: 上午12:09
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>显示表的全部数据</title>
   <link rel="stylesheet" href="static/css/web.css">
</head>
<body>
<h3>教师数据表</h3>
<a href="save.jsp" class="add">增添教师</a>
<table>
    <tr>
        <td>序号</td>
        <td>名字</td>
        <td>地址</td>
        <td>年龄</td>
        <td>岗位</td>
        <td>薪资</td>
        <td>操作</td>
    </tr>
    <c:forEach items="${requestScope.list}" var="teacher" varStatus="t">
        <tr>
            <td>${t.count}</td>
            <td>${teacher.name}</td>
            <td>${teacher.addr}</td>
            <td>${teacher.age}</td>
            <td>${teacher.job}</td>
            <td>${teacher.sal}</td>
            <td>
                <a href="javascript:;" onclick="del(${teacher.id})">删除</a>
                |
                <a href="preUpdate/${teacher.id}">编辑</a>
            </td>
        </tr>
    </c:forEach>
</table>
<script>
  function del(id){
      if(confirm("确定删除吗?")){
          location="delete/"+id;
      }
  }
</script>
</body>
</html>
