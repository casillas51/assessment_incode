package com.incode.assessment.service;

import com.incode.assessment.dto.HealthResponse;
import com.incode.assessment.service.impl.HealthServiceImpl;
import org.bson.Document;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.info.BuildProperties;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HealthServiceTests {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private RedisConnectionFactory redisConnectionFactory;

    @Mock
    private RedisConnection redisConnection;

    @Mock
    private BuildProperties buildProperties;

    @Mock
    private MongoTemplate mongoTemplate;

    @InjectMocks
    private HealthServiceImpl healthService;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(healthService, "environment", "test");
        when(buildProperties.getName()).thenReturn("TestApp");
        when(buildProperties.getVersion()).thenReturn("1.0.0");
    }

    @Test
    void shouldReturnServicesAreUp() {
        when(redisConnectionFactory.getConnection()).thenReturn(redisConnection);
        when(redisConnection.ping()).thenReturn("PONG");

        when(mongoTemplate.executeCommand(anyString())).thenReturn(new Document("ok", 1.0));

        HealthResponse response = healthService.getHealthStatus();
        Map<String, String> services = response.services();

        assertEquals("UP", response.status());
        assertEquals("UP", services.get("mysql"));
        assertEquals("UP", services.get("redis"));
        assertEquals("UP", services.get("mongodb"));
    }

    @Test
    void shouldReturnMongoIsDownWhenPingIsWrong() {
        when(redisConnectionFactory.getConnection()).thenReturn(redisConnection);
        when(redisConnection.ping()).thenReturn("PONG");

        when(mongoTemplate.executeCommand(anyString())).thenReturn(new Document("Hello", "Alice"));

        HealthResponse response = healthService.getHealthStatus();
        Map<String, String> services = response.services();

        assertEquals("UP", response.status());
        assertEquals("UP", services.get("mysql"));
        assertEquals("UP", services.get("redis"));
        assertEquals("DOWN", services.get("mongodb"));
    }

    @Test
    void shouldReturnMongoIsDownPingSend2() {
        when(redisConnectionFactory.getConnection()).thenReturn(redisConnection);
        when(redisConnection.ping()).thenReturn("PONG");

        when(mongoTemplate.executeCommand(anyString())).thenReturn(new Document("ok", "2.0"));

        HealthResponse response = healthService.getHealthStatus();
        Map<String, String> services = response.services();

        assertEquals("UP", response.status());
        assertEquals("UP", services.get("mysql"));
        assertEquals("UP", services.get("redis"));
        assertEquals("DOWN", services.get("mongodb"));
    }

    @Test
    void shouldReturnServicesAreDown() {
        doThrow(new RuntimeException("MySQL connection failed")).when(jdbcTemplate).execute(anyString());
        when(redisConnectionFactory.getConnection()).thenThrow(new RuntimeException("Redis connection failed"));
        when(mongoTemplate.executeCommand(anyString())).thenThrow(new RuntimeException("MongoDB connection failed"));

        HealthResponse response = healthService.getHealthStatus();
        Map<String, String> services = response.services();

        assertEquals("UP", response.status());
        assertEquals("DOWN", services.get("mysql"));
        assertEquals("DOWN", services.get("redis"));
        assertEquals("DOWN", services.get("mongodb"));
    }
}
