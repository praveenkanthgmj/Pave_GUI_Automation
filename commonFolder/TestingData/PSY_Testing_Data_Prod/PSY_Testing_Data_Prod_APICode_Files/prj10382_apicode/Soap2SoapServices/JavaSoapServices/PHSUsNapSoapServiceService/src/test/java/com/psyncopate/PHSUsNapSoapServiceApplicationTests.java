package com.psyncopate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.springframework.http.*;
import org.springframework.test.annotation.DirtiesContext;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(
    classes = PHSUsNapSoapServiceApplication.class,
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@DirtiesContext
public class PHSUsNapSoapServiceApplicationTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @RegisterExtension
    static TestResultLogger testLogger = new TestResultLogger();


    @Test
    void testactivate() {
        String soapRequest = """
            <soapenv:Envelope 
                xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                xmlns:ser="http://www.apertio.com/webservice/PHSUsNapSoap/v1">
                <soapenv:Header/>
                <soapenv:Body>
                    <ser:ActivateReq></ser:ActivateReq>
                </soapenv:Body>
            </soapenv:Envelope>
            """;

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_XML);
        headers.add("SOAPAction", "");

        // Send request
        ResponseEntity<String> response = restTemplate.postForEntity(
            "/services/PHSUsNapSoapService",
            new HttpEntity<>(soapRequest, headers),
            String.class
        );

        // Verify
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof String, "Got response " + response.getBody());
        testLogger.logMessage("testactivate", "Got response: " + response.getBody());

        // Add XML response assertions if needed

    }

    @Test
    void testreconcileCustomer() {
        String soapRequest = """
            <soapenv:Envelope 
                xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                xmlns:ser="http://www.apertio.com/webservice/PHSUsNapSoap/v1">
                <soapenv:Header/>
                <soapenv:Body>
                    <ser:ReconcileCustomerReq></ser:ReconcileCustomerReq>
                </soapenv:Body>
            </soapenv:Envelope>
            """;

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_XML);
        headers.add("SOAPAction", "");

        // Send request
        ResponseEntity<String> response = restTemplate.postForEntity(
            "/services/PHSUsNapSoapService",
            new HttpEntity<>(soapRequest, headers),
            String.class
        );

        // Verify
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof String, "Got response " + response.getBody());
        testLogger.logMessage("testactivate", "Got response: " + response.getBody());

        // Add XML response assertions if needed

    }

    @Test
    void testgetCustomer() {
        String soapRequest = """
            <soapenv:Envelope 
                xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                xmlns:ser="http://www.apertio.com/webservice/PHSUsNapSoap/v1">
                <soapenv:Header/>
                <soapenv:Body>
                    <ser:GetCustomerReq></ser:GetCustomerReq>
                </soapenv:Body>
            </soapenv:Envelope>
            """;

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_XML);
        headers.add("SOAPAction", "");

        // Send request
        ResponseEntity<String> response = restTemplate.postForEntity(
            "/services/PHSUsNapSoapService",
            new HttpEntity<>(soapRequest, headers),
            String.class
        );

        // Verify
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof String, "Got response " + response.getBody());
        testLogger.logMessage("testactivate", "Got response: " + response.getBody());

        // Add XML response assertions if needed

    }

    @Test
    void testgetCustomerForMeiedn() {
        String soapRequest = """
            <soapenv:Envelope 
                xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                xmlns:ser="http://www.apertio.com/webservice/PHSUsNapSoap/v1">
                <soapenv:Header/>
                <soapenv:Body>
                    <ser:GetCustomerForMeiednReq></ser:GetCustomerForMeiednReq>
                </soapenv:Body>
            </soapenv:Envelope>
            """;

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_XML);
        headers.add("SOAPAction", "");

        // Send request
        ResponseEntity<String> response = restTemplate.postForEntity(
            "/services/PHSUsNapSoapService",
            new HttpEntity<>(soapRequest, headers),
            String.class
        );

        // Verify
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof String, "Got response " + response.getBody());
        testLogger.logMessage("testactivate", "Got response: " + response.getBody());

        // Add XML response assertions if needed

    }

    @Test
    void testdeleteCustomer() {
        String soapRequest = """
            <soapenv:Envelope 
                xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                xmlns:ser="http://www.apertio.com/webservice/PHSUsNapSoap/v1">
                <soapenv:Header/>
                <soapenv:Body>
                    <ser:DeleteCustomerReq></ser:DeleteCustomerReq>
                </soapenv:Body>
            </soapenv:Envelope>
            """;

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_XML);
        headers.add("SOAPAction", "");

        // Send request
        ResponseEntity<String> response = restTemplate.postForEntity(
            "/services/PHSUsNapSoapService",
            new HttpEntity<>(soapRequest, headers),
            String.class
        );

        // Verify
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof String, "Got response " + response.getBody());
        testLogger.logMessage("testactivate", "Got response: " + response.getBody());

        // Add XML response assertions if needed

    }

    @Test
    void testaddMultipleSOCtoCustomer() {
        String soapRequest = """
            <soapenv:Envelope 
                xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                xmlns:ser="http://www.apertio.com/webservice/PHSUsNapSoap/v1">
                <soapenv:Header/>
                <soapenv:Body>
                    <ser:AddMultipleSOCtoCustomerReq></ser:AddMultipleSOCtoCustomerReq>
                </soapenv:Body>
            </soapenv:Envelope>
            """;

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_XML);
        headers.add("SOAPAction", "");

        // Send request
        ResponseEntity<String> response = restTemplate.postForEntity(
            "/services/PHSUsNapSoapService",
            new HttpEntity<>(soapRequest, headers),
            String.class
        );

        // Verify
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof String, "Got response " + response.getBody());
        testLogger.logMessage("testactivate", "Got response: " + response.getBody());

        // Add XML response assertions if needed

    }

    @Test
    void testdeleteMultipleSOCfromCustomer() {
        String soapRequest = """
            <soapenv:Envelope 
                xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                xmlns:ser="http://www.apertio.com/webservice/PHSUsNapSoap/v1">
                <soapenv:Header/>
                <soapenv:Body>
                    <ser:DeleteMultipleSOCfromCustomerReq></ser:DeleteMultipleSOCfromCustomerReq>
                </soapenv:Body>
            </soapenv:Envelope>
            """;

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_XML);
        headers.add("SOAPAction", "");

        // Send request
        ResponseEntity<String> response = restTemplate.postForEntity(
            "/services/PHSUsNapSoapService",
            new HttpEntity<>(soapRequest, headers),
            String.class
        );

        // Verify
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof String, "Got response " + response.getBody());
        testLogger.logMessage("testactivate", "Got response: " + response.getBody());

        // Add XML response assertions if needed

    }

    @Test
    void testaddSOCtoCustomer() {
        String soapRequest = """
            <soapenv:Envelope 
                xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                xmlns:ser="http://www.apertio.com/webservice/PHSUsNapSoap/v1">
                <soapenv:Header/>
                <soapenv:Body>
                    <ser:AddSOCtoCustomerReq></ser:AddSOCtoCustomerReq>
                </soapenv:Body>
            </soapenv:Envelope>
            """;

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_XML);
        headers.add("SOAPAction", "");

        // Send request
        ResponseEntity<String> response = restTemplate.postForEntity(
            "/services/PHSUsNapSoapService",
            new HttpEntity<>(soapRequest, headers),
            String.class
        );

        // Verify
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof String, "Got response " + response.getBody());
        testLogger.logMessage("testactivate", "Got response: " + response.getBody());

        // Add XML response assertions if needed

    }
}