<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.wipro.bus.bean.ScheduleBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<%
	ArrayList<ScheduleBean> allSchedules = (ArrayList<ScheduleBean>) request.getAttribute("scheduleList");
	if (allSchedules == null || allSchedules.size() == 0) {
	%>
	<h2>No matching schedules exists! Please try again!</h2>
	<%
	} else {
	%>
	<table border="1">
		<tr>
			<th>Schedule Id</th>
			<th>Source</th>
			<th>Destination</th>
			<th>Start Time</th>
			<th>Arrival Time</th>
		</tr>
		<%
		for (ScheduleBean s : allSchedules) {
		%>
		<tr>
			<td><%=s.getScheduleId()%></td>
			<td><%=s.getSource()%></td>
			<td><%=s.getDestination()%></td>
			<td><%=s.getStartTime()%></td>
			<td><%=s.getArrivalTime()%></td>
		</tr>
		<%
		}
		%>
	</table>
	<%
	}
	%>
</body>
</html>