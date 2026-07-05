package com.example.NotesService.controller;

import com.example.NotesService.dto.NotesRequest;
import com.example.NotesService.dto.NotesResponse;
import com.example.NotesService.service.NotesService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NotesController {

    @Autowired
    private NotesService notesService;

    @PostMapping
    public ResponseEntity<NotesResponse> add(@Valid @RequestBody NotesRequest notesRequest){
        return new ResponseEntity<>(notesService.addNotes(notesRequest), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<NotesResponse>> getAllNotes(){
        return new ResponseEntity<>(notesService.getAllNotes(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotesResponse> getNotesById(@PathVariable Long id){
        return new ResponseEntity<>(notesService.getById(id), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotes(@PathVariable Long id){
        notesService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
