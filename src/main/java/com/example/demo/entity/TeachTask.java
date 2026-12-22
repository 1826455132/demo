package com.example.demo.entity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class TeachTask {
	private String no;
	private String content;
	private String dateStart;
	private String dateEnd;
	private int days;
	private int hours;
	private boolean isEnd;
	public TeachTask(String no, String content, int days, int hours) {
		super();
		this.no = no;
		this.content = content;
		this.setDays(days);
		this.setHours(hours);
		Date dateNow=new Date();
		SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd hh-mm-ss");
		this.dateStart=simpleDateFormat.format(dateNow);
		Calendar cal=Calendar.getInstance();
		cal.setTime(dateNow);
		cal.add(Calendar.DATE, days);
		cal.add(Calendar.HOUR, hours);
		setDateEnd(simpleDateFormat.format(cal.getTime()));
		isEnd=false;
	}
	
	public String getNo() {
		return no;
	}
	public void setNo(String no) {
		this.no = no;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	
	
	public String getDateStart() {
		return dateStart;
	}
	public String getDateEnd() {
		return dateEnd;
	}
	public void setDateEnd(String dateEnd) {
		this.dateEnd = dateEnd;
	}

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

	public int getHours() {
		return hours;
	}

	public void setHours(int hours) {
		this.hours = hours;
	}

	public boolean isEnd() {
		return isEnd;
	}

	public void setEnd(boolean isEnd) {
		this.isEnd = isEnd;
	}
	public void isNowEnd() throws ParseException {
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd hh-mm-ss");
		Date date=sdf.parse(dateEnd);
		Date dateNow=new Date();
		if(date.before(dateNow)) {
			setEnd(true);
		}
	}
	
}
