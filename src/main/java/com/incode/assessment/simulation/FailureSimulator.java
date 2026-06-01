package com.incode.assessment.simulation;

import com.incode.assessment.config.FailureSimulationProperties;
import com.incode.assessment.exception.service.ServiceUnavailableException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@Component
@RequiredArgsConstructor
public class FailureSimulator {

    private final FailureSimulationProperties properties;

    public void simulateFreeFailure() {
        if (!properties.isEnabled()) {
            return;
        }

        simulateFailure("FREE", properties.getFree().getFailurePercentage());
    }

    public void simulatePremiumFailure() {
        if (!properties.isEnabled()) {
            return;
        }

        simulateFailure("PREMIUM", properties.getPremium().getFailurePercentage());
    }

    private void simulateFailure(String service, int percentage) {
        int random = ThreadLocalRandom.current().nextInt(100);

        if (random < percentage) {
            log.error("{} service simulated failure", service);

            throw new ServiceUnavailableException(service);
        }
    }
}
