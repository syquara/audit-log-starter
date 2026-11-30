package com.siquaras.auditlog.listener;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.siquaras.auditlog.service.impl.EndpointRegistryService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class EndpointLogger {

    private final EndpointRegistryService registryService;

    @EventListener(ApplicationReadyEvent.class)
    public void logEndpoints() {

        var endpoints = registryService.getEndpoints();

        log.info("Exposing {} endpoints beneath base path '/auditLog'", endpoints.size());
    }
}