package com.example.flashcards.controller;

import com.example.flashcards.model.Flashcard;
import com.example.flashcards.repository.FlashcardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flashcards")
@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
public class FlashcardController {

    @Autowired
    private FlashcardRepository flashcardRepository;

    // Get all flashcards
    @GetMapping
    public List<Flashcard> getAllFlashcards() {
        return flashcardRepository.findAll();
    }

    // Create new flashcard
    @PostMapping
    public Flashcard createFlashcard(@RequestBody Flashcard flashcard) {
        return flashcardRepository.save(flashcard);
    }

    // Delete flashcard by id
    @DeleteMapping("/{id}")
    public void deleteFlashcard(@PathVariable("id") Long id) {
        flashcardRepository.deleteById(id);
    }

    // Mark as read (progress +1)
    @PutMapping("/{id}/progress")
    public Flashcard updateProgress(@PathVariable("id") Long id) {
        Flashcard flashcard = flashcardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flashcard not found with id " + id));
        flashcard.setProgress(flashcard.getProgress() + 1);
        return flashcardRepository.save(flashcard);
    }
}
