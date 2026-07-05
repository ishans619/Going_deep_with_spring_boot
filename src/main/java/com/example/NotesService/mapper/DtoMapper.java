package com.example.NotesService.mapper;

import com.example.NotesService.dto.NotesRequest;
import com.example.NotesService.dto.NotesResponse;
import com.example.NotesService.model.Notes;
import org.springframework.stereotype.Component;

@Component
public class DtoMapper {

    public Notes getNotes(NotesRequest notesRequest){
        Notes notes = new Notes();
        notes.setTitle(notesRequest.getTitle());
        notes.setContent(notesRequest.getContent());
        return notes;
    }

    public NotesResponse getNotesResponse(Notes notes){
        NotesResponse notesResponse = new NotesResponse();
        notesResponse.setId(notes.getId());
        notesResponse.setTitle(notes.getTitle());
        notesResponse.setContent(notes.getContent());
        notesResponse.setCreatedAt(notes.getCreatedAt());
        return notesResponse;
    }
}
