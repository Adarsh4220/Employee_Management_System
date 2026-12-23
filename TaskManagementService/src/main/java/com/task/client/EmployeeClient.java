package com.task.client;

import org.springframework.stereotype.Component;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;

import com.task.dto.EmployeeResponse;

@Component
public class EmployeeClient {

    private final RestClient restClient;

    public EmployeeClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public EmployeeResponse getEmployeeById(
            Long employeeId, String token) {

        try {

            return restClient.get()
                    .uri("/api/employees/{id}", employeeId)
                    .header(HttpHeaders.AUTHORIZATION, token)
                    .retrieve()
                    .body(EmployeeResponse.class);

        } catch (HttpClientErrorException.NotFound ex) {

            throw new IllegalArgumentException(
                    "Employee not found: " + employeeId);

        } catch (ResourceAccessException ex) {

            throw new IllegalStateException(
                    "Employee Service is unavailable");
        }
    }
}
