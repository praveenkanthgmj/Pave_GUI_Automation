import pytest
import requests
import logging
import xml.etree.ElementTree as ET

# Configure logging
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(levelname)s - %(message)s',
    handlers=[
        logging.StreamHandler(),
        logging.FileHandler("test_results.log")
    ]
)
logger = logging.getLogger(__name__)

SERVICE_URL = "http://127.0.0.1:8000/PHSUsNapSoapService"

OPERATIONS_TO_TEST = [
    ('activate', 'activate'),
    ('reconcileCustomer', 'reconcileCustomer'),
    ('getCustomer', 'getCustomer'),
    ('getCustomerForMeiedn', 'getCustomerForMeiedn'),
    ('deleteCustomer', 'deleteCustomer'),
    ('addMultipleSOCtoCustomer', 'addMultipleSOCtoCustomer'),
    ('deleteMultipleSOCfromCustomer', 'deleteMultipleSOCfromCustomer'),
    ('addSOCtoCustomer', 'addSOCtoCustomer')
]

MINIMAL_SOAP_TEMPLATE = """<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
   <soapenv:Body>
      <{operation} xmlns="http://tempuri.org/"/>
   </soapenv:Body>
</soapenv:Envelope>
"""

def log_response_details(response):
    """Logs detailed response information."""
    logger.info(f"Response Status: {response.status_code}")
    logger.info(f"Response Headers:\n{response.headers}")
    logger.info(f"Response Content:\n{response.text}")
    logger.info("="*80)

@pytest.mark.parametrize("operation_name, soap_action", OPERATIONS_TO_TEST)
def test_soap_operation_reachability(operation_name, soap_action):
    """Tests if SOAP operation endpoint is reachable and returns a valid SOAP response."""
    headers = {
        "Content-Type": "text/xml",
        "SOAPAction": f'{soap_action}'
    }
    body = MINIMAL_SOAP_TEMPLATE.format(operation=operation_name)
    
    try:
        logger.info(f"\n================================================================================")
        logger.info(f"Testing operation: {operation_name} (SOAPAction: '{soap_action}')")
        
        response = requests.post(
            SERVICE_URL,
            headers=headers,
            data=body,
            timeout=10
        )
        
        log_response_details(response)
        
        assert 200 <= response.status_code < 300, f"Expected 2xx status, got {response.status_code}"
        assert 'soap:Envelope' in response.text, "Response is not a valid SOAP envelope"
        assert 'soap:Body' in response.text, "Response is missing a SOAP body"
        assert 'soap:Fault' not in response.text, "SOAP Fault detected in response"
            
        logger.info(f"✔️  {operation_name} [{response.status_code}] - Test Passed")
    except requests.exceptions.RequestException as e:
        logger.error(f"Operation '{operation_name}' failed with connection error: {str(e)}")
        pytest.fail(f"Connection to {SERVICE_URL} failed: {str(e)}")
    except Exception as e:
        logger.error(f"Test for '{operation_name}' failed with exception: {str(e)}")
        pytest.fail(f"Test for '{operation_name}' failed: {str(e)}")
