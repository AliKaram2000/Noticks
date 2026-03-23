package com.aeinae.noticks.model;

import java.util.ArrayList;
import java.util.List;

public class NoteModel {
    private List<Note> notes = new ArrayList<Note>();

    /*
        private NoteModel() {
        }
        public NoteModel getInstance(){
            if(this == null) {
                return new NoteModel();
            }else{
                return this;
            }
        }*/
    public void createNote(String title, String content){
        notes.add(new Note(title, content));
    }
    public List<Note> getAllNotes(){
        return notes;
    }
}
