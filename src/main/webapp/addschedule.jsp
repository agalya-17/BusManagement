	<%@ page language="java" contentType="text/html; charset=UTF-8"
	    pageEncoding="UTF-8"%>
	<!DOCTYPE html>
	<html>
	<head>
	<meta charset="UTF-8">
	<title>Add Schedule</title>
	</head>
	<body >
	<h1>Enter Schedule Details</h1>
	<form action="Main" method="post">
	<input type="hidden" name="operation" value="newSchedule">
	Source:<input type="text" name="source"><br><br>
	Destination:<input type="text" name="destination"><br><br>
	StartTime:<input type="text" name="startTime"><br><br>
	ArrivalTime:<input type="text" name="arrivalTime"><br><br>
	<button type="submit" name="newSchedule" >CreateSchedule</button>
	</form>
	
	</body>
	</html>