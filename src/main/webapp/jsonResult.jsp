<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>User</title>
</head>
<body>

	<button onclick="loadUser()">Load User</button>

	<div id="resultDiv"></div>

	<script>
function loadUser(){
fetch("userJson.action")
.then(response => response.json())
.then(data => {
document.getElementById("resultDiv").innerHTML =
"Name: " + data.name + "<br>Age: " + data.age;
});
}
</script>

</body>
</html>