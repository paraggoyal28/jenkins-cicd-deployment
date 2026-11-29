package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppTest {
	@Test
	void shouldIncludeRunningStatus() {
		assertTrue(App.statusMessage().contains("Service running"));
	}
}