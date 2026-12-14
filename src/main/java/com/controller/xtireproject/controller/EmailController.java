

package com.controller.xtireproject.controller;

import com.controller.xtireproject.dto.EmailRequest;
import com.controller.xtireproject.service.EmailService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/email")
@RequiredArgsConstructor
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(
            @RequestBody EmailRequest request) {

        emailService.sendEmail(
                request.getEmail(),
                request.getName(),
                request.getJoiningAs()
        );

        return ResponseEntity.ok(
                "Confirmation email sent successfully!"
        );
    }
}
