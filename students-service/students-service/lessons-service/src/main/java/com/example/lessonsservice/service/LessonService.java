package com.example.lessonsservice.service;

import com.example.lessonsservice.model.Lesson;
import com.example.lessonsservice.repository.LessonRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class LessonService {
    private final LessonRepository repo;

    public LessonService(LessonRepository repo) {
        this.repo = repo;
    }

    public Flux<Lesson> findAll() { return repo.findAll(); }
    public Mono<Lesson> findById(Long id) { return repo.findById(id); }
    public Mono<Lesson> create(Lesson l) { return repo.save(l); }
    public Mono<Lesson> update(Long id, Lesson l) {
        return repo.findById(id).flatMap(existing -> {
            Lesson updated = new Lesson(existing.id(), l.studentId(), l.tutor(), l.subject(),
                    l.scheduledAt(), l.durationMinutes(), l.notes());
            return repo.save(updated);
        });
    }
    public Mono<Void> delete(Long id) { return repo.deleteById(id); }
    public Flux<Lesson> findByStudentId(Long studentId) { return repo.findAllByStudentId(studentId); }
}
