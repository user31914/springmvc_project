<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/12/16
  Time: 上午1:00
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>新增教师</title>
</head>
<body>
       <h3>添加教师</h3>
       <form action="save" method="post">
           <div>
               姓名:<input type="text" name="name">
           </div>
           <div>
               地址:<input type="text" name="addr">
           </div>
           <div>
               年龄:<input type="number" name="age">
           </div>
           <div>
               岗位:<input type="text" name="job">
           </div>
           <div>
               薪资:<input type="number" name="sal">
           </div>
           <div>
               <button type="submit">添加</button>
           </div>
       </form>
</body>
</html>
