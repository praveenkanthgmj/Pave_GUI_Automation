package com.psyncopate.api;
import org.springframework.stereotype.Service;
@Service
public class ApiService {
    public String handleaddUser() {
        // TODO: Implement logic for addUser
        return "Handled POST /user/adduser";
    }
    public String handleGetUser() {
        // TODO: Implement logic for GetUser
        return "Handled GET /user/getuser";
    }
}