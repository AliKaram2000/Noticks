package com.aeinae.noticks.controller;

import com.aeinae.noticks.model.Note;
import com.aeinae.noticks.model.NoteModel;

import java.util.List;

public class NoteController {
    private NoteModel noteModel;

    public NoteController() {
        this.noteModel = new NoteModel();
    }
    public void createNote(String title, String content){
        noteModel.createNote(title, content);
    }
    public List<Note> getAllNotes(){
        return noteModel.getAllNotes();
    }
}
