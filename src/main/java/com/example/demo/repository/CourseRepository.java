package com.example.demo.repository;

import com.example.demo.model.Course;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class CourseRepository {

    private final Map<Long, Course> store = new ConcurrentHashMap<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public List<Course> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Course> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Course save(Course course) {
        if (course.getId() == null) {
            course.setId(idSeq.getAndIncrement());
        }
        store.put(course.getId(), course);
        return course;
    }

    public Optional<Course> update(Long id, Course course) {
        if (!store.containsKey(id)) {
            return Optional.empty();
        }
        course.setId(id);
        store.put(id, course);
        return Optional.of(course);
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}
