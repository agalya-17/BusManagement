package com.wipro.bus.service;
import java.util.*;
import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.dao.ScheduleDAO;
import com.wipro.bus.util.*;

public class Administrator {
	private ScheduleDAO sd;

	public String  addSchedule(ScheduleBean  scheduleBean)throws Exception  {
		sd=new ScheduleDAO ();
		if(scheduleBean==null) {
			throw new InvalidInputException("Invalid Input");
		}
		if(scheduleBean.getSource()==null) {
			throw new InvalidInputException("Source Shouldn't be Empty");
		}
     	if(scheduleBean.getDestination()==null) {
		throw new InvalidInputException("Destination Shouldn't be Empty");
     	}
	
	if(scheduleBean.getSource().length()<2||scheduleBean.getDestination().length()<2) {
		throw new InvalidInputException("Invalid Input");
	}
	if(scheduleBean.getSource().equalsIgnoreCase(scheduleBean.getDestination())) {
		throw new InvalidInputException("Source and Destination Same");
	}
	
	return sd.createSchedule(scheduleBean);
	
}
	
	public ArrayList<ScheduleBean> viewSchedule(String source,String destination)throws Exception{
		sd=new ScheduleDAO ();
	if(source==null||source.trim().isEmpty()) {
		throw new InvalidInputException("Source shouldn't be  Empty");
	}
	if(destination==null||destination.trim().isEmpty()) {
		throw new InvalidInputException("Destination shouldn't be Empty");
	}
	return sd.viewSchedule(source, destination);
}
}

	