package org.example.controller;

import org.example.model.Note;
import org.example.service.NoteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping
    public Note saveNote(@RequestBody Note note) {
        return noteService.saveNote(note);
    }

    @GetMapping
    public List<Note> getNotes() {
        return noteService.getAllNotes();
    }

    @GetMapping("/{id}/render")
    public String renderNote(@PathVariable Long id) {
        return noteService.renderNote(id);
    }

    @DeleteMapping("/{id}")
    public String deleteNote(@PathVariable Long id) {

        boolean deleted = noteService.deleteNote(id);

        if (deleted) {
            return "Note deleted successfully";
        } else {
            return "Note not found";
        }
    }
}
