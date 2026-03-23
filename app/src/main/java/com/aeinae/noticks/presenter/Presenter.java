package com.aeinae.noticks.presenter;

import com.aeinae.noticks.controller.NoteController;
import com.aeinae.noticks.model.Note;
import com.aeinae.noticks.view.ActivityView;

import java.util.List;

public class Presenter {
    private ActivityView view;
    private NoteController controller;
    public Presenter(ActivityView view) {
        this.view = view;
        this.controller = new NoteController();
    }
    public void createNote(String title, String content){
        if (title.isEmpty() || content.isEmpty()) {
            view.showError("Title and content required!");
            return;
        }
        controller.createNote(title, content);
        view.showNotes(controller.getAllNotes().toString());
        view.clearInputs();
    }
    public void getAllNotes() {
        List<Note> notes = controller.getAllNotes();
        if (notes.isEmpty()) {
            view.showError("Couldn't find any notes");
        } else {
            view.showNotes(notes.toString()); // ← PUSH data to view
        }
    }
}
