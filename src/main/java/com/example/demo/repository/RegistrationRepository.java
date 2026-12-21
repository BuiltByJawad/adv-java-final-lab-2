package com.example.demo.repository;

import com.example.demo.model.Registration;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class RegistrationRepository {

    private final Map<Long, Registration> store = new ConcurrentHashMap<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public List<Registration> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Registration> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Registration save(Registration registration) {
        if (registration.getId() == null) {
            registration.setId(idSeq.getAndIncrement());
        }
        store.put(registration.getId(), registration);
        return registration;
    }

    public Optional<Registration> update(Long id, Registration registration) {
        if (!store.containsKey(id)) {
            return Optional.empty();
        }
        registration.setId(id);
        store.put(id, registration);
        return Optional.of(registration);
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}
