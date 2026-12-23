package com.mdzvtt.ecommerce.service;

import com.mdzvtt.ecommerce.dto.ProfileRequestDto;
import com.mdzvtt.ecommerce.dto.ProfileResponseDto;

public interface IProfileService {

    ProfileResponseDto getProfile();

    ProfileResponseDto updateProfile(ProfileRequestDto profileRequestDto);
}
