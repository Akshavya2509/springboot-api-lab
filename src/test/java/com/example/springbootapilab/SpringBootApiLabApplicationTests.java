package com.example.springbootapilab;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"app.security.username=tester",
		"app.security.password=test-password"
})
class SpringBootApiLabApplicationTests {

	@Test
	void contextLoads() {
	}

}
