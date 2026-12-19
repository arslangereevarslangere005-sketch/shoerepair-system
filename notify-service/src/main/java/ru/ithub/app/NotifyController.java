package ru.ithub.app;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/notifications")
public class NotifyController {

    private static final Logger log = LoggerFactory.getLogger(NotifyController.class);
    private final List<Map<String, Object>> notifications = new CopyOnWriteArrayList<>();

    @PostMapping
    public Map<String, Object> send(@RequestBody Map<String, Object> body) {
        Map<String, Object> n = new HashMap<>(body);
        n.put("id", notifications.size() + 1);
        n.put("sent_at", new Date().toString());
        notifications.add(n);
        log.info("SMS-шлюз (имитация Ремонт обуви): {}", body);
        return n;
    }

    @GetMapping
    public List<Map<String, Object>> list() {
        return notifications;
    }
}
