package com.secure.notes.service;

import com.secure.notes.model.Note;
import com.secure.notes.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {
    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository){
        this.noteRepository=noteRepository;
    }

    public Note createNoteForUser(String username,String content){
        Note note=new Note();
        note.setContent(content);
        note.setOwnerUsername(username);
        Note savedNote=noteRepository.save(note);
        return savedNote;
    }

    public Note updateNote(Long id,String content,String username){
        Note note=noteRepository.findById(id).orElseThrow(()->new RuntimeException("No note exists with  ID "+id));
        note.setOwnerUsername(username);
        note.setContent(content);
        Note savedNote=noteRepository.save(note);
        return savedNote;
    }

    public void deleteNote(Long id,String username){
       noteRepository.deleteById(id);
    }

    public List<Note> getAllNotes(String username){
       List<Note>notes= noteRepository.findByOwnerUsername(username);
       return notes;
    }

}
