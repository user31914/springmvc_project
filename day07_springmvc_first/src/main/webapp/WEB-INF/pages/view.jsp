<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/12/15
  Time: 上午12:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
  <c:forEach items="${list}" var="str" varStatus="s">
      ${s.count}&nbsp;${str}<br>
  </c:forEach>
</body>
</html>
