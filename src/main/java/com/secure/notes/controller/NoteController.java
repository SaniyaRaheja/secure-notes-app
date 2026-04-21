package com.secure.notes.controller;

import com.secure.notes.model.Note;
import com.secure.notes.service.NoteService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class NoteController {
    private final NoteService noteService;
    public NoteController(NoteService noteService){
        this.noteService=noteService;
    }
    @GetMapping("/notes")
    public List<Note> getAllNotes(@AuthenticationPrincipal UserDetails userDetails){
        System.out.println("User details "+ userDetails.getUsername() );
        return noteService.getAllNotes(userDetails.getUsername());
    }

    @PutMapping("/notes/{id}")
    public Note updateNote(@PathVariable Long id, @RequestBody String content,@AuthenticationPrincipal UserDetails userDetails){
        return noteService.updateNote(id,content,userDetails.getUsername());
    }

    @DeleteMapping("/notes/{id}")
    public void deleteNote(@PathVariable Long id,@AuthenticationPrincipal UserDetails userDetails){
        System.out.println("Deleting user "+id);
        noteService.deleteNote(id,userDetails.getUsername());
    }

    @PostMapping("/notes")
    public Note createNote(@RequestBody String content,@AuthenticationPrincipal UserDetails userDetails){
        System.out.println("Creating a Note ");
        return noteService.createNoteForUser(userDetails.getUsername(),content);
    }


}
