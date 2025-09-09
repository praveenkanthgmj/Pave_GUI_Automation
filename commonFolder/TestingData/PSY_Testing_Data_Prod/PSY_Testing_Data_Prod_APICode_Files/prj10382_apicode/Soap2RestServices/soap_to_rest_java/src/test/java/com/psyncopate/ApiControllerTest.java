package com.psyncopate;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.psyncopate.models.*;
@SpringBootTest
@AutoConfigureMockMvc
public class ApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private static final Logger logger = LoggerFactory.getLogger(ApiControllerTest.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    public void testPHSUsNapSoapServiceactivate() throws Exception {
        logger.info("Testing POST /api/phsusnapsoapservice/activate");

        // Create mock request body
        String mockRequestBody = objectMapper.writeValueAsString(new ActivateReq());

        // Expected response body
        String expectedResponseBody = objectMapper.writeValueAsString(new StandardResult());

        MvcResult result = mockMvc.perform(post("/api/phsusnapsoapservice/activate")
                .contentType("application/json")
                .content(mockRequestBody))
            .andExpect(status().isOk())
            .andExpect(content().json(expectedResponseBody))
            .andReturn();

        if (result.getResponse().getStatus() == 200) {
            logger.info("Test POST /api/phsusnapsoapservice/activate PASSED");
        } else {
            logger.error("Test POST /api/phsusnapsoapservice/activate FAILED");
        }
    }

    @Test
    public void testPHSUsNapSoapServicereconcileCustomer() throws Exception {
        logger.info("Testing POST /api/phsusnapsoapservice/reconcilecustomer");

        // Create mock request body
        String mockRequestBody = objectMapper.writeValueAsString(new ReconcileCustomerReq());

        // Expected response body
        String expectedResponseBody = objectMapper.writeValueAsString(new StandardResult());

        MvcResult result = mockMvc.perform(post("/api/phsusnapsoapservice/reconcilecustomer")
                .contentType("application/json")
                .content(mockRequestBody))
            .andExpect(status().isOk())
            .andExpect(content().json(expectedResponseBody))
            .andReturn();

        if (result.getResponse().getStatus() == 200) {
            logger.info("Test POST /api/phsusnapsoapservice/reconcilecustomer PASSED");
        } else {
            logger.error("Test POST /api/phsusnapsoapservice/reconcilecustomer FAILED");
        }
    }

    @Test
    public void testPHSUsNapSoapServicegetCustomer() throws Exception {
        logger.info("Testing POST /api/phsusnapsoapservice/getcustomer");

        // Create mock request body
        String mockRequestBody = objectMapper.writeValueAsString(new GetCustomerReq());

        // Expected response body
        String expectedResponseBody = objectMapper.writeValueAsString(new GetCustomerRes());

        MvcResult result = mockMvc.perform(post("/api/phsusnapsoapservice/getcustomer")
                .contentType("application/json")
                .content(mockRequestBody))
            .andExpect(status().isOk())
            .andExpect(content().json(expectedResponseBody))
            .andReturn();

        if (result.getResponse().getStatus() == 200) {
            logger.info("Test POST /api/phsusnapsoapservice/getcustomer PASSED");
        } else {
            logger.error("Test POST /api/phsusnapsoapservice/getcustomer FAILED");
        }
    }

    @Test
    public void testPHSUsNapSoapServicegetCustomerForMeiedn() throws Exception {
        logger.info("Testing POST /api/phsusnapsoapservice/getcustomerformeiedn");

        // Create mock request body
        String mockRequestBody = objectMapper.writeValueAsString(new GetCustomerForMeiednReq());

        // Expected response body
        String expectedResponseBody = objectMapper.writeValueAsString(new GetCustomerForMeiednRes());

        MvcResult result = mockMvc.perform(post("/api/phsusnapsoapservice/getcustomerformeiedn")
                .contentType("application/json")
                .content(mockRequestBody))
            .andExpect(status().isOk())
            .andExpect(content().json(expectedResponseBody))
            .andReturn();

        if (result.getResponse().getStatus() == 200) {
            logger.info("Test POST /api/phsusnapsoapservice/getcustomerformeiedn PASSED");
        } else {
            logger.error("Test POST /api/phsusnapsoapservice/getcustomerformeiedn FAILED");
        }
    }

    @Test
    public void testPHSUsNapSoapServicedeleteCustomer() throws Exception {
        logger.info("Testing POST /api/phsusnapsoapservice/deletecustomer");

        // Create mock request body
        String mockRequestBody = objectMapper.writeValueAsString(new DeleteCustomerReq());

        // Expected response body
        String expectedResponseBody = objectMapper.writeValueAsString(new StandardResult());

        MvcResult result = mockMvc.perform(post("/api/phsusnapsoapservice/deletecustomer")
                .contentType("application/json")
                .content(mockRequestBody))
            .andExpect(status().isOk())
            .andExpect(content().json(expectedResponseBody))
            .andReturn();

        if (result.getResponse().getStatus() == 200) {
            logger.info("Test POST /api/phsusnapsoapservice/deletecustomer PASSED");
        } else {
            logger.error("Test POST /api/phsusnapsoapservice/deletecustomer FAILED");
        }
    }

    @Test
    public void testPHSUsNapSoapServiceaddMultipleSOCtoCustomer() throws Exception {
        logger.info("Testing POST /api/phsusnapsoapservice/addmultiplesoctocustomer");

        // Create mock request body
        String mockRequestBody = objectMapper.writeValueAsString(new AddMultipleSOCtoCustomerReq());

        // Expected response body
        String expectedResponseBody = objectMapper.writeValueAsString(new StandardResult());

        MvcResult result = mockMvc.perform(post("/api/phsusnapsoapservice/addmultiplesoctocustomer")
                .contentType("application/json")
                .content(mockRequestBody))
            .andExpect(status().isOk())
            .andExpect(content().json(expectedResponseBody))
            .andReturn();

        if (result.getResponse().getStatus() == 200) {
            logger.info("Test POST /api/phsusnapsoapservice/addmultiplesoctocustomer PASSED");
        } else {
            logger.error("Test POST /api/phsusnapsoapservice/addmultiplesoctocustomer FAILED");
        }
    }

    @Test
    public void testPHSUsNapSoapServicedeleteMultipleSOCfromCustomer() throws Exception {
        logger.info("Testing POST /api/phsusnapsoapservice/deletemultiplesocfromcustomer");

        // Create mock request body
        String mockRequestBody = objectMapper.writeValueAsString(new DeleteMultipleSOCfromCustomerReq());

        // Expected response body
        String expectedResponseBody = objectMapper.writeValueAsString(new StandardResult());

        MvcResult result = mockMvc.perform(post("/api/phsusnapsoapservice/deletemultiplesocfromcustomer")
                .contentType("application/json")
                .content(mockRequestBody))
            .andExpect(status().isOk())
            .andExpect(content().json(expectedResponseBody))
            .andReturn();

        if (result.getResponse().getStatus() == 200) {
            logger.info("Test POST /api/phsusnapsoapservice/deletemultiplesocfromcustomer PASSED");
        } else {
            logger.error("Test POST /api/phsusnapsoapservice/deletemultiplesocfromcustomer FAILED");
        }
    }

    @Test
    public void testPHSUsNapSoapServiceaddSOCtoCustomer() throws Exception {
        logger.info("Testing POST /api/phsusnapsoapservice/addsoctocustomer");

        // Create mock request body
        String mockRequestBody = objectMapper.writeValueAsString(new AddSOCtoCustomerReq());

        // Expected response body
        String expectedResponseBody = objectMapper.writeValueAsString(new StandardResult());

        MvcResult result = mockMvc.perform(post("/api/phsusnapsoapservice/addsoctocustomer")
                .contentType("application/json")
                .content(mockRequestBody))
            .andExpect(status().isOk())
            .andExpect(content().json(expectedResponseBody))
            .andReturn();

        if (result.getResponse().getStatus() == 200) {
            logger.info("Test POST /api/phsusnapsoapservice/addsoctocustomer PASSED");
        } else {
            logger.error("Test POST /api/phsusnapsoapservice/addsoctocustomer FAILED");
        }
    }
}