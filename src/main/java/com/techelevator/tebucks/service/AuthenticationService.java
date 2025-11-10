package com.techelevator.tebucks.service;

import com.techelevator.tebucks.exception.DaoException;
import com.techelevator.tebucks.model.CredentialsDto;
import com.techelevator.tebucks.model.TokenDto;
import org.springframework.http.MediaType;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.awt.*;

public class AuthenticationService {

    private static final String API_BASE_URL = "https://tears.azurewebsites.net/";
    private final RestClient restClient = RestClient.create(API_BASE_URL);

    public String login(String username, String password) {
        CredentialsDto credentialsDto = new CredentialsDto();
        credentialsDto.setUsername(username);
        credentialsDto.setPassword(password);

        String token = null;
        try {
            TokenDto tokenDto = restClient.post()
                    .uri("/login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(credentialsDto)
                    .retrieve()
                    .body(TokenDto.class);

            if (tokenDto != null) {
                token = tokenDto.getToken();
            }
        } catch (RestClientResponseException | ResourceAccessException e) {
            throw new DaoException(e.getMessage());
        }
        return token;
    }
}
