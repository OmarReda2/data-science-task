package com.myApp.logicService.dto;

import org.springframework.web.multipart.MultipartFile;

public record ImageJwtDto(String jwt, MultipartFile image) {
}