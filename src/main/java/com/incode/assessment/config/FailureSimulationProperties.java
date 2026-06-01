package com.incode.assessment.config;

import lombok.Getter;
import lombok.Setter;

import org.springframework.boot.context.properties.ConfigurationProperties;

import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "simulation")
public class FailureSimulationProperties {

    private boolean enabled;

    private ServiceConfig free;

    private ServiceConfig premium;

}