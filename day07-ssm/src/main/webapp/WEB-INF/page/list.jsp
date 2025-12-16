<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/12/15
  Time: 下午5:11
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Title</title>
    <style>
        table,td{
            border: 1px solid black;
            border-collapse: collapse;
        }
        table{
            margin: 0 auto;
            text-align: center;
            width: 700px;
        }
    </style>
</head>
<body>
   <table>
        <tr>
            <td>序号</td>
            <td>姓名</td>
            <td>年龄</td>
            <td>性别</td>
            <td>操作</td>
        </tr>
       <c:forEach items="${requestScope.list}" varStatus="s" var="student">
        <tr>
            <td>${s.count}</td>
            <td>${student.name}</td>
            <td>${student.age}</td>
            <td>${student.gender}</td>
            <td>
                <a href="javascript:;" onclick="doDel(${student.id})">删除数据</a>
            </td>
        </tr>
       </c:forEach>
   </table>

   <script>
       function  doDel(id){
          if( confirm("确定删除吗?")){
              location="delete/"+id
          }

       }
   </script>

</body>
</html>
