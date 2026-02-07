<%@ page language="java" contentType="text/html; charset=utf-8" session="false"
pageEncoding="utf-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<title>Login page</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>
	<style>
	form{
	width: 350px;
	margin: 0px auto;
	}
	</style>
</head>
<body>
<div class="container my-3">
<form action="login" method="post">
<div class="my-2"><input type="text" name="login" placeholder="Email" class="form-control" required></div>
<div><input type="password" name="pwd" placeholder="Password" class="form-control" required></div>
<div class="my-2"><input type="submit" class="btn btn-primary" value="LOGIN"></div>
<span style="color: red;">${msg}</span>
</form>
</div>
</body>
</html>