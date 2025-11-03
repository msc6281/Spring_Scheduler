package com.scheduler.com;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@SpringBootApplication
@EnableScheduling
public class SpringSchedulerApplication {

	Logger logger = LoggerFactory.getLogger(SpringSchedulerApplication.class);
	public static void main(String[] args) {
		SpringApplication.run(SpringSchedulerApplication.class, args);
	}
	
	@Scheduled(fixedRate = 2000L)
	public void job() {
		logger.info("Job current time : "+ new Date());
	}
	
	@Scheduled(fixedRate = 2000L, initialDelay = 1000L)
	public void job1() throws InterruptedException {
		logger.info("Job 1 current time : "+ new Date());
		Thread.sleep(1000L);
	}
	
	@Scheduled(fixedDelay = 2000L)
	public void job2() throws InterruptedException {
		logger.info("Job 2 current time : "+ new Date());
		Thread.sleep(1000L);
	}
	
	@Scheduled(fixedRateString = "PT2S", initialDelay = 2000L)
	public void job3() throws InterruptedException {
		logger.info("Job 3 current time : "+ new Date());
		Thread.sleep(1000L);
	}
	
	@Scheduled(cron = "*/2 * * * * *")
	public void job4() throws InterruptedException {
		logger.info("Job 4 current time : "+ new Date());
		Thread.sleep(1000L);
	}

}
