package com.siquaras.auditlog.service.impl;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import com.siquaras.auditlog.dto.EndpointInfo;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EndpointRegistryService {

    private final RequestMappingHandlerMapping handlerMapping;
    
    public EndpointRegistryService(@Qualifier("requestMappingHandlerMapping") RequestMappingHandlerMapping handlerMapping) {
        this.handlerMapping = handlerMapping;
    }

    public List<EndpointInfo> getEndpoints() {
    	
        return handlerMapping.getHandlerMethods()
            .entrySet()
            .stream()

            .filter(entry ->
                entry.getValue().getBeanType().getPackageName()
                    .startsWith("com.siquaras.auditlog")
            )

            .flatMap(entry -> {
                var mapping = entry.getKey();
                var handler = entry.getValue();

                String methods = mapping.getMethodsCondition().isEmpty()
                    ? "ANY"
                    : mapping.getMethodsCondition().getMethods().stream()
                        .map(RequestMethod::name)
                        .sorted()
                        .reduce((a, b) -> a + "," + b)
                        .orElse("ANY");

                return mapping.getPatternValues().stream()
                    .map(path -> new EndpointInfo(
                        methods,
                        path,
                        handler.getBeanType().getSimpleName(),
                        handler.getMethod().getName()
                    ));
            })

            .sorted(Comparator.comparing(EndpointInfo::path))
            .toList();
    }
}