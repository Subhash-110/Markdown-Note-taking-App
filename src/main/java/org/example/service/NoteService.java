package org.example.service;

import org.example.model.Note;
import java.util.List;

public interface NoteService {

    Note saveNote(Note note);

    List<Note> getAllNotes();

    String renderNote(Long id);

    boolean deleteNote(Long id);   // NEW
}
