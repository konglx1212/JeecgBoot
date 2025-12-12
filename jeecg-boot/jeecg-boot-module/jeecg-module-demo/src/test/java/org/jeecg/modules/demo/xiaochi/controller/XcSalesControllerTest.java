package org.jeecg.modules.demo.xiaochi.controller;

import org.jeecg.modules.demo.xiaochi.config.TestConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestConfig.class)
class XcSalesControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testQueryPageList() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/xiaochi/xcSales/list")
                .param("pageNo", "1")
                .param("pageSize", "10")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.success").value(true))
                .andExpect(MockMvcResultMatchers.jsonPath("$.result.records").isArray());
    }

    @Test
    void testTodaySales() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/xiaochi/xcSales/todaySales")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.success").value(true))
                .andExpect(MockMvcResultMatchers.jsonPath("$.result").isArray());
    }

    @Test
    void testGenerateSummary() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/xiaochi/xcSales/generateSummary")
                .param("date", "2024-07-15")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.success").value(true));
    }
}
