<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Sign in · FloraHub</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet"
	href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600&family=Fraunces:wght@600&display=swap">
<link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
	<div class="login">
		<div class="login-art">
			<h1>FloraHub</h1>
			<p>Flower shop management system</p>
		</div>
		<div class="login-form">
			<form:form action="/login" method="post" modelAttribute="admin">
				<h2>Sign in</h2>
				<div class="field">
					<label for="username">Email</label>
					<form:input id="username" path="loginEmail" type="email" required="required"  />
				</div>
				<div class="field">
					<label for="password">Password</label>
					<form:input id="password"
						path="loginPassword" type="password" required="required"  />
				</div>
				<button type="submit" class="btn primary"
					style="justify-content: center">Sign in</button>
			</form:form>
		</div>
	</div>
</body>
</html>