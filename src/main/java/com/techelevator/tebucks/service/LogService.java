package com.techelevator.tebucks.service;

import com.techelevator.tebucks.exception.DaoException;
import com.techelevator.tebucks.model.Log;
import com.techelevator.tebucks.model.LogDto;
import org.springframework.http.MediaType;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

public class LogService {
    private static final String API_BASE_URL = "https://tears.azurewebsites.net/";
    private final RestClient restClient = RestClient.create(API_BASE_URL);
    private final String USERNAME = "bob";
    private final String PASSWORD = "bobbob";


    private AuthenticationService authenticationService = new AuthenticationService();
    private String authToken = authenticationService.login(USERNAME, PASSWORD);

    public Log addLog(String description, String username_from, String username_to, double amount) {
        LogDto newLog = new LogDto();
        newLog.setDescription(description);
        newLog.setUsername_from(username_from);
        newLog.setUsername_to(username_to);
        newLog.setAmount(amount);

        Log output = null;
        try {
            output = restClient.post()
                    .uri("/api/TxLog")
                    .header("Authorization", "Bearer " + authToken)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(newLog)
                    .retrieve()
                    .body(Log.class);
        } catch (RestClientResponseException | ResourceAccessException e) {
            throw new DaoException(e.getMessage());
        }

        if (output == null) {
            throw new DaoException("No log created");
        }
        return output;
    }
}
