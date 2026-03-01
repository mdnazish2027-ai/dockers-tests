<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%> 
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>add registration</title>
</head>
<body>
	<h2>Add Registration </h2>
	<form action="saveReg" method="post">
		<pre>
			Full Name<input type ="text" name = "name"/>
			Email<input type ="text" name = "email"/>
			Mobile<input type ="text" name = "mobile"/>
			<input type ="submit"  value = "save"/>
		</pre>
	</form>
	${msg}

</body>
</html>