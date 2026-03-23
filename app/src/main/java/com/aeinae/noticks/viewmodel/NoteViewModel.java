package com.aeinae.noticks.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.aeinae.noticks.controller.NoteController;
import com.aeinae.noticks.model.Note;
import java.util.List;

public class NoteViewModel extends ViewModel {
    private NoteController controller;
    private MutableLiveData<List<Note>> notes = new MutableLiveData<>();
    public NoteViewModel() {
        this.controller = new NoteController();
    }
    public void createNote(String title, String content){
        controller.createNote(title, content);
        notes.setValue(controller.getAllNotes());
    }
    public LiveData<List<Note>> getAllNotes(){
        return notes;
    }

}
