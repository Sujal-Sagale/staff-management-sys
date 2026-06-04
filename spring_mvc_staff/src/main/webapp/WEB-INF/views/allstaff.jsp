<%@ page import="java.util.List"%>
<%@ page import="com.tka.Staff"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>

<head>
<title>All Staff</title>
<link rel="stylesheet" href="allstaff.css">
</head>

<body>

	<h2>All Staff Records</h2>

	<table border="1">

		<tr>
			
			<th>Name</th>
			<th>Age</th>
			<th>Email</th>
			<th>Department</th>
			<th>Salary</th>
			<th>Mobile</th>
			<th>Username</th>
			<th><u>--Update--</u></th>
			<th><u>--Delete--</u></th>
		</tr>

	

			<c:forEach var="staff" items="${staffList}">
			<tr>
				<td>${staff.name}</td>
				<td>${staff.age}</td>
				<td>${staff.email}</td>
				<td>${staff.department}</td>
				<td>${staff.salary}</td>
				<td>${staff.mobile}</td>
				<td>${staff.username}</td>
				
				<td><a href="/update-request/${staff.staffId}">Update</a></td>
				<td><a href="/delete-request/${staff.staffId}">Delete</a></td>
			</tr>
		</c:forEach>

	

	</table>

	<br>
	<br>

	<a href="/dashboard" class="back-btn">
    Back To Dashboard
</a>
</body>

</html>