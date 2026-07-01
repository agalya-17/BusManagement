<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View</title>
</head>
<body>
<form action="Main" method="post">
<input type="hidden"  name="operation" value="viewSchedule">
Enter Source:
<input type="text" name="source"><br><br>
Enter Destination:
<input type="text" name="destination"><br><br>
<button type="submit" name="viewSchedule">Search Schedule</button>
</form>
</body>
</html>