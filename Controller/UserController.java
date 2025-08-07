package com.example.Student.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student.DTO.UserDTO;
import com.example.Student.Entity.User;
import com.example.Student.Service.UserService;
import com.example.Student.Util.JwtUtil;
import com.example.Student.response.ResponseGenerator;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    
    @Autowired JwtUtil jwtutil;
    
    @PostMapping("/create")
    public ResponseEntity<?> createUser(@Valid @RequestBody User user) {
        try {
            User createdUser = userService.addUser(user);
            if (createdUser != null) {
                return ResponseGenerator.successResponse("User created successfully", createdUser);
            } else {
                return ResponseGenerator.errorResponse("User creation failed");
            }
        } catch (Exception e) {
            return ResponseGenerator.errorResponse("User creation failed: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserDTO request) {
    	System.out.println("Incoming Login Request: " + request); 
        try {
            UserDTO userDTO = userService.login(request.getUserName(),request.getPassword());
            if (userDTO!= null) {
            	String token=jwtutil.generateToken(userDTO.getUserName());
                return ResponseGenerator.successResponse("Login Successful",token);
            }else {
            return ResponseGenerator.errorResponse("Invalid username or password");
            }
        } catch (Exception e) {
            return ResponseGenerator.errorResponse("Error: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable int id) {
        try {
            User user = userService.getUserById(id);
            return ResponseGenerator.successResponse("Successfully data fetched",user);
        } catch (Exception e) {
            return ResponseGenerator.errorResponse("Error while fething data");
        }
    }
    @GetMapping
    public ResponseEntity<com.example.Student.response.Response> getAllUsers() {
        try {
            List<User> users = userService.getAllUsers();
            return ResponseGenerator.successResponse("Users data fetched successfully", users);
        } catch (Exception e) {
            return ResponseGenerator.errorResponse("Error in getting data");
        }
    }
    
   @GetMapping("/validate")
  public ResponseEntity<?> validateToken(@RequestHeader("Authorization") String token) {
        token = token.replace("Bearer ", "");
    
        if (!jwtutil.isTokenExpired(token)) {  
            String username = jwtutil.extractUsername(token);
           return ResponseEntity.ok("Token valid for user: " + username);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Token");
   }
   }

    


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable int id, @RequestBody User user) {
        try {
            User updatedUser = userService.updateUser(id, user);
            return ResponseGenerator.successResponse("User updated successfully",updatedUser);
        } catch (Exception e) {
            return ResponseGenerator.errorResponse("Error in updating");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable int id) {
        try {
            userService.deleteUser(id);
            return ResponseGenerator.successResponse("User deleted successfully", userService);
        } catch (Exception e) {
            return ResponseGenerator.errorResponse("Error while deleting data");        }
    }
}