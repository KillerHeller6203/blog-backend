package com.rickzzy.blog;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.util.TimeZone;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class BlogApplicationTests {

	@Test
	void contextLoads() {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
	}

}
