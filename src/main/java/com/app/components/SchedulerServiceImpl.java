package com.app.components;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ScheduledFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.stereotype.Service;

@Service
public class SchedulerServiceImpl implements SchedulerService {
	
	@Autowired
	private TaskScheduler taskScheduler;
	
	private List<ScheduledFuture<?>> scheduledFuturesList = new LinkedList<>();
	
	@Override
	public void scheduleFixedTimeTask(Runnable runnable, Date startTime) {
		ScheduledFuture<?> scheduledFuture = taskScheduler.schedule(runnable, startTime);
		scheduledFuturesList.add(scheduledFuture);
	}

	@Override
	public void scheduleFixedDelayTask(Runnable runnable, Date startTime, Long fixedDelay) {
		ScheduledFuture<?> scheduledFuture = taskScheduler.scheduleWithFixedDelay(runnable, startTime, fixedDelay);
		scheduledFuturesList.add(scheduledFuture);
	}

	@Override
	public void scheduleFixedRateTask(Runnable runnable, Duration duration) {
		ScheduledFuture<?> scheduledFuture = taskScheduler.scheduleAtFixedRate(runnable, duration);
		scheduledFuturesList.add(scheduledFuture);
	}

	@Override
	public void scheduleFixedRateTask(Runnable runnable, Instant startTime, Duration duration) {
		ScheduledFuture<?> scheduledFuture = taskScheduler.scheduleAtFixedRate(runnable, startTime, duration);
		scheduledFuturesList.add(scheduledFuture);
	}
	
	@Override
	public void cancelAllSchedulers() {
		for(ScheduledFuture<?> scheduledFuture : scheduledFuturesList) {
			if(scheduledFuture != null && !scheduledFuture.isCancelled()) {
				scheduledFuture.cancel(true);
			}
		}
	}
	
}
