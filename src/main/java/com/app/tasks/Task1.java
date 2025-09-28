package com.app.tasks;

import java.util.Date;

import org.springframework.stereotype.Component;

@Component
public class Task1 implements Runnable {

	@Override
	public void run() {
		System.out.println("From Task1 class: Timestamp: "+new Date()+", ThreadName: "+Thread.currentThread().getName());
	}

}
