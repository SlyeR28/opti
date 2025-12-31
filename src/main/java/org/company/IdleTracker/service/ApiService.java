package org.company.IdleTracker.service;

import org.springframework.stereotype.Service;

@Service
public class ApiService {

    public void notifyIdleState() {
       String payload  = "{ \"userEmailId\": \"test@example.com\", \"idleState\": true }";

        // Mock Endpoints
        String httpUrl = "http://localhost:8080/api/mock/idle-log";
        String httpsUrl = "https://jsonplaceholder.typicode.com/posts"; // Using a real public API for HTTPS test

        System.out.println("Sending HTTP Request to " + httpUrl + " with payload: " + payload);


        System.out.println("Sending HTTPS Request to " + httpsUrl + " with payload: " + payload);

    }
}
