package ltc.inventoryservice.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class MovementClientService {
    private final RestTemplate restTemplate;
    public MovementClientService() {
        this.restTemplate = new RestTemplate();
    }
    public void recordMovement(Long productId, String type, Integer quantity, String note) {
        String url = "[movement-service](http://movement-service:8083/api/movements)";
        Map<String, Object> request = new HashMap<>();
        request.put("productId", productId);
        request.put("type", type);
        request.put("quantity", quantity);
        request.put("note", note);
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
    }
}
