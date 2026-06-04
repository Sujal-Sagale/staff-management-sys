<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<title>Staff Details</title>

<link rel="stylesheet" href="staffdetails.css">

</head>

<body>


	<div class="staff-card" method="POST">

		<h2>Staff Details</h2>

		<hr>

		<div class="details">

			<h3>
				<span class="label">ID :</span> ${staff.staffId}
			</h3>

			<h3>
				<span class="label">Name :</span> ${staff.name}
			</h3>

			<h3>
				<span class="label">Age :</span> ${staff.age}
			</h3>

			<h3>
				<span class="label">Email :</span> ${staff.email}
			</h3>

			<h3>
				<span class="label">Department :</span> ${staff.department}
			</h3>

			<h3>
				<span class="label">Salary :</span> ₹ ${staff.salary}
			</h3>

			<h3>
				<span class="label">Mobile :</span> ${staff.mobile}
			</h3>

		</div>

		<a href="dashboard">

			<button class="back-btn">Back To Dashboard</button>

		</a>

	</div>

</body>

</html>