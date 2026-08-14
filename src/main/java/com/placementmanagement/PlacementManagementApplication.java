package com.placementmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Placement Management System.
 * 
 * @SpringBootApplication is a convenience annotation that adds:
 * - @Configuration: Tags the class as a source of bean definitions for the application context.
 * - @EnableAutoConfiguration: Tells Spring Boot to start adding beans based on classpath settings, other beans, and various property settings.
 * - @ComponentScan: Tells Spring to look for other components, configurations, and services in the 'com.placementmanagement' package.
 */
@SpringBootApplication
public class PlacementManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(PlacementManagementApplication.class, args);
		System.out.println("Placement Management System started successfully!");
	}

}
