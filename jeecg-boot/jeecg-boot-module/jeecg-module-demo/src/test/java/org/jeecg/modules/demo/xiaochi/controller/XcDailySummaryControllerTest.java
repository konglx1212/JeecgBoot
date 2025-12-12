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
class XcDailySummaryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testQueryPageList() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/xiaochi/xcDailySummary/list")
                .param("pageNo", "1")
                .param("pageSize", "10")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.success").value(true))
                .andExpect(MockMvcResultMatchers.jsonPath("$.result.records").isArray());
    }

    @Test
    void testGetByDate() throws Exception {
        String yesterday = java.time.LocalDate.now().minusDays(1).toString();
        mockMvc.perform(MockMvcRequestBuilders.get("/xiaochi/xcDailySummary/getByDate")
                .param("date", yesterday)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.success").value(true));
    }

    @Test
    void testRegenerateSummary() throws Exception {
        String yesterday = java.time.LocalDate.now().minusDays(1).toString();
        mockMvc.perform(MockMvcRequestBuilders.get("/xiaochi/xcDailySummary/regenerateSummary")
                .param("date", yesterday)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.success").value(true));
    }
}
