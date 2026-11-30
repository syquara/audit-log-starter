package com.siquaras.auditlog.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.siquaras.auditlog.dto.EndpointInfo;
import com.siquaras.auditlog.service.impl.EndpointRegistryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auditLog")
@RequiredArgsConstructor
public class EndpointRegistryController {

    private final EndpointRegistryService endpointRegistryService;

    @GetMapping
    public List<EndpointInfo> getEndpoints() {
        return endpointRegistryService.getEndpoints();
    }
}