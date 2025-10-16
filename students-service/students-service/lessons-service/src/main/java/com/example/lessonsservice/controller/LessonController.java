package com.example.lessonsservice.controller;

import com.example.lessonsservice.model.Lesson;
import com.example.lessonsservice.service.LessonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
        import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/lessons")
public class LessonController {
    private final LessonService service;

    public LessonController(LessonService service) { this.service = service; }

    @GetMapping
    public Flux<Lesson> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Lesson>> getById(@PathVariable Long id) {
        return service.findById(id).map(ResponseEntity::ok).defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("/student/{studentId}")
    public Flux<Lesson> byStudent(@PathVariable Long studentId) { return service.findByStudentId(studentId); }

    @PostMapping
    public Mono<Lesson> create(@RequestBody Lesson l) { return service.create(l); }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Lesson>> update(@PathVariable Long id, @RequestBody Lesson l) {
        return service.update(id, l).map(ResponseEntity::ok).defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> delete(@PathVariable Long id) {
        return service.delete(id).thenReturn(ResponseEntity.noContent().build());
    }
}


