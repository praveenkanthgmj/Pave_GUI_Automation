package com.psyncopate.api;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootTest
@AutoConfigureMockMvc
public class ApiControllerTest {

    @Autowired
    private MockMvc mockMvc;
    private static final Logger logger = LoggerFactory.getLogger(ApiControllerTest.class);

    @Test
            public void testaddUser() throws Exception {
                logger.info("Testing POST /user/adduser");
                MvcResult result = mockMvc.perform(
                    post("/api/user/adduser")
                        .content("{}")
    .contentType(MediaType.APPLICATION_JSON)
                )
                    .andExpect(status().isOk())
                    .andExpect(content().string("Handled POST /user/adduser"))
                    .andReturn();
                if (result.getResponse().getStatus() == 200) {
                    logger.info("Test POST /user/adduser PASSED");
                } else {
                    logger.error("Test POST /user/adduser FAILED");
                }
            }

    @Test
    public void testGetUser() throws Exception {
        logger.info("Testing GET /user/getuser");
        MvcResult result = mockMvc.perform(
            get("/api/user/getuser")

        )
            .andExpect(status().isOk())
            .andExpect(content().string("Handled GET /user/getuser"))
            .andReturn();
        if (result.getResponse().getStatus() == 200) {
            logger.info("Test GET /user/getuser PASSED");
        } else {
            logger.error("Test GET /user/getuser FAILED");
        }
    }
}