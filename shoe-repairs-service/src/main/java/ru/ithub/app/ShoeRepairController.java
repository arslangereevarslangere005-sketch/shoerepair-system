package ru.ithub.app;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/shoe-repairs")
public class ShoeRepairController {

    private final ShoeRepairRepository repo;
    private final WebClient clientsClient;
    private final WebClient notifyClient;

    public ShoeRepairController(
            ShoeRepairRepository repo,
            @Value("${CLIENTS_URL:http://clients-service:8080}") String clientsUrl,
            @Value("${NOTIFY_URL:http://notify-service:8080}") String notifyUrl) {
        this.repo = repo;
        this.clientsClient = WebClient.create(clientsUrl);
        this.notifyClient = WebClient.create(notifyUrl);
    }

    @GetMapping
    public List<ShoeRepair> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ShoeRepair one(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ремонт не найден"));
    }

    @PostMapping
    public ShoeRepair create(@RequestBody ShoeRepair r) {
        try {
            clientsClient.get()
                    .uri("/clients/{id}", r.getClientId())
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
        } catch (WebClientResponseException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Клиент не найден");
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "clients-service недоступен");
        }

        ShoeRepair saved = repo.save(r);

        try {
            notifyClient.post()
                    .uri("/notifications")
                    .bodyValue(Map.of(
                            "message", "Новый ремонт #" + saved.getId(),
                            "client_id", saved.getClientId(),
                            "shoe_type", saved.getShoeType()))
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
        } catch (Exception ignored) {
        }

        return saved;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
