package dev.sudu.productserviceoct3.commons;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@AllArgsConstructor
public class AuthCommons {
    private RestTemplate restTemplate;

    public Boolean validateToken(String token) {
        return true;
//        return restTemplate.getForEntity("http://localhost:8080/auth/validate?token=" + token, Boolean.class).getBody();
    }
}
