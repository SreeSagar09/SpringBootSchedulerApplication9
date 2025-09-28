package com.app.components;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;

public interface SchedulerService {
	
	public void scheduleFixedTimeTask(Runnable runnable, Date startTime);
	
	public void scheduleFixedDelayTask(Runnable runnable, Date startTime, Long delayPeriod);
	
	public void scheduleFixedRateTask(Runnable runnable, Duration duration);
	
	public void scheduleFixedRateTask(Runnable runnable, Instant startTime, Duration duration);
	
	public void cancelAllSchedulers();
}
