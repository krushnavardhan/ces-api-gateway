package com.ag.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class JwtUtil {
	
	@Autowired
	private RestTemplate restTemplate;

	public boolean validateToken(String token) {
		try {
			// Endpoint of your Auth-Service
			// TODO: Need to change below URL from static to dynamic
			String url = "http://localhost:9765/auth-service/auth/validateToken";

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			String requestBody = "{ \"accessToken\": \"" + token + "\" }";
			HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

			// Calling auth-service
			ResponseEntity<Boolean> response = restTemplate.postForEntity(url, entity, Boolean.class);
			return response.getBody() != null && response.getBody();
		} catch (Exception e) {
			System.out.println(e);
			return false;
		}
	}
}
