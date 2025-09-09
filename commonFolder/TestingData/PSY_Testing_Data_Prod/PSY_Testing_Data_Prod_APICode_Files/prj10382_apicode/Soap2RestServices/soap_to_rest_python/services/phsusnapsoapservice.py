from flask_restx import Namespace, Resource, fields
from flask import request
import os
import sys
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), "..")))
from dcls import *
phsusnapsoapservice_ns = Namespace("phsusnapsoapservice", description="PHSUsNapSoapService operations")

activate_model = phsusnapsoapservice_ns.model("ActivateModel", {'customer_id': fields.Integer, 'first_name': fields.String, 'middle_name': fields.String, 'last_name': fields.String, 'birth_date': fields.String, 'zip_code': fields.String, 'meiedn': fields.String, 'iesi': fields.String, 'eim_serial': fields.String, 'status_code': fields.String, 'soc_code': fields.List(fields.String), 'soc_with_back_dated_flag': fields.List(fields.String), 'cust_type': fields.String, 'converted': fields.String, 'account_type': fields.String, 'account_sub_type': fields.String, 'ban': fields.String, 'plan_indicator': fields.String, 'bill_cycle_close_day': fields.Integer, 'unit_allocation': fields.List(fields.String), 'meiedn_pairs': fields.String, 'pair_flags': fields.Integer, 'language': fields.String, 'trans_ref': fields.String})
activate_response = phsusnapsoapservice_ns.model("ActivateResponse", {'result_code': fields.Integer, 'trans_ref': fields.String})

@phsusnapsoapservice_ns.route("/activate")
class Activate(Resource):
    @phsusnapsoapservice_ns.expect(activate_model)
    @phsusnapsoapservice_ns.marshal_with(activate_response)
    def post(self):
        """Handle activate"""
        request_data = request.get_json()
        input_obj = ActivateReq(**request_data)
        response_obj = StandardResult()
        return response_obj, 200

reconcilecustomer_model = phsusnapsoapservice_ns.model("ReconcilecustomerModel", {'customer_id': fields.Integer, 'first_name': fields.String, 'middle_name': fields.String, 'last_name': fields.String, 'birth_date': fields.String, 'zip_code': fields.String, 'meiedn': fields.String, 'iesi': fields.String, 'eim_serial': fields.String, 'status_code': fields.String, 'cust_type': fields.String, 'converted': fields.String, 'account_type': fields.String, 'account_sub_type': fields.String, 'friendly_first_name': fields.String, 'friendly_middle_name': fields.String, 'friendly_last_name': fields.String, 'registration_status': fields.String, 'email': fields.String, 'question': fields.String, 'answer': fields.String, 'password': fields.String, 'soc_code': fields.List(fields.String), 'soc_with_back_dated_flag': fields.List(fields.String), 'ban': fields.String, 'plan_indicator': fields.String, 'multiline_cust_type': fields.String, 'registration_info': fields.String, 'sub_status_reason_code': fields.String, 'override_conflict': fields.Boolean, 'bill_cycle_close_day': fields.Integer, 'unit_allocation': fields.List(fields.String), 'meiedn_pairs': fields.String, 'pair_flags': fields.Integer, 'language': fields.String, 'trans_ref': fields.String})
reconcilecustomer_response = phsusnapsoapservice_ns.model("ReconcilecustomerResponse", {'result_code': fields.Integer, 'trans_ref': fields.String})

@phsusnapsoapservice_ns.route("/reconcilecustomer")
class Reconcilecustomer(Resource):
    @phsusnapsoapservice_ns.expect(reconcilecustomer_model)
    @phsusnapsoapservice_ns.marshal_with(reconcilecustomer_response)
    def post(self):
        """Handle reconcileCustomer"""
        request_data = request.get_json()
        input_obj = ReconcileCustomerReq(**request_data)
        response_obj = StandardResult()
        return response_obj, 200

getcustomer_model = phsusnapsoapservice_ns.model("GetcustomerModel", {'customer_id': fields.Integer, 'cust_type': fields.String, 'trans_ref': fields.String})
getcustomer_response = phsusnapsoapservice_ns.model("GetcustomerResponse", {'customer_profile': fields.String, 'result_code': fields.Integer, 'trans_ref': fields.String})

@phsusnapsoapservice_ns.route("/getcustomer")
class Getcustomer(Resource):
    @phsusnapsoapservice_ns.expect(getcustomer_model)
    @phsusnapsoapservice_ns.marshal_with(getcustomer_response)
    def post(self):
        """Handle getCustomer"""
        request_data = request.get_json()
        input_obj = GetCustomerReq(**request_data)
        response_obj = GetCustomerRes()
        return response_obj, 200

getcustomerformeiedn_model = phsusnapsoapservice_ns.model("GetcustomerformeiednModel", {'meiedn': fields.String, 'cust_type': fields.String, 'trans_ref': fields.String})
getcustomerformeiedn_response = phsusnapsoapservice_ns.model("GetcustomerformeiednResponse", {'customer_profile': fields.String, 'result_code': fields.Integer, 'trans_ref': fields.String})

@phsusnapsoapservice_ns.route("/getcustomerformeiedn")
class Getcustomerformeiedn(Resource):
    @phsusnapsoapservice_ns.expect(getcustomerformeiedn_model)
    @phsusnapsoapservice_ns.marshal_with(getcustomerformeiedn_response)
    def post(self):
        """Handle getCustomerForMeiedn"""
        request_data = request.get_json()
        input_obj = GetCustomerForMeiednReq(**request_data)
        response_obj = GetCustomerForMeiednRes()
        return response_obj, 200

deletecustomer_model = phsusnapsoapservice_ns.model("DeletecustomerModel", {'customer_id': fields.Integer, 'cust_type': fields.String, 'trans_ref': fields.String})
deletecustomer_response = phsusnapsoapservice_ns.model("DeletecustomerResponse", {'result_code': fields.Integer, 'trans_ref': fields.String})

@phsusnapsoapservice_ns.route("/deletecustomer")
class Deletecustomer(Resource):
    @phsusnapsoapservice_ns.expect(deletecustomer_model)
    @phsusnapsoapservice_ns.marshal_with(deletecustomer_response)
    def post(self):
        """Handle deleteCustomer"""
        request_data = request.get_json()
        input_obj = DeleteCustomerReq(**request_data)
        response_obj = StandardResult()
        return response_obj, 200

addmultiplesoctocustomer_model = phsusnapsoapservice_ns.model("AddmultiplesoctocustomerModel", {'customer_id': fields.Integer, 'soc_code': fields.List(fields.String), 'soc_with_back_dated_flag': fields.List(fields.String), 'cust_type': fields.String, 'trans_ref': fields.String})
addmultiplesoctocustomer_response = phsusnapsoapservice_ns.model("AddmultiplesoctocustomerResponse", {'result_code': fields.Integer, 'trans_ref': fields.String})

@phsusnapsoapservice_ns.route("/addmultiplesoctocustomer")
class Addmultiplesoctocustomer(Resource):
    @phsusnapsoapservice_ns.expect(addmultiplesoctocustomer_model)
    @phsusnapsoapservice_ns.marshal_with(addmultiplesoctocustomer_response)
    def post(self):
        """Handle addMultipleSOCtoCustomer"""
        request_data = request.get_json()
        input_obj = AddMultipleSoctoCustomerReq(**request_data)
        response_obj = StandardResult()
        return response_obj, 200

deletemultiplesocfromcustomer_model = phsusnapsoapservice_ns.model("DeletemultiplesocfromcustomerModel", {'customer_id': fields.Integer, 'soc_code': fields.List(fields.String), 'soc_with_back_dated_flag': fields.List(fields.String), 'cust_type': fields.String, 'trans_ref': fields.String})
deletemultiplesocfromcustomer_response = phsusnapsoapservice_ns.model("DeletemultiplesocfromcustomerResponse", {'result_code': fields.Integer, 'trans_ref': fields.String})

@phsusnapsoapservice_ns.route("/deletemultiplesocfromcustomer")
class Deletemultiplesocfromcustomer(Resource):
    @phsusnapsoapservice_ns.expect(deletemultiplesocfromcustomer_model)
    @phsusnapsoapservice_ns.marshal_with(deletemultiplesocfromcustomer_response)
    def post(self):
        """Handle deleteMultipleSOCfromCustomer"""
        request_data = request.get_json()
        input_obj = DeleteMultipleSocfromCustomerReq(**request_data)
        response_obj = StandardResult()
        return response_obj, 200

addsoctocustomer_model = phsusnapsoapservice_ns.model("AddsoctocustomerModel", {'customer_id': fields.Integer, 'soc_code': fields.String, 'soc_with_back_dated_flag': fields.String, 'cust_type': fields.String, 'trans_ref': fields.String})
addsoctocustomer_response = phsusnapsoapservice_ns.model("AddsoctocustomerResponse", {'result_code': fields.Integer, 'trans_ref': fields.String})

@phsusnapsoapservice_ns.route("/addsoctocustomer")
class Addsoctocustomer(Resource):
    @phsusnapsoapservice_ns.expect(addsoctocustomer_model)
    @phsusnapsoapservice_ns.marshal_with(addsoctocustomer_response)
    def post(self):
        """Handle addSOCtoCustomer"""
        request_data = request.get_json()
        input_obj = AddSoctoCustomerReq(**request_data)
        response_obj = StandardResult()
        return response_obj, 200
