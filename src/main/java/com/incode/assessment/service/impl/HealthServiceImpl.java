package com.incode.assessment.service.impl;

import com.incode.assessment.dto.HealthResponse;
import com.incode.assessment.service.HealthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.info.BuildProperties;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.lang.management.ManagementFactory;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;

@RequiredArgsConstructor
@Slf4j
@Service
public class HealthServiceImpl implements HealthService {

    private final JdbcTemplate jdbcTemplate;

    private final RedisConnectionFactory redisConnectionFactory;

    private final BuildProperties buildProperties;

    private final MongoTemplate mongoTemplate;

    @Value("${spring.profiles.active:local}")
    private String environment;

     @Override
    public HealthResponse getHealthStatus() {
        return new HealthResponse(
                "UP",
                buildProperties.getName(),
                buildProperties.getVersion(),
                environment,
                LocalDateTime.now(),
                getUptime(),
                Map.of(
                        "mysql", mysqlHealth(),
                        "redis", redisHealth(),
                        "mongodb", mongoHealth())
                );
    }

    private String getUptime() {

        long uptimeMillis =
                ManagementFactory
                        .getRuntimeMXBean()
                        .getUptime();

        Duration duration = Duration.ofMillis(uptimeMillis);

        long hours = duration.toHours();
        long minutes = duration.toMinutesPart();

        return hours + "h " + minutes + "m";
    }

    private String mysqlHealth() {
        try {
            jdbcTemplate.execute("SELECT 1");
            return "UP";
        } catch (Exception ex) {
            log.error("Error occurred while checking MySQL health: {}", ex.getMessage(), ex);
            return "DOWN";
        }
    }

    private String redisHealth() {
        try {
            redisConnectionFactory
                    .getConnection()
                    .ping();
            return "UP";
        } catch (Exception ex) {
            log.error("Error occurred while checking Redis health: {}", ex.getMessage(), ex);
            return "DOWN";
        }
    }

    private String mongoHealth() {
        try {
            Document result = mongoTemplate.executeCommand("{ ping: 1 }");
            Object ok = result.get("ok");

            return ok != null &&
                    Double.parseDouble(ok.toString()) == 1.0 ? "UP" : "DOWN";

        } catch (Exception ex) {
            log.error("Error occurred while checking Mongo health: {}", ex.getMessage(), ex);
            return "DOWN";
        }
    }
}
