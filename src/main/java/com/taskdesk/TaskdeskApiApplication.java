package com.taskdesk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class TaskdeskApiApplication {

	private static final Logger logger = LoggerFactory.getLogger(TaskdeskApiApplication.class);
	public static void main(String[] args) {
		logger.trace("This is a TRACE message");
		logger.debug("This is a DEBUG message");
		logger.info("TaskDesk application is starting");
		logger.warn("This is a WARNING message");
		logger.error("This is an ERROR message");
		SpringApplication.run(TaskdeskApiApplication.class, args);
	}

}
