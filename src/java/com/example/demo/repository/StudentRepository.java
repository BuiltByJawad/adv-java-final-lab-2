package com.example.demo.repository;

import com.example.demo.model.Student;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    private final Map<Long, Student> store = new ConcurrentHashMap<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public List<Student> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Student save(Student student) {
        if (student.getId() == null) {
            student.setId(idSeq.getAndIncrement());
        }
        store.put(student.getId(), student);
        return student;
    }

    public Optional<Student> update(Long id, Student student) {
        if (!store.containsKey(id)) {
            return Optional.empty();
        }
        student.setId(id);
        store.put(id, student);
        return Optional.of(student);
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}
