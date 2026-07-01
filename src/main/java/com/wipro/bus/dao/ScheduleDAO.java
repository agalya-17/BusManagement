package com.wipro.bus.dao;

import java.util.*;
import java.sql.*;
import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.util.DBUtil;

	public class ScheduleDAO {

		int rows = 0;

		public String createSchedule(ScheduleBean scheduleBean) {
		    try {
		        Connection con = DBUtil.getDBConnection();

		        String scheduleId = generateId(scheduleBean.getSource(),scheduleBean.getDestination());

		                
		          
		        scheduleBean.setScheduleId(scheduleId);

		        String query = "INSERT INTO SCHEDULE_TBL VALUES (?,?,?,?,?)";

		        PreparedStatement ps = con.prepareStatement(query);

		        ps.setString(1, scheduleBean.getScheduleId());
		        ps.setString(2, scheduleBean.getSource());
		        ps.setString(3, scheduleBean.getDestination());
		        ps.setString(4, scheduleBean.getStartTime());
		        ps.setString(5, scheduleBean.getArrivalTime());

		        int rows = ps.executeUpdate();

		        if (rows == 1) {
		            return "Success";
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return "Fail";
		}



	private String generateId(String source, String destination) {
		try {
			Connection con = DBUtil.getDBConnection();
			PreparedStatement ps = con.prepareStatement("SELECT SCHEDULE_SEQ.NEXTVAL FROM DUAL");
			ResultSet rs = ps.executeQuery();
			String seq = "";
			String s = source.substring(0, 2);
			String d = destination.substring(0, 2);
			if (rs.next()) {
				seq = rs.getString(1);
				return s.toUpperCase() + d.toUpperCase() + seq;
			}
		} catch (Exception e) {
		    e.printStackTrace();
		}
		return null;
	}

	public ArrayList<ScheduleBean> viewSchedule(String source, String destination) {
		ArrayList<ScheduleBean> ScheduleList = new ArrayList<ScheduleBean>();
		try {
			Connection con = DBUtil.getDBConnection();
			PreparedStatement ps;
			ResultSet rs;
			String query = "SELECT * FROM SCHEDULE_TBL WHERE SOURCE= ? AND DESTINATION= ?";
			ps = con.prepareStatement(query);
			ps.setString(1, source);
			ps.setString(2, destination);
			rs = ps.executeQuery();
			while (rs.next()) {
				ScheduleBean sb = new ScheduleBean();
				sb.setScheduleId(rs.getString("SCHEDULEID"));
				sb.setSource(rs.getString("SOURCE"));
				sb.setDestination(rs.getString("DESTINATION"));
				sb.setStartTime(rs.getString("STARTTIME"));
				sb.setArrivalTime(rs.getString("ARRIVALTIME"));
				ScheduleList.add(sb);
			}
			return ScheduleList;
		} catch (Exception e) {
			System.out.println(e);

		}
		return new ArrayList<>();
	}

}
