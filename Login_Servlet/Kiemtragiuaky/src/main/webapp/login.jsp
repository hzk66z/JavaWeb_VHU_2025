<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<link rel="stylesheet" href="style.css">
<title>Login Form</title>
</head>
<body>


 
 
 <div class="login-container">
        <form id="loginForm" action="<%=request.getContextPath()%>/login" method="post">
            <h2>User Login</h2>
            <div class="input-group">
                <label for="username">Username</label>
                <input type="text" id="username" name="username" placeholder="Username" required>
            </div>
            <div class="input-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" placeholder="Password" required>
            </div>
            <div class="remember-group">
                <input type="checkbox" id="rememberMe" name="rememberMe">
                <label for="rememberMe">Remember username & password</label>
            </div>
            <div class="error-message" id="error-message"></div>
            <button type="submit" value="Submit" class="login-btn">Login</button>
        </form>
    </div><br>
 
 <!-- List 1 content (repeated) -->

</body>
</html>