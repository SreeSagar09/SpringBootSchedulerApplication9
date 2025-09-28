package com.app.tasks;

import java.util.Date;

import org.springframework.stereotype.Component;

@Component
public class Task4 implements Runnable {

	@Override
	public void run() {
		System.out.println("From Task4 class: Timestamp: "+new Date()+", ThreadName: "+Thread.currentThread().getName());
	}

}
