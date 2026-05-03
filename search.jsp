<!DOCTYPE html>
<html>
<head>
    <title>Search Student</title>
</head>
<body>
<div class="search-box">
    <h2>Search Student</h2>
    <% if(request.getAttribute("error") != null) { %>
        <div style="color:red;"><%= request.getAttribute("error") %></div>
    <% } %>
    <form action="search" method="post">
        Name: <input type="text" name="name" placeholder="Enter student name" required>
        <input type="submit" value="Search">
    </form>
</div>
</body>
</html>