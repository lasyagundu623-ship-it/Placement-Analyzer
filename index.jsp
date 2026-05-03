<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>
<h2>Student Login</h2>

<% if(request.getAttribute("error") != null) { %>
    <p style="color:red;"><%= request.getAttribute("error") %></p>
<% } %>

<form action="login" method="post">
    Name: <input type="text" name="name" required><br><br>
    ID (Password): <input type="password" name="id" required><br><br>
    <button type="submit">Login</button>
</form>
</body>
</html>