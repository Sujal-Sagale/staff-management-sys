<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<title>Dashboard</title>

<link rel="stylesheet" href="dashboard.css">

</head>

<body>

	<div class="dashboard-container">

		<h1>Staff Dashboard</h1>

		<hr>

		<h3>Get Staff By ID</h3>

		<form action="view-staff" method="Post">

			<input type="number" name="staffId" placeholder="Enter Staff ID"
				required> <br>

			<button type="submit">Search Staff</button>

		</form>

		<p class="error-msg">${msg}</p>

		<br> <a href="view-all-staff">

			<button class="view-all">View All Staff</button>

		</a> <br>
		<br> <a href="/">

			<button class="logout">Logout</button>

		</a>

	</div>

</body>

</html>