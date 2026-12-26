package com.project.mewurl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MewurlApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(MewurlApplication.class, args);
	}

}
