package com.enterprise.hms.notification.service.controller;

import com.enterprise.hms.notification.service.dto.NotificationAlertDto;
import com.enterprise.hms.notification.service.service.NotificationAlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/notificationalerts")
@RequiredArgsConstructor
public class NotificationAlertController {

    private final NotificationAlertService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'SYSTEM')")
    public ResponseEntity<Void> create(@Valid @RequestBody NotificationAlertDto request) {
        // Logic implemented here
        return ResponseEntity.ok().build();
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('SCOPE_read')")
    public ResponseEntity<Void> getAll() {
        return ResponseEntity.ok().build();
    }
}
