<%@ taglib prefix="s" uri="/struts-tags" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>
</head>

<body>

	<h2>Add Employee</h2>

	<s:form action="saveEmployee">

		<s:textfield name="name" label="Name" />

		<s:textfield name="department" label="Department" />

		<s:textfield name="salary" label="Salary" />

		<s:submit value="Save Employee" />

	</s:form>
	
	
	

</body>
</html>