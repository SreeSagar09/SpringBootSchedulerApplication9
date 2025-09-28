package com.app.components;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SchedulerRunner {
	@Autowired
	private SchedulerService schedulerService;
	
	@Autowired
	private Runnable task1;
	
	@Autowired
	private Runnable task2;
	
	@Autowired
	private Runnable task3;
	
	@Autowired
	private Runnable task4;
	
	@PostConstruct
	public void initSchedulers() throws ParseException {
		schedulerService.scheduleFixedTimeTask(task1, new SimpleDateFormat("dd-MMM-yyyy ss:mm:hh").parse("25-Sep-2025 20:35:23"));
	
		schedulerService.scheduleFixedDelayTask(task2, new Date(), 8000l);
		
		schedulerService.scheduleFixedRateTask(task3, Duration.ofSeconds(6));
		
		schedulerService.scheduleFixedRateTask(task4, Instant.now(Clock.systemDefaultZone()), Duration.ofSeconds(15));
	}
}
