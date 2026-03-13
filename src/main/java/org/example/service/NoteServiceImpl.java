package org.example.service;

import org.example.model.Note;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.html.HtmlRenderer;
import com.vladsch.flexmark.util.ast.Node;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NoteServiceImpl implements NoteService {

    private final List<Note> notes = new ArrayList<>();
    private Long idCounter = 1L;

    @Override
    public Note saveNote(Note note) {
        note.setId(idCounter++);
        notes.add(note);
        return note;
    }

    @Override
    public List<Note> getAllNotes() {
        return notes;
    }

    @Override
    public String renderNote(Long id) {

        for (Note note : notes) {
            if (note.getId().equals(id)) {

                Parser parser = Parser.builder().build();
                HtmlRenderer renderer = HtmlRenderer.builder().build();

                Node document = parser.parse(note.getContent());
                return renderer.render(document);
            }
        }

        return "Note not found";
    }

    @Override
    public boolean deleteNote(Long id) {

        for (Note note : notes) {
            if (note.getId().equals(id)) {
                notes.remove(note);
                return true;
            }
        }

        return false;
    }
}
