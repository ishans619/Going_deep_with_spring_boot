package com.example.NotesService.service;

import com.example.NotesService.dto.NotesRequest;
import com.example.NotesService.dto.NotesResponse;
import com.example.NotesService.exception.ResourceNotFoundException;
import com.example.NotesService.mapper.DtoMapper;
import com.example.NotesService.model.Notes;
import com.example.NotesService.repository.NotesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotesService {

    @Autowired
    private NotesRepository notesRepository;
    @Autowired
    private DtoMapper dtoMapper;

    public NotesResponse addNotes(NotesRequest notesRequest){
        Notes notes = dtoMapper.getNotes(notesRequest);
        notes.setCreatedAt(LocalDateTime.now());

        Notes savedNotes = notesRepository.save(notes);

        return dtoMapper.getNotesResponse(savedNotes);
    }

    public List<NotesResponse> getAllNotes(){
        return notesRepository.findAll()
                .stream()
                .map(dtoMapper::getNotesResponse)
                .toList();
    }

    public NotesResponse getById(Long id){
        Notes notes = notesRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("resource not found with id:" + id));
        return dtoMapper.getNotesResponse(notes);
    }

    public void delete(Long id){
        notesRepository.deleteById(id);
    }
}
