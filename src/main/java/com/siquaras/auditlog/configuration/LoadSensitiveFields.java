package com.siquaras.auditlog.configuration;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

import com.siquaras.auditlog.util.StringUtil;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LoadSensitiveFields {

	private static Set<String> sensitiveFields = new HashSet<>();
	
	private final ResourceLoader resourceLoader;

	private static final String ARCHIVE_NAME =  "sensitive_fields.properties";
	
	public LoadSensitiveFields(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }
	
	@PostConstruct
    public void init() {
		loadSensitiveFields();
    }

	public void loadSensitiveFields() {
		Resource resource = resourceLoader.getResource("classpath:" + ARCHIVE_NAME);

		try (BufferedReader reader = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
			
			reader.lines().map(String::trim)
						  .map(StringUtil::normalize)
						  .filter(s -> !s.isBlank())
						  .forEach(sensitiveFields::add);
		} catch (IOException e) {
			log.error("Failed to load " + ARCHIVE_NAME + " is missing from the classpath; create the file with the fields to mask.", e);
		}
	}

	public static boolean isSensitive(String fieldName) {
		return sensitiveFields.stream().anyMatch(StringUtil.normalize(fieldName)::contains);
	}

	public static Set<String> getSensitiveFields() {
		return Collections.unmodifiableSet(sensitiveFields);
	}
}
