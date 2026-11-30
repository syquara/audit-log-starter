package com.siquaras.auditlog.dto;

public record EndpointInfo(
    String method,
    String path,
    String controller,
    String handler
) {}