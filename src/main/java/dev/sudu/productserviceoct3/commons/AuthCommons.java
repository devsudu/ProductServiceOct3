package dev.sudu.productserviceoct3.commons;

import dev.sudu.productserviceoct3.dtos.ApiResponse;
import dev.sudu.productserviceoct3.dtos.LoginResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@AllArgsConstructor
public class AuthCommons {
    private RestTemplate restTemplate;

    public static Boolean validateToken(String token) {
        return true;
//        return restTemplate.getForEntity("http://localhost:8080/auth/validate?token=" + token, Boolean.class).getBody();
    }
}
