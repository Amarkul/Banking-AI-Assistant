package com.banking.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.gateway.route.RouteLocator;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ApiGatewayApplicationTest {

    @Autowired
    private RouteLocator routeLocator;

    @Test
    public void testGatewayApplicationStarts() {
        assertNotNull(routeLocator);
    }

    @Test
    public void testRoutesExist() {
        // Routes are loaded from configuration
        assertNotNull(routeLocator.getRoutes().blockFirst());
    }

}
