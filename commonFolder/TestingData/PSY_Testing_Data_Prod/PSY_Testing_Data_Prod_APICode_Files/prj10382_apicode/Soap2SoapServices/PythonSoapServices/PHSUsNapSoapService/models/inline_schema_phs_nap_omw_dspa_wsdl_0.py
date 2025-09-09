from dataclasses import dataclass, field
from decimal import Decimal
from typing import Optional, Union

from xsdata.models.datatype import XmlDate, XmlDateTime

__NAMESPACE__ = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"


@dataclass
class AddressType:
    class Meta:
        name = "addressType"

    address_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "addressId",
            "type": "Element",
            "namespace": "",
        },
    )
    is_active: Optional[bool] = field(
        default=None,
        metadata={
            "name": "isActive",
            "type": "Element",
            "namespace": "",
        },
    )
    street_address1: Optional[str] = field(
        default=None,
        metadata={
            "name": "streetAddress1",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    street_address2: Optional[str] = field(
        default=None,
        metadata={
            "name": "streetAddress2",
            "type": "Element",
            "namespace": "",
        },
    )
    city: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    state: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    county: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    zip_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "zipCode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    lat: Optional[Decimal] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    long: Optional[Decimal] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    uncertainty_id: Optional[str] = field(
        default=None,
        metadata={
            "name": "uncertaintyId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class EquipmentConfigurationType:
    class Meta:
        name = "equipmentConfigurationType"

    access_mode: Optional[str] = field(
        default=None,
        metadata={
            "name": "accessMode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    is_blacklisted: bool = field(
        default=False,
        metadata={
            "name": "isBlacklisted",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    status: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    radio_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "radioType",
            "type": "Element",
            "namespace": "",
        },
    )


@dataclass
class SocDataType:
    class Meta:
        name = "socDataType"

    soc_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "socCode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    is_danger: Optional[bool] = field(
        default=None,
        metadata={
            "name": "isDANGER",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class SocFaultType:
    class Meta:
        name = "socFaultType"

    error_code: Optional[int] = field(
        default=None,
        metadata={
            "name": "errorCode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    error_message: Optional[str] = field(
        default=None,
        metadata={
            "name": "errorMessage",
            "type": "Element",
            "namespace": "",
        },
    )
    soc_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "socCode",
            "type": "Element",
            "namespace": "",
        },
    )


@dataclass
class SocWithBackDatedFlagType:
    class Meta:
        name = "socWithBackDatedFlagType"

    soc_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "socCode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    is_back_dated_flag: Optional[bool] = field(
        default=None,
        metadata={
            "name": "isBackDatedFlag",
            "type": "Element",
            "namespace": "",
        },
    )
    expiration_time: Optional[Union[XmlDateTime, str]] = field(
        default=None,
        metadata={
            "name": "expirationTime",
            "type": "Element",
            "namespace": "",
            "pattern": r"U0000|u0000",
        },
    )
    reset_flag: Optional[bool] = field(
        default=None,
        metadata={
            "name": "resetFlag",
            "type": "Element",
            "namespace": "",
        },
    )
    adjust_value: Optional[int] = field(
        default=None,
        metadata={
            "name": "adjustValue",
            "type": "Element",
            "namespace": "",
        },
    )
    adjust_value_expiration_time: Optional[Union[XmlDateTime, str]] = field(
        default=None,
        metadata={
            "name": "adjustValueExpirationTime",
            "type": "Element",
            "namespace": "",
            "pattern": r"U0000|u0000",
        },
    )
    device: list[str] = field(
        default_factory=list,
        metadata={
            "type": "Element",
            "namespace": "",
            "max_occurs": 5,
        },
    )


@dataclass
class TransRefType:
    class Meta:
        name = "transRefType"

    client_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "clientName",
            "type": "Element",
            "namespace": "",
            "required": True,
            "min_length": 1,
            "max_length": 30,
        },
    )
    client_request_id: Optional[str] = field(
        default=None,
        metadata={
            "name": "clientRequestId",
            "type": "Element",
            "namespace": "",
            "required": True,
            "min_length": 1,
            "max_length": 50,
        },
    )
    server_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "serverName",
            "type": "Element",
            "namespace": "",
            "min_length": 1,
            "max_length": 30,
        },
    )
    server_response_id: Optional[str] = field(
        default=None,
        metadata={
            "name": "serverResponseId",
            "type": "Element",
            "namespace": "",
            "min_length": 1,
            "max_length": 50,
        },
    )


@dataclass
class UnitAllocationDataType:
    class Meta:
        name = "unitAllocationDataType"

    unit_allocation_type: Optional[int] = field(
        default=None,
        metadata={
            "name": "unitAllocationType",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    unit_allocation_value: Optional[str] = field(
        default=None,
        metadata={
            "name": "unitAllocationValue",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"(U0000)|(u0000)|([0-9]){1,10}",
        },
    )


@dataclass
class ActivateReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    first_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "firstName",
            "type": "Element",
            "namespace": "",
        },
    )
    middle_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "middleName",
            "type": "Element",
            "namespace": "",
        },
    )
    last_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "lastName",
            "type": "Element",
            "namespace": "",
        },
    )
    birth_date: Optional[Union[XmlDate, str]] = field(
        default=None,
        metadata={
            "name": "birthDate",
            "type": "Element",
            "namespace": "",
            "pattern": r"U0000|u0000",
        },
    )
    zip_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "zipCode",
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,15}",
        },
    )
    meiedn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{1,15}",
        },
    )
    eim_serial: Optional[str] = field(
        default=None,
        metadata={
            "name": "eimSerial",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"(U0000)|(u0000)|([0-9]){1,20}",
        },
    )
    status_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "statusCode",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[ASCO]",
        },
    )
    soc_code: list[str] = field(
        default_factory=list,
        metadata={
            "name": "socCode",
            "type": "Element",
            "namespace": "",
            "max_occurs": 200,
        },
    )
    soc_with_back_dated_flag: list[SocWithBackDatedFlagType] = field(
        default_factory=list,
        metadata={
            "name": "socWithBackDatedFlag",
            "type": "Element",
            "namespace": "",
            "max_occurs": 200,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    converted: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    account_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "accountType",
            "type": "Element",
            "namespace": "",
        },
    )
    account_sub_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "accountSubType",
            "type": "Element",
            "namespace": "",
        },
    )
    ban: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,10}",
        },
    )
    plan_indicator: Optional[str] = field(
        default=None,
        metadata={
            "name": "planIndicator",
            "type": "Element",
            "namespace": "",
        },
    )
    bill_cycle_close_day: Optional[int] = field(
        default=None,
        metadata={
            "name": "billCycleCloseDay",
            "type": "Element",
            "namespace": "",
        },
    )
    unit_allocation: list[UnitAllocationDataType] = field(
        default_factory=list,
        metadata={
            "name": "unitAllocation",
            "type": "Element",
            "namespace": "",
            "max_occurs": 10,
        },
    )
    meiedn_pairs: Optional[str] = field(
        default=None,
        metadata={
            "name": "meiednPairs",
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{10}",
        },
    )
    pair_flags: Optional[int] = field(
        default=None,
        metadata={
            "name": "pairFlags",
            "type": "Element",
            "namespace": "",
        },
    )
    language: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "length": 3,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class AddMultipleSoctoCustomerReq:
    class Meta:
        name = "AddMultipleSOCtoCustomerReq"
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    soc_code: list[str] = field(
        default_factory=list,
        metadata={
            "name": "socCode",
            "type": "Element",
            "namespace": "",
            "max_occurs": 200,
        },
    )
    soc_with_back_dated_flag: list[SocWithBackDatedFlagType] = field(
        default_factory=list,
        metadata={
            "name": "socWithBackDatedFlag",
            "type": "Element",
            "namespace": "",
            "max_occurs": 200,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class AddSoctoCustomerReq:
    class Meta:
        name = "AddSOCtoCustomerReq"
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    soc_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "socCode",
            "type": "Element",
            "namespace": "",
        },
    )
    soc_with_back_dated_flag: Optional[SocWithBackDatedFlagType] = field(
        default=None,
        metadata={
            "name": "socWithBackDatedFlag",
            "type": "Element",
            "namespace": "",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class DeleteCustomerReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class DeleteMultipleSocfromCustomerReq:
    class Meta:
        name = "DeleteMultipleSOCfromCustomerReq"
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    soc_code: list[str] = field(
        default_factory=list,
        metadata={
            "name": "socCode",
            "type": "Element",
            "namespace": "",
            "max_occurs": 200,
        },
    )
    soc_with_back_dated_flag: list[SocWithBackDatedFlagType] = field(
        default_factory=list,
        metadata={
            "name": "socWithBackDatedFlag",
            "type": "Element",
            "namespace": "",
            "max_occurs": 200,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class DeleteSocfromCustomerReq:
    class Meta:
        name = "DeleteSOCfromCustomerReq"
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    soc_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "socCode",
            "type": "Element",
            "namespace": "",
        },
    )
    soc_with_back_dated_flag: Optional[SocWithBackDatedFlagType] = field(
        default=None,
        metadata={
            "name": "socWithBackDatedFlag",
            "type": "Element",
            "namespace": "",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class DeleteSmallCellReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    msisdn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{1,15}",
        },
    )
    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
        },
    )
    oui: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    serial_number: Optional[str] = field(
        default=None,
        metadata={
            "name": "serialNumber",
            "type": "Element",
            "namespace": "",
        },
    )
    csg_id: Optional[str] = field(
        default=None,
        metadata={
            "name": "csgId",
            "type": "Element",
            "namespace": "",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class Fault:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    error_code: Optional[int] = field(
        default=None,
        metadata={
            "name": "errorCode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    error_message: Optional[str] = field(
        default=None,
        metadata={
            "name": "errorMessage",
            "type": "Element",
            "namespace": "",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class GetCustSocReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class GetCustSocRes:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    result_code: Optional[int] = field(
        default=None,
        metadata={
            "name": "resultCode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    soc_code: list[str] = field(
        default_factory=list,
        metadata={
            "name": "socCode",
            "type": "Element",
            "namespace": "",
            "min_occurs": 1,
            "max_occurs": 200,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class GetCustomerForMeiednReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    meiedn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{10}",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class GetCustomerReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class GetNapsocsReq:
    class Meta:
        name = "GetNAPSOCsReq"
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class GetNapsocsRes:
    class Meta:
        name = "GetNAPSOCsRes"
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    result_code: Optional[int] = field(
        default=None,
        metadata={
            "name": "resultCode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    soc_data: list[SocDataType] = field(
        default_factory=list,
        metadata={
            "name": "socData",
            "type": "Element",
            "namespace": "",
            "min_occurs": 1,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class GetSmallCellReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
        },
    )
    msisdn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{1,15}",
        },
    )
    oui: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    serial_number: Optional[str] = field(
        default=None,
        metadata={
            "name": "serialNumber",
            "type": "Element",
            "namespace": "",
        },
    )
    csg_id: Optional[str] = field(
        default=None,
        metadata={
            "name": "csgId",
            "type": "Element",
            "namespace": "",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class ReconcileCustomerReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    first_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "firstName",
            "type": "Element",
            "namespace": "",
        },
    )
    middle_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "middleName",
            "type": "Element",
            "namespace": "",
        },
    )
    last_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "lastName",
            "type": "Element",
            "namespace": "",
        },
    )
    birth_date: Optional[Union[XmlDate, str]] = field(
        default=None,
        metadata={
            "name": "birthDate",
            "type": "Element",
            "namespace": "",
            "pattern": r"U0000|u0000",
        },
    )
    zip_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "zipCode",
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,15}",
        },
    )
    meiedn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{1,15}",
        },
    )
    eim_serial: Optional[str] = field(
        default=None,
        metadata={
            "name": "eimSerial",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"(U0000)|(u0000)|([0-9]){1,20}",
        },
    )
    status_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "statusCode",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[ASCO]",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    converted: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    account_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "accountType",
            "type": "Element",
            "namespace": "",
        },
    )
    account_sub_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "accountSubType",
            "type": "Element",
            "namespace": "",
        },
    )
    friendly_first_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "friendlyFirstName",
            "type": "Element",
            "namespace": "",
        },
    )
    friendly_middle_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "friendlyMiddleName",
            "type": "Element",
            "namespace": "",
        },
    )
    friendly_last_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "friendlyLastName",
            "type": "Element",
            "namespace": "",
        },
    )
    registration_status: Optional[str] = field(
        default=None,
        metadata={
            "name": "registrationStatus",
            "type": "Element",
            "namespace": "",
        },
    )
    email: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    question: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    answer: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    password: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    soc_code: list[str] = field(
        default_factory=list,
        metadata={
            "name": "socCode",
            "type": "Element",
            "namespace": "",
            "max_occurs": 200,
        },
    )
    soc_with_back_dated_flag: list[SocWithBackDatedFlagType] = field(
        default_factory=list,
        metadata={
            "name": "socWithBackDatedFlag",
            "type": "Element",
            "namespace": "",
            "max_occurs": 200,
        },
    )
    ban: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,10}",
        },
    )
    plan_indicator: Optional[str] = field(
        default=None,
        metadata={
            "name": "planIndicator",
            "type": "Element",
            "namespace": "",
        },
    )
    multiline_cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "multilineCustType",
            "type": "Element",
            "namespace": "",
        },
    )
    registration_info: Optional[str] = field(
        default=None,
        metadata={
            "name": "registrationInfo",
            "type": "Element",
            "namespace": "",
        },
    )
    sub_status_reason_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "subStatusReasonCode",
            "type": "Element",
            "namespace": "",
        },
    )
    override_conflict: Optional[bool] = field(
        default=None,
        metadata={
            "name": "overrideConflict",
            "type": "Element",
            "namespace": "",
        },
    )
    bill_cycle_close_day: Optional[int] = field(
        default=None,
        metadata={
            "name": "billCycleCloseDay",
            "type": "Element",
            "namespace": "",
        },
    )
    unit_allocation: list[UnitAllocationDataType] = field(
        default_factory=list,
        metadata={
            "name": "unitAllocation",
            "type": "Element",
            "namespace": "",
            "max_occurs": 10,
        },
    )
    meiedn_pairs: Optional[str] = field(
        default=None,
        metadata={
            "name": "meiednPairs",
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{10}",
        },
    )
    pair_flags: Optional[int] = field(
        default=None,
        metadata={
            "name": "pairFlags",
            "type": "Element",
            "namespace": "",
        },
    )
    language: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "length": 3,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class SmallCellEventTriggerReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
        },
    )
    msisdn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{1,15}",
        },
    )
    oui: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    serial_number: Optional[str] = field(
        default=None,
        metadata={
            "name": "serialNumber",
            "type": "Element",
            "namespace": "",
        },
    )
    csg_id: Optional[str] = field(
        default=None,
        metadata={
            "name": "csgId",
            "type": "Element",
            "namespace": "",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class SocFaults:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    result_code: Optional[int] = field(
        default=None,
        metadata={
            "name": "resultCode",
            "type": "Element",
            "namespace": "",
        },
    )
    soc_fault: list[SocFaultType] = field(
        default_factory=list,
        metadata={
            "name": "socFault",
            "type": "Element",
            "namespace": "",
            "min_occurs": 1,
            "max_occurs": 200,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class StandardResult:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    result_code: Optional[int] = field(
        default=None,
        metadata={
            "name": "resultCode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateAccountTypeSubTypeAndZipreq:
    class Meta:
        name = "UpdateAccountTypeSubTypeAndZIPReq"
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    account_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "accountType",
            "type": "Element",
            "namespace": "",
        },
    )
    account_sub_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "accountSubType",
            "type": "Element",
            "namespace": "",
        },
    )
    zip_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "zipCode",
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,15}",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateAnswerReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    answer: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateBanreq:
    class Meta:
        name = "UpdateBANReq"
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    ban: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,10}",
        },
    )
    bill_cycle_close_day: Optional[int] = field(
        default=None,
        metadata={
            "name": "billCycleCloseDay",
            "type": "Element",
            "namespace": "",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateBillCycleCloseDayReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    ban: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"(U0000)|(u0000)|([0-9]){1,10}",
        },
    )
    bill_cycle_close_day: Optional[int] = field(
        default=None,
        metadata={
            "name": "billCycleCloseDay",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateCustomerProfileReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    friendly_first_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "friendlyFirstName",
            "type": "Element",
            "namespace": "",
        },
    )
    friendly_middle_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "friendlyMiddleName",
            "type": "Element",
            "namespace": "",
        },
    )
    friendly_last_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "friendlyLastName",
            "type": "Element",
            "namespace": "",
        },
    )
    registration_status: Optional[str] = field(
        default=None,
        metadata={
            "name": "registrationStatus",
            "type": "Element",
            "namespace": "",
        },
    )
    birth_date: Optional[Union[XmlDate, str]] = field(
        default=None,
        metadata={
            "name": "birthDate",
            "type": "Element",
            "namespace": "",
            "pattern": r"U0000|u0000",
        },
    )
    zip_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "zipCode",
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,15}",
        },
    )
    email: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    question: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    answer: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    password: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    multiline_cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "multilineCustType",
            "type": "Element",
            "namespace": "",
        },
    )
    language: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "length": 3,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateCustomerReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    first_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "firstName",
            "type": "Element",
            "namespace": "",
        },
    )
    middle_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "middleName",
            "type": "Element",
            "namespace": "",
        },
    )
    last_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "lastName",
            "type": "Element",
            "namespace": "",
        },
    )
    birth_date: Optional[Union[XmlDate, str]] = field(
        default=None,
        metadata={
            "name": "birthDate",
            "type": "Element",
            "namespace": "",
            "pattern": r"U0000|u0000",
        },
    )
    zip_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "zipCode",
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,15}",
        },
    )
    meiedn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{1,15}",
        },
    )
    eim_serial: Optional[str] = field(
        default=None,
        metadata={
            "name": "eimSerial",
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,20}",
        },
    )
    status_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "statusCode",
            "type": "Element",
            "namespace": "",
            "pattern": r"[ASCO]",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    account_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "accountType",
            "type": "Element",
            "namespace": "",
        },
    )
    account_sub_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "accountSubType",
            "type": "Element",
            "namespace": "",
        },
    )
    ban: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,10}",
        },
    )
    plan_indicator: Optional[str] = field(
        default=None,
        metadata={
            "name": "planIndicator",
            "type": "Element",
            "namespace": "",
        },
    )
    sub_status_reason_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "subStatusReasonCode",
            "type": "Element",
            "namespace": "",
        },
    )
    converted: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    bill_cycle_close_day: Optional[int] = field(
        default=None,
        metadata={
            "name": "billCycleCloseDay",
            "type": "Element",
            "namespace": "",
        },
    )
    unit_allocation: list[UnitAllocationDataType] = field(
        default_factory=list,
        metadata={
            "name": "unitAllocation",
            "type": "Element",
            "namespace": "",
            "max_occurs": 10,
        },
    )
    meiedn_pairs: Optional[str] = field(
        default=None,
        metadata={
            "name": "meiednPairs",
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{10}",
        },
    )
    pair_flags: Optional[int] = field(
        default=None,
        metadata={
            "name": "pairFlags",
            "type": "Element",
            "namespace": "",
        },
    )
    language: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "length": 3,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateCustomerSocsReq:
    class Meta:
        name = "UpdateCustomerSOCsReq"
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    socs: Optional[SocWithBackDatedFlagType] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateCustomerTypeAndPireq:
    class Meta:
        name = "UpdateCustomerTypeAndPIReq"
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    plan_indicator: Optional[str] = field(
        default=None,
        metadata={
            "name": "planIndicator",
            "type": "Element",
            "namespace": "",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    new_cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "newCustType",
            "type": "Element",
            "namespace": "",
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateEmailReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    email: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateIesiEimSerialReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{1,15}",
        },
    )
    old_iesi: Optional[str] = field(
        default=None,
        metadata={
            "name": "oldIesi",
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{1,15}",
        },
    )
    eim_serial: Optional[str] = field(
        default=None,
        metadata={
            "name": "eimSerial",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"(U0000)|(u0000)|([0-9]){1,20}",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateMeiednpairsReq:
    class Meta:
        name = "UpdateMEIEDNPairsReq"
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    msisdn_pairs: Optional[str] = field(
        default=None,
        metadata={
            "name": "msisdnPairs",
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{10}",
        },
    )
    pair_flags: Optional[int] = field(
        default=None,
        metadata={
            "name": "pairFlags",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateMarketingClassReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    meiedn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    marketing_class: Optional[int] = field(
        default=None,
        metadata={
            "name": "marketingClass",
            "type": "Element",
            "namespace": "",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateMeiednReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    meiedn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{10}",
        },
    )
    old_meiedn: Optional[str] = field(
        default=None,
        metadata={
            "name": "oldMeiedn",
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{10}",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdatePasswordReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    password: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateQuestionReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    question: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateSmallCellAddressReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    msisdn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{1,15}",
        },
    )
    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
        },
    )
    oui: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    serial_number: Optional[str] = field(
        default=None,
        metadata={
            "name": "serialNumber",
            "type": "Element",
            "namespace": "",
        },
    )
    csg_id: Optional[str] = field(
        default=None,
        metadata={
            "name": "csgId",
            "type": "Element",
            "namespace": "",
        },
    )
    address: Optional[AddressType] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateStatusReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    status_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "statusCode",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[ASCO]",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    sub_status_reason_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "subStatusReasonCode",
            "type": "Element",
            "namespace": "",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateThrottleAndBillCycleEndReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    throttle_flag: Optional[bool] = field(
        default=None,
        metadata={
            "name": "throttleFlag",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    bill_cycle_end_date: Optional[Union[XmlDateTime, str]] = field(
        default=None,
        metadata={
            "name": "billCycleEndDate",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"U0000|u0000",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class CustProfileType:
    class Meta:
        name = "custProfileType"

    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    msisdn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{1,15}",
        },
    )
    eim_serial: Optional[str] = field(
        default=None,
        metadata={
            "name": "eimSerial",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"(U0000)|(u0000)|([0-9]){1,20}",
        },
    )
    cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "custType",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[1-3]",
        },
    )
    first_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "firstName",
            "type": "Element",
            "namespace": "",
        },
    )
    middle_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "middleName",
            "type": "Element",
            "namespace": "",
        },
    )
    last_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "lastName",
            "type": "Element",
            "namespace": "",
        },
    )
    friendly_first_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "friendlyFirstName",
            "type": "Element",
            "namespace": "",
        },
    )
    friendly_middle_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "friendlyMiddleName",
            "type": "Element",
            "namespace": "",
        },
    )
    friendly_last_name: Optional[str] = field(
        default=None,
        metadata={
            "name": "friendlyLastName",
            "type": "Element",
            "namespace": "",
        },
    )
    registration_status: Optional[str] = field(
        default=None,
        metadata={
            "name": "registrationStatus",
            "type": "Element",
            "namespace": "",
        },
    )
    birth_date: Optional[Union[XmlDate, str]] = field(
        default=None,
        metadata={
            "name": "birthDate",
            "type": "Element",
            "namespace": "",
            "pattern": r"U0000|u0000",
        },
    )
    zip_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "zipCode",
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,15}",
        },
    )
    status_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "statusCode",
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[ASCO]",
        },
    )
    email: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    question: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    answer: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    password: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    account_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "accountType",
            "type": "Element",
            "namespace": "",
        },
    )
    account_sub_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "accountSubType",
            "type": "Element",
            "namespace": "",
        },
    )
    socs: list[str] = field(
        default_factory=list,
        metadata={
            "type": "Element",
            "namespace": "",
            "max_occurs": 200,
        },
    )
    ban: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "pattern": r"(U0000)|(u0000)|([0-9]){1,10}",
        },
    )
    plan_indicator: Optional[str] = field(
        default=None,
        metadata={
            "name": "planIndicator",
            "type": "Element",
            "namespace": "",
        },
    )
    multiline_cust_type: Optional[str] = field(
        default=None,
        metadata={
            "name": "multilineCustType",
            "type": "Element",
            "namespace": "",
        },
    )
    sub_status_reason_code: Optional[str] = field(
        default=None,
        metadata={
            "name": "subStatusReasonCode",
            "type": "Element",
            "namespace": "",
        },
    )
    bill_cycle_close_day: Optional[int] = field(
        default=None,
        metadata={
            "name": "billCycleCloseDay",
            "type": "Element",
            "namespace": "",
        },
    )
    unit_allocation: list[UnitAllocationDataType] = field(
        default_factory=list,
        metadata={
            "name": "unitAllocation",
            "type": "Element",
            "namespace": "",
            "max_occurs": 10,
        },
    )
    msisdn_pairs: Optional[str] = field(
        default=None,
        metadata={
            "name": "msisdnPairs",
            "type": "Element",
            "namespace": "",
            "pattern": r"[0-9]{10}",
        },
    )
    pair_flags: Optional[int] = field(
        default=None,
        metadata={
            "name": "pairFlags",
            "type": "Element",
            "namespace": "",
        },
    )
    language: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "length": 3,
        },
    )


@dataclass
class EquipmentType:
    class Meta:
        name = "equipmentType"

    oui: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    serial_number: Optional[str] = field(
        default=None,
        metadata={
            "name": "serialNumber",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    csg_id: Optional[str] = field(
        default=None,
        metadata={
            "name": "csgId",
            "type": "Element",
            "namespace": "",
        },
    )
    sku: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    imei: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    configuration: Optional[EquipmentConfigurationType] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class EquipmentWithAddressType:
    class Meta:
        name = "equipmentWithAddressType"

    oui: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    serial_number: Optional[str] = field(
        default=None,
        metadata={
            "name": "serialNumber",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    csg_id: Optional[str] = field(
        default=None,
        metadata={
            "name": "csgId",
            "type": "Element",
            "namespace": "",
        },
    )
    sku: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    imei: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
        },
    )
    configuration: Optional[EquipmentConfigurationType] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    address: list[AddressType] = field(
        default_factory=list,
        metadata={
            "type": "Element",
            "namespace": "",
            "max_occurs": 5,
        },
    )


@dataclass
class AddCustomerSmallCellReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    msisdn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{1,15}",
        },
    )
    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
        },
    )
    equipment: list[EquipmentWithAddressType] = field(
        default_factory=list,
        metadata={
            "type": "Element",
            "namespace": "",
            "min_occurs": 1,
            "max_occurs": 50,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class GetCustomerForMeiednRes:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_profile: Optional[CustProfileType] = field(
        default=None,
        metadata={
            "name": "customerProfile",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    result_code: Optional[int] = field(
        default=None,
        metadata={
            "name": "resultCode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class GetCustomerRes:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    customer_profile: Optional[CustProfileType] = field(
        default=None,
        metadata={
            "name": "customerProfile",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    result_code: Optional[int] = field(
        default=None,
        metadata={
            "name": "resultCode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class GetSmallCellRes:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    owner_iesi: Optional[str] = field(
        default=None,
        metadata={
            "name": "ownerIesi",
            "type": "Element",
            "namespace": "",
        },
    )
    owner_meiedn: Optional[str] = field(
        default=None,
        metadata={
            "name": "ownerMeiedn",
            "type": "Element",
            "namespace": "",
        },
    )
    equipment: list[EquipmentWithAddressType] = field(
        default_factory=list,
        metadata={
            "type": "Element",
            "namespace": "",
            "max_occurs": 50,
        },
    )
    result_code: Optional[int] = field(
        default=None,
        metadata={
            "name": "resultCode",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class ReconcileSmallCellReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    msisdn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{1,15}",
        },
    )
    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
        },
    )
    equipment: list[EquipmentWithAddressType] = field(
        default_factory=list,
        metadata={
            "type": "Element",
            "namespace": "",
            "min_occurs": 1,
            "max_occurs": 50,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class SwapCustomerSmallCellReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    msisdn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{1,15}",
        },
    )
    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
        },
    )
    old_oui: Optional[str] = field(
        default=None,
        metadata={
            "name": "oldOui",
            "type": "Element",
            "namespace": "",
        },
    )
    old_serial_number: Optional[str] = field(
        default=None,
        metadata={
            "name": "oldSerialNumber",
            "type": "Element",
            "namespace": "",
        },
    )
    old_csg_id: Optional[str] = field(
        default=None,
        metadata={
            "name": "oldCsgId",
            "type": "Element",
            "namespace": "",
        },
    )
    equipment: Optional[EquipmentType] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )


@dataclass
class UpdateCustomerSmallCellReq:
    class Meta:
        namespace = "http://www.apertio.com/webservice/PHSUsNapSoap/v1"

    msisdn: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{10}",
        },
    )
    iesi: Optional[str] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
            "pattern": r"[0-9]{1,15}",
        },
    )
    customer_id: Optional[int] = field(
        default=None,
        metadata={
            "name": "customerId",
            "type": "Element",
            "namespace": "",
        },
    )
    equipment: Optional[EquipmentType] = field(
        default=None,
        metadata={
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
    trans_ref: Optional[TransRefType] = field(
        default=None,
        metadata={
            "name": "transRef",
            "type": "Element",
            "namespace": "",
            "required": True,
        },
    )
