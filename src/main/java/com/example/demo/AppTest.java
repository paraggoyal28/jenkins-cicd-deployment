package com.example.demo;

import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class AppTest {
	@Test
	void shouldIncludeRunningStatus() {
		assertTrue(App.statusMessage().contains("Service running"));
	}
}
