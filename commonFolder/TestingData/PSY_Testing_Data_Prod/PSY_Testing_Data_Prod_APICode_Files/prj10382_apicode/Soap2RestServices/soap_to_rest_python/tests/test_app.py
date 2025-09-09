import unittest
import os
import sys
import logging
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), "..")))
from app import app
from dcls import *

logging.basicConfig(level=logging.INFO)
logger = logging.getLogger()

class ApiTestCase(unittest.TestCase):
    def setUp(self):
        self.app = app.test_client()
        self.app.testing = True

    def test_phsusnapsoapservice_activate(self):
        """Test activate operation."""
        # Create mock request body
        mock_request_body = ActivateReq()
        logger.info("Request Body: %s", mock_request_body.__dict__)

        # Expected response body
        expected_response_body = StandardResult()
        logger.info("Expected Response Body: %s", expected_response_body.__dict__)

        # Send request and capture response
        response = self.app.post("/api/phsusnapsoapservice/activate", json=mock_request_body.__dict__)
        logger.info("Response Status Code: %s", response.status_code)
        logger.info("Response Body: %s", response.get_json())

        # Assertions
        self.assertEqual(response.status_code, 200)
        self.assertEqual(response.get_json(), expected_response_body.__dict__)

    def test_phsusnapsoapservice_reconcilecustomer(self):
        """Test reconcileCustomer operation."""
        # Create mock request body
        mock_request_body = ReconcileCustomerReq()
        logger.info("Request Body: %s", mock_request_body.__dict__)

        # Expected response body
        expected_response_body = StandardResult()
        logger.info("Expected Response Body: %s", expected_response_body.__dict__)

        # Send request and capture response
        response = self.app.post("/api/phsusnapsoapservice/reconcilecustomer", json=mock_request_body.__dict__)
        logger.info("Response Status Code: %s", response.status_code)
        logger.info("Response Body: %s", response.get_json())

        # Assertions
        self.assertEqual(response.status_code, 200)
        self.assertEqual(response.get_json(), expected_response_body.__dict__)

    def test_phsusnapsoapservice_getcustomer(self):
        """Test getCustomer operation."""
        # Create mock request body
        mock_request_body = GetCustomerReq()
        logger.info("Request Body: %s", mock_request_body.__dict__)

        # Expected response body
        expected_response_body = GetCustomerRes()
        logger.info("Expected Response Body: %s", expected_response_body.__dict__)

        # Send request and capture response
        response = self.app.post("/api/phsusnapsoapservice/getcustomer", json=mock_request_body.__dict__)
        logger.info("Response Status Code: %s", response.status_code)
        logger.info("Response Body: %s", response.get_json())

        # Assertions
        self.assertEqual(response.status_code, 200)
        self.assertEqual(response.get_json(), expected_response_body.__dict__)

    def test_phsusnapsoapservice_getcustomerformeiedn(self):
        """Test getCustomerForMeiedn operation."""
        # Create mock request body
        mock_request_body = GetCustomerForMeiednReq()
        logger.info("Request Body: %s", mock_request_body.__dict__)

        # Expected response body
        expected_response_body = GetCustomerForMeiednRes()
        logger.info("Expected Response Body: %s", expected_response_body.__dict__)

        # Send request and capture response
        response = self.app.post("/api/phsusnapsoapservice/getcustomerformeiedn", json=mock_request_body.__dict__)
        logger.info("Response Status Code: %s", response.status_code)
        logger.info("Response Body: %s", response.get_json())

        # Assertions
        self.assertEqual(response.status_code, 200)
        self.assertEqual(response.get_json(), expected_response_body.__dict__)

    def test_phsusnapsoapservice_deletecustomer(self):
        """Test deleteCustomer operation."""
        # Create mock request body
        mock_request_body = DeleteCustomerReq()
        logger.info("Request Body: %s", mock_request_body.__dict__)

        # Expected response body
        expected_response_body = StandardResult()
        logger.info("Expected Response Body: %s", expected_response_body.__dict__)

        # Send request and capture response
        response = self.app.post("/api/phsusnapsoapservice/deletecustomer", json=mock_request_body.__dict__)
        logger.info("Response Status Code: %s", response.status_code)
        logger.info("Response Body: %s", response.get_json())

        # Assertions
        self.assertEqual(response.status_code, 200)
        self.assertEqual(response.get_json(), expected_response_body.__dict__)

    def test_phsusnapsoapservice_addmultiplesoctocustomer(self):
        """Test addMultipleSOCtoCustomer operation."""
        # Create mock request body
        mock_request_body = AddMultipleSoctoCustomerReq()
        logger.info("Request Body: %s", mock_request_body.__dict__)

        # Expected response body
        expected_response_body = StandardResult()
        logger.info("Expected Response Body: %s", expected_response_body.__dict__)

        # Send request and capture response
        response = self.app.post("/api/phsusnapsoapservice/addmultiplesoctocustomer", json=mock_request_body.__dict__)
        logger.info("Response Status Code: %s", response.status_code)
        logger.info("Response Body: %s", response.get_json())

        # Assertions
        self.assertEqual(response.status_code, 200)
        self.assertEqual(response.get_json(), expected_response_body.__dict__)

    def test_phsusnapsoapservice_deletemultiplesocfromcustomer(self):
        """Test deleteMultipleSOCfromCustomer operation."""
        # Create mock request body
        mock_request_body = DeleteMultipleSocfromCustomerReq()
        logger.info("Request Body: %s", mock_request_body.__dict__)

        # Expected response body
        expected_response_body = StandardResult()
        logger.info("Expected Response Body: %s", expected_response_body.__dict__)

        # Send request and capture response
        response = self.app.post("/api/phsusnapsoapservice/deletemultiplesocfromcustomer", json=mock_request_body.__dict__)
        logger.info("Response Status Code: %s", response.status_code)
        logger.info("Response Body: %s", response.get_json())

        # Assertions
        self.assertEqual(response.status_code, 200)
        self.assertEqual(response.get_json(), expected_response_body.__dict__)

    def test_phsusnapsoapservice_addsoctocustomer(self):
        """Test addSOCtoCustomer operation."""
        # Create mock request body
        mock_request_body = AddSoctoCustomerReq()
        logger.info("Request Body: %s", mock_request_body.__dict__)

        # Expected response body
        expected_response_body = StandardResult()
        logger.info("Expected Response Body: %s", expected_response_body.__dict__)

        # Send request and capture response
        response = self.app.post("/api/phsusnapsoapservice/addsoctocustomer", json=mock_request_body.__dict__)
        logger.info("Response Status Code: %s", response.status_code)
        logger.info("Response Body: %s", response.get_json())

        # Assertions
        self.assertEqual(response.status_code, 200)
        self.assertEqual(response.get_json(), expected_response_body.__dict__)

if __name__ == "__main__":
    unittest.main()