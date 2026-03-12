<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Employee List</title>
</head>

<body align="center">

	<h2>User Details</h2>

	<button onclick="loadUser()">Load User</button>

	<br>
	<br>

	<div id="error-box" style="color: red;"></div>

	<table border="1" align="center">
		<thead>
			<tr>
				<th>Id</th>
				<th>Name</th>
				<th>Department</th>
				<th>Salary</th>
			</tr>
		</thead>

		<tbody id="userTable"></tbody>

	</table>

	<script>

var API = "http://localhost:8080/employee-management/userJson.action";

function loadUser(){

fetch(API)

.then(function(response){
	return response.json();
})

.then(function(data){

	var table = document.getElementById("userTable");

	var html = "";

	
	for(var i=0; i<data.length; i++){

		var emp = data[i];

		html += "<tr>" +
				"<td>" + emp.id + "</td>" +
				"<td>" + emp.name + "</td>" +
				"<td>" + emp.department + "</td>" +
				"<td>" + emp.salary + "</td>" +
				"</tr>";
	}

	table.innerHTML = html;

})

.catch(function(error){
	document.getElementById("error-box").innerText =
	"Error: " + error.message;
});

}

</script>

</body>
</html>