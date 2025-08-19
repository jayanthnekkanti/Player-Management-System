<%@page import="com.dcl.playersms.entity.Player"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%Player player = (Player)request.getAttribute("found"); %>

<form action="update-by-id" method="post">

<input type="number" value="<%=player.getId() %>" name="id"><br>
<input type="text"  value="<%=player.getTitle() %>" name="title"><br>
<input type="number" value="<%=player.getAge() %>" name="age"><br>
<input type="number"  value="<%=player.getSalary() %>" name="salary"><br>
<input type="text"  value="<%=player.getTeam() %>" name="team"><br>
<input type="text"  value="<%=player.getNationality() %>" name="nationality"><br>
<input type="submit" value="UPDATE Player">


</form>

</body>
</html>