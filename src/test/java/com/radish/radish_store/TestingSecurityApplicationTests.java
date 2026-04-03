package com.radish.radish_store;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;


@SpringBootTest
@AutoConfigureMockMvc
class TestingSecurityApplicationTests {
    @Autowired
    MockMvc mockMvc;



//
//	@Test
//	void existedElEndPint() throws Exception {
//        mockMvc.perform(get("/product")).andExpect(status().isOk());
//	}

}
