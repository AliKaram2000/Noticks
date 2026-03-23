package com.aeinae.noticks.view;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.aeinae.noticks.R;
import com.aeinae.noticks.model.Note;
import com.aeinae.noticks.viewmodel.NoteViewModel;


public class MainActivity extends AppCompatActivity {

    EditText etTitle;
    EditText etContent;
    View btnAdd;
    TextView tvNotes;
    NoteViewModel viewModel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        bindViews(findViewById(android.R.id.content));
        viewModel = new ViewModelProvider(this).get(NoteViewModel.class); // ✅
         btnAdd.setOnClickListener(v->{
            String title = etTitle.getText().toString();
            String content = etContent.getText().toString();
            viewModel.createNote(title, content);
        });
        viewModel.getAllNotes().observe(this, notes->{
            tvNotes.setText("");
            for(Note note : notes){
                tvNotes.append(note.toString() + " ");
            }
        });
    }

    private void bindViews(View view){
        etTitle = view.findViewById(R.id.etTitle);
        etContent = view.findViewById(R.id.etContent);
        btnAdd = view.findViewById(R.id.btnAdd);
        tvNotes = view.findViewById(R.id.tvNotes);

    }
}