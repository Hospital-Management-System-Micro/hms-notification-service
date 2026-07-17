package com.enterprise.hms.notification.service.service;

import com.enterprise.hms.notification.service.domain.entity.NotificationAlert;
import com.enterprise.hms.notification.service.repository.NotificationAlertRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationAlertService {

    private final NotificationAlertRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public NotificationAlert create(NotificationAlert entity) {
        log.info("Creating new {}", "NotificationAlert");
        NotificationAlert saved = repository.save(entity);
        
        // Publish state-change event to Kafka (Eventual Consistency / Outbox pattern approach)
        kafkaTemplate.send("notificationalert-events", saved.getId().toString(), saved);
        return saved;
    }

    @Transactional(readOnly = true)
    public List<NotificationAlert> getAllActive() {
        return repository.findByStatus("ACTIVE");
    }
}
