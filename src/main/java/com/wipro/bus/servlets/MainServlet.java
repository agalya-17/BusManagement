package com.wipro.bus.servlets;

import java.util.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.service.Administrator;

@WebServlet("/Main")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Administrator ad;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher rd;
		String operation = request.getParameter("operation");
		if (operation.equalsIgnoreCase("newSchedule")) {
			String res = addShedule(request);
			if (res.equalsIgnoreCase("Success")) {
				rd = request.getRequestDispatcher("Success.jsp");
				rd.forward(request, response);
			} else if (res.equalsIgnoreCase("Fail")) {
				rd = request.getRequestDispatcher("errorInserting.html");
				rd.forward(request, response);
			}
		} else if (operation.equalsIgnoreCase("viewSchedule")) {
			ArrayList<ScheduleBean> scheduleList;
			try {
				scheduleList = viewSchedule(request);
				request.setAttribute("scheduleList", scheduleList);
				rd = request.getRequestDispatcher("displaySchedule.jsp");
				rd.forward(request, response);
			} catch (Exception e) {
				e.printStackTrace();
			}

		} else {
			rd = request.getRequestDispatcher("displaySchedule.jsp");
			rd.forward(request, response);

		}
	}

	public String addShedule(HttpServletRequest request) {
		String source = request.getParameter("source");
		String Destination = request.getParameter("destination");
		String Starttime = request.getParameter("startTime");
		String ArrivalTime = request.getParameter("arrivalTime");
		ScheduleBean sb = new ScheduleBean();
		sb.setSource(source);
		sb.setDestination(Destination);
		sb.setStartTime(Starttime);
		sb.setArrivalTime(ArrivalTime);
		String res;
		try {
			ad=new Administrator ();
			res = ad.addSchedule(sb);
			return res;
		} catch (Exception e) {
		    e.printStackTrace();
		    return "Fail";
		}
	}

	public ArrayList<ScheduleBean> viewSchedule(HttpServletRequest request) throws Exception {
		ArrayList<ScheduleBean> scheduleList = new ArrayList<ScheduleBean>();

		String source = request.getParameter("source");
		String destination = request.getParameter("destination");

		Administrator admin = new Administrator();

		scheduleList = admin.viewSchedule(source, destination);

		return scheduleList;
	}

}
