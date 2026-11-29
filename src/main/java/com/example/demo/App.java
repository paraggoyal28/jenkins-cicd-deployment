package com.example.demo;

import java.time.Instant;

public class App {
	public static String statusMessage() {
		return "Service running (version 1.0) at " + Instant.now();
	}

	public static void main(String[] args) throws InterruptedException {
		while (true) {
			System.out.println(statusMessage());
			Thread.sleep(10000);
		}
	}
}
