<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%-- <jsp:include page="welcome.jsp"/>--%>
<!DOCTYPE html>
<html>
<head>
<title>All Users</title>
<meta charset="UTF-8">
<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f5f5f5;
	padding: 40px;
	text-align: center;
}

.container {
	background-color: #fff;
	padding: 30px;
	border-radius: 10px;
	display: inline-block;
	box-shadow: 0 0 15px rgba(0, 0, 0, 0.1);
}

h2 {
	margin-bottom: 20px;
	color: #333;
}

table {
	border-collapse: collapse;
	width: 100%;
	margin: auto;
}

th, td {
	padding: 10px;
	text-align: center;
	border: 1px solid #333;
}

th {
	background-color: #007bff;
	color: white;
}

tr:nth-child(even) {
	background-color: #f2f2f2;
}

.back-link {
	display: inline-block;
	margin-top: 20px;
	padding: 10px 20px;
	background-color: #007bff;
	color: white;
	text-decoration: none;
	border-radius: 5px;
}

.back-link:hover {
	background-color: #0056b3;
}
</style>
</head>

<body>
	<div class="container">
		<h2>All Registered Users</h2>

		<table>
			<thead>
				<tr>
					<th>Username</th>
					<th>Password</th>
					<th>Gender</th>
					<th>Email</th>
					<th>Action</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="u" items="${users}">
					<tr>
						<td>${u.username}</td>
						<td>${u.password}</td>
						<td>${u.gender}</td>
						<td>${u.mail}</td>

						<td>
						<a href="/delete/${u.username}">Delete </a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>

		<a href="/home" class="back-link">Back to Home</a>
	</div>
</body>
</html>
