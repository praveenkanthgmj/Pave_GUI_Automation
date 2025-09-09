package com.psyncopate.api;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestBody;
@RestController
@RequestMapping("/api")
@Tag(name = "API Controller", description = "REST2REST API Controller")
public class ApiController {
    @Autowired
    private ApiService apiService;
    @Operation(summary = "Handle addUser")
    @PostMapping(value = "/user/adduser", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> handleaddUser(@RequestBody(required=false) Object body) {
        return ResponseEntity.ok(apiService.handleaddUser());
    }
    @Operation(summary = "Handle GetUser")
    @GetMapping(value = "/user/getuser", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> handleGetUser() {
        return ResponseEntity.ok(apiService.handleGetUser());
    }
}