<%@ page import="java.util.List"%>
<%@ page import="com.tka.Staff"%>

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
			<th>ID</th>
			<th>Name</th>
			<th>Age</th>
			<th>Email</th>
			<th>Department</th>
			<th>Salary</th>
			<th>Mobile</th>
		</tr>

		<%
		List<Staff> staffList = (List<Staff>) request.getAttribute("staffList");

		for (Staff s : staffList) {
		%>

		<tr>

			<td><%=s.getStaffId()%></td>
			<td><%=s.getName()%></td>
			<td><%=s.getAge()%></td>
			<td><%=s.getEmail()%></td>
			<td><%=s.getDepartment()%></td>
			<td><%=s.getSalary()%></td>
			<td><%=s.getMobile()%></td>

		</tr>

		<%
		}
		%>

	</table>

	<br>
	<br>

	<a href="/dashboard" class="back-btn">
    Back To Dashboard
</a>
</body>

</html>