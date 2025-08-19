<%@page import="com.dcl.playersms.entity.Player"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background-color: #f0f2f5;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
        margin: 0;
    }

    form {
        background-color: #ffffff;
        padding: 40px;
        border-radius: 10px;
        box-shadow: 0 8px 16px rgba(0, 0, 0, 0.1);
        width: 300px;
    }

    h1 {
        font-size: 20px;
        margin-bottom: 20px;
        text-align: center;
        color: #333;
    }

    input[type="text"],
    input[type="number"] {
        width: 100%;
        padding: 10px;
        margin: 8px 0;
        border: 1px solid #ccc;
        border-radius: 6px;
        box-sizing: border-box;
        font-size: 14px;
    }

    input[type="submit"] {
        width: 100%;
        padding: 10px;
        background-color: #4CAF50;
        color: white;
        border: none;
        border-radius: 6px;
        cursor: pointer;
        font-size: 16px;
        margin-top: 10px;
    }

    input[type="submit"]:hover {
        background-color: #45a049;
    }
</style>

</head>
<body>
<%List<Player> plist = (List)request.getAttribute("players"); %>

<table border="1">
<tr>

<th>Id</th>
<th>Title</th>
<th>Age</th>
<th>Salary</th>
<th>Team</th>
<th>Nationality</th>
<th>Update</th>
<th>Delete</th>



</tr>


<tr>
<% for(Player player:plist){ %>


<td><%=player.getId() %></td>
<td><%=player.getTitle() %></td>
<td><%=player.getAge() %></td>
<td><%=player.getSalary() %></td>
<td><%=player.getTeam() %></td>
<td><%=player.getNationality() %></td>
<td><a href="find-by-id?PlayerId=<%=player.getId() %>"> Update</a>
<td><a href="delete-player?PlayerId=<%=player.getId() %>"> Delete</a>

</tr>
<%} %>
</table>
<a href="index.jsp">Return to Dashboard</a>
</body>
</html>