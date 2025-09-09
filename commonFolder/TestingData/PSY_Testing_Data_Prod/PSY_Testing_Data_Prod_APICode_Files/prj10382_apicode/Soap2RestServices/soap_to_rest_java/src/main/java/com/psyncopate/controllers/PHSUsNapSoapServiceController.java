package com.psyncopate.controllers;

import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import com.psyncopate.models.*;
import com.psyncopate.service.PHSUsNapSoapServiceService;
@RestController
@RequestMapping("/api/phsusnapsoapservice")
@Tag(name = "PHSUsNapSoapService Controller", description = "API for PHSUsNapSoapService")
public class PHSUsNapSoapServiceController {
@Autowired
private PHSUsNapSoapServiceService phsusnapsoapserviceService;

    @Operation(summary = "Handle activate")
    @PostMapping("/activate")
    public StandardResult activate(@RequestBody ActivateReq activatereq) {
        // TODO: Implement the logic for activate
        return phsusnapsoapserviceService.activate(activatereq);
    }

    @Operation(summary = "Handle reconcileCustomer")
    @PostMapping("/reconcilecustomer")
    public StandardResult reconcileCustomer(@RequestBody ReconcileCustomerReq reconcilecustomerreq) {
        // TODO: Implement the logic for reconcileCustomer
        return phsusnapsoapserviceService.reconcileCustomer(reconcilecustomerreq);
    }

    @Operation(summary = "Handle getCustomer")
    @PostMapping("/getcustomer")
    public GetCustomerRes getCustomer(@RequestBody GetCustomerReq getcustomerreq) {
        // TODO: Implement the logic for getCustomer
        return phsusnapsoapserviceService.getCustomer(getcustomerreq);
    }

    @Operation(summary = "Handle getCustomerForMeiedn")
    @PostMapping("/getcustomerformeiedn")
    public GetCustomerForMeiednRes getCustomerForMeiedn(@RequestBody GetCustomerForMeiednReq getcustomerformeiednreq) {
        // TODO: Implement the logic for getCustomerForMeiedn
        return phsusnapsoapserviceService.getCustomerForMeiedn(getcustomerformeiednreq);
    }

    @Operation(summary = "Handle deleteCustomer")
    @PostMapping("/deletecustomer")
    public StandardResult deleteCustomer(@RequestBody DeleteCustomerReq deletecustomerreq) {
        // TODO: Implement the logic for deleteCustomer
        return phsusnapsoapserviceService.deleteCustomer(deletecustomerreq);
    }

    @Operation(summary = "Handle addMultipleSOCtoCustomer")
    @PostMapping("/addmultiplesoctocustomer")
    public StandardResult addMultipleSOCtoCustomer(@RequestBody AddMultipleSOCtoCustomerReq addmultiplesoctocustomerreq) {
        // TODO: Implement the logic for addMultipleSOCtoCustomer
        return phsusnapsoapserviceService.addMultipleSOCtoCustomer(addmultiplesoctocustomerreq);
    }

    @Operation(summary = "Handle deleteMultipleSOCfromCustomer")
    @PostMapping("/deletemultiplesocfromcustomer")
    public StandardResult deleteMultipleSOCfromCustomer(@RequestBody DeleteMultipleSOCfromCustomerReq deletemultiplesocfromcustomerreq) {
        // TODO: Implement the logic for deleteMultipleSOCfromCustomer
        return phsusnapsoapserviceService.deleteMultipleSOCfromCustomer(deletemultiplesocfromcustomerreq);
    }

    @Operation(summary = "Handle addSOCtoCustomer")
    @PostMapping("/addsoctocustomer")
    public StandardResult addSOCtoCustomer(@RequestBody AddSOCtoCustomerReq addsoctocustomerreq) {
        // TODO: Implement the logic for addSOCtoCustomer
        return phsusnapsoapserviceService.addSOCtoCustomer(addsoctocustomerreq);
    }
}