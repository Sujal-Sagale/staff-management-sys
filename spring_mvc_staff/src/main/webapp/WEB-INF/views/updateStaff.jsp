<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Update Staff Profile</title>

</head>

<body>

	```
	<h3 style="color: red;">${msg}</h3>

	<form action="/update-staff" method="post">

		<h2>Update Staff Details</h2>

		<hr>

		Staff ID : <input type="text" name="staffId" value="${staff.staffId}"
			readonly> <br>
		<br> Name : <input type="text" name="name" value="${staff.name}">

		<br>
		<br> Age : <input type="number" name="age" value="${staff.age}">

		<br>
		<br> Email : <input type="email" name="email"
			value="${staff.email}"> <br>
			
		<br> Department : <input type="text" name="department"
			value="${staff.department}"> <br>
			
		<br> Salary : <input type="number" name="salary"
			value="${staff.salary}"> <br>
			
		<br> Mobile : <input type="text" name="mobile"
			value="${staff.mobile}"> <br>
			
		<br> Username : <input type="text" name="username"
			value="${staff.username}" readonly> <br>
			
		<br> Password : <input type="password" name="password"
			value="${staff.password}"> <br>
		<br> <input type="submit" value="Update Staff">

	</form>


</body>

</html>
