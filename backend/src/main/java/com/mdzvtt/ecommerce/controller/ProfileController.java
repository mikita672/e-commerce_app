package com.mdzvtt.ecommerce.controller;

import com.mdzvtt.ecommerce.dto.ProfileRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.mdzvtt.ecommerce.dto.ProfileResponseDto;
import com.mdzvtt.ecommerce.service.IProfileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final IProfileService iProfileService;

    @GetMapping
    public ResponseEntity<ProfileResponseDto> getProfile() {
        ProfileResponseDto responseDto = iProfileService.getProfile();

        return ResponseEntity.ok(responseDto);
    }

    @PutMapping
    public ResponseEntity<ProfileResponseDto> updateProfile(@Validated @RequestBody ProfileRequestDto profileRequestDto){
        ProfileResponseDto profileResponseDto = iProfileService.updateProfile(profileRequestDto);

        return ResponseEntity.ok(profileResponseDto);
    }
}
