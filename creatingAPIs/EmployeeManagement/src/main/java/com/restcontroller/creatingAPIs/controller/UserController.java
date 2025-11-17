package com.restcontroller.creatingAPIs.controller;

import com.restcontroller.creatingAPIs.entity.Users;
import com.restcontroller.creatingAPIs.repository.UserRepository;
import com.restcontroller.creatingAPIs.services.EmailService;
import jakarta.persistence.PreUpdate;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    public UserController(UserRepository userRepository, PasswordEncoder passwordEncoder, EmailService emailService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @GetMapping("/users") // Add specific path instead of empty mapping
    public List<Users> getUsers(){
        return userRepository.findAll();
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Users loginData) {
        Users dbUser = userRepository.findByEmail(loginData.getEmail());
        if (dbUser == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "User not found"));
        }
        boolean isValid = passwordEncoder.matches(loginData.getPassword(), dbUser.getPassword());
        if (!isValid) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Wrong password"));
        }
            return ResponseEntity
                .ok(Map.of("message", "Login successful"));
    }


    @PostMapping("/register")
    public ResponseEntity<?> addUsers(@RequestBody Users users){
        if(userRepository.existsByEmail(users.getEmail())){
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Email already registered!"));
        }

        users.setPassword(passwordEncoder.encode(users.getPassword()));

        Users savedUser = userRepository.save(users);
        savedUser.setUserId("U"+ String.format("%03d",savedUser.getId()));
        savedUser = userRepository.save(savedUser);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOTP(@RequestBody Map<String, String> request){
        String email = request.get("email");
        if(userRepository.existsByEmail(email)){
            int otp = (int) (Math.random() * 900000) + 100000;
            Users selectedUser = userRepository.findByEmail(email);
            selectedUser.setExpiry(LocalDateTime.now().plusMinutes(5));
            selectedUser.setOtp(otp);
            userRepository.save(selectedUser);
            emailService.sendOtpEmail(email, String.valueOf(otp));
            return
                    ResponseEntity
                    .status(HttpStatus.ACCEPTED)
                    .body(Map.of("message", "OTP Sent Successfully to Registered Email"+email+"\n This otp will expire in 5 Minutes."));
        }
        else {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Unable to send OTP,"));
        }
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOTP(@RequestBody Map<String, String>request){
        String email = request.get("email");
        String otp = request.get("otp");
        if(email==null || otp ==null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Email or OTP is required"));
        }
        Users user = userRepository.findByEmail(email);
        if (user == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "User not found"));
        }
        if (user.getExpiry().isBefore(LocalDateTime.now())) {
            // Clear expired OTP
            user.setOtp(null);
            user.setExpiry(null);
            userRepository.save(user);

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "OTP has expired. Please request a new one."));
        }

        // Compare OTP
        if (user.getOtp().equals(Integer.parseInt(otp))) {
            // ✅ OTP verified successfully — clear it
            user.setOtp(null);
            user.setExpiry(null);
            userRepository.save(user);

            return ResponseEntity
                    .ok(Map.of("message", "OTP verified successfully"));
        } else {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "Invalid OTP"));
        }

    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> request){
        String email = request.get("email");
        String password = request.get("newPassword");
        Users user = userRepository.findByEmail(email);

        if(user!=null){
            if(password==null){
                ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("message","Please Enter Valid Password"));
            }
            else{
                user.setPassword(passwordEncoder.encode(password));
                user.setOtp(null);
                user.setExpiry(null);
                userRepository.save(user);

                return ResponseEntity.ok(Map.of
                        ("success", true, "message","Password Changed Successfully"));
            }

        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("success",false,"message","User Not Found"));
    }
}