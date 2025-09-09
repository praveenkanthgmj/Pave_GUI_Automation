import os
import decimal
import logging
from datetime import datetime
from dataclasses import fields, is_dataclass
from typing import List, Optional, get_type_hints, get_origin, get_args

from fastapi import FastAPI, Response, Request
from fastapi.responses import FileResponse
from xsdata.models import datatype # Changed import
from xsdata.formats.dataclass.serializers import XmlSerializer
from xsdata.formats.dataclass.serializers.config import SerializerConfig
from models import *

# Configure logging
logger = logging.getLogger(__name__)
logging.basicConfig(level=logging.INFO)

app = FastAPI()
# Configure the serializer for pretty-printing
config = SerializerConfig(pretty_print=True)
serializer = XmlSerializer(config=config)

def generate_sample_data(cls):
    """
    Generates sample data for a given dataclass by introspecting its fields.
    This function populates fields with sample values based on their type.
    """
    if not is_dataclass(cls):
        try:
            return cls()
        except TypeError:
            return None

    # Get type hints to resolve forward references ('ClassName' as string)
    try:
        type_hints = get_type_hints(cls, globalns=globals(), localns=locals())
    except (NameError, TypeError):
        type_hints = {f.name: f.type for f in fields(cls)}

    field_values = {}
    for field in fields(cls):
        field_type = type_hints.get(field.name, field.type)
        origin = get_origin(field_type)
        args = get_args(field_type)

        value = None
        if origin in (list, List):
            if args:
                item_type = args[0]
                sample_item = generate_sample_data(item_type)
                value = [sample_item] if sample_item is not None else []
        elif is_dataclass(field_type):
            value = generate_sample_data(field_type)
        else:
            if field_type == str:
                value = f"Sample {field.name}"
            elif field_type == int:
                value = 123
            elif field_type == float:
                value = 123.45
            elif field_type == bool:
                value = True
            elif field_type == datatype.XmlDateTime: # Use qualified name
                value = datatype.XmlDateTime.now()   # Use qualified name
            elif field_type == datetime:
                value = datetime.now()
            elif field_type == decimal.Decimal:
                value = decimal.Decimal("10.50")

        if value is not None:
             field_values[field.name] = value

    try:
        return cls(**field_values)
    except Exception as e:
        logger.error(f"Failed to instantiate {cls.__name__} with sample data: {e}")
        return cls()

def wrap_in_soap_envelope(body_content: str) -> bytes:
    """Wraps XML content in a SOAP envelope."""
    return (
        '<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">\n'
        '  <soap:Body>\n'
        f'{body_content}'
        '  </soap:Body>\n'
        '</soap:Envelope>'
    ).encode('utf-8')

@app.get("/PHSUsNapSoapService", include_in_schema=False)
async def get_wsdl():
    wsdl_path = os.path.join(os.path.dirname(__file__), "artifacts", "phs-nap-omw-dspa.wsdl")
    return FileResponse(wsdl_path, media_type="text/xml")

@app.post("/PHSUsNapSoapService")
async def soap_endpoint(request: Request):
    soap_action = request.headers.get("SOAPAction", "").strip('"')
    return Response(
        content=handle_soap_request(soap_action),
        media_type="text/xml; charset=utf-8"
    )

def handle_soap_request(soap_action: str) -> bytes:
    try:
        operation = resolve_operation(soap_action)
        if not operation:
            raise ValueError(f"Operation not found for SOAPAction: {soap_action}")

        response_obj = process_request(operation["name"])
        
        response_xml = serializer.render(response_obj)
        return wrap_in_soap_envelope(response_xml)
    except Exception as e:
        logger.error(f"Error processing SOAP request: {e}", exc_info=True)
        return wrap_in_soap_envelope(
            f'<soap:Fault>\n'
            f'  <faultcode>soap:Server</faultcode>\n'
            f'  <faultstring>Error processing request: {str(e)}</faultstring>\n'
            f'</soap:Fault>'
        )

def resolve_operation(soap_action: str):
    return {
        'activate': {'name': 'activate'},
        'reconcileCustomer': {'name': 'reconcileCustomer'},
        'getCustomer': {'name': 'getCustomer'},
        'getCustomerForMeiedn': {'name': 'getCustomerForMeiedn'},
        'deleteCustomer': {'name': 'deleteCustomer'},
        'addMultipleSOCtoCustomer': {'name': 'addMultipleSOCtoCustomer'},
        'deleteMultipleSOCfromCustomer': {'name': 'deleteMultipleSOCfromCustomer'},
        'addSOCtoCustomer': {'name': 'addSOCtoCustomer'}
    }.get(soap_action)

def process_request(operation_name: str):
    # Creates an instance of the correct response class with sample data
    if operation_name == 'activate':
        return generate_sample_data(StandardResult)
    elif operation_name == 'reconcileCustomer':
        return generate_sample_data(StandardResult)
    elif operation_name == 'getCustomer':
        return generate_sample_data(GetCustomerRes)
    elif operation_name == 'getCustomerForMeiedn':
        return generate_sample_data(GetCustomerForMeiednRes)
    elif operation_name == 'deleteCustomer':
        return generate_sample_data(StandardResult)
    elif operation_name == 'addMultipleSOCtoCustomer':
        return generate_sample_data(StandardResult)
    elif operation_name == 'deleteMultipleSOCfromCustomer':
        return generate_sample_data(StandardResult)
    elif operation_name == 'addSOCtoCustomer':
        return generate_sample_data(StandardResult)
