package com.aeinae.noticks.view;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.aeinae.noticks.R;
import com.aeinae.noticks.controller.NoteController;


public class MainActivity extends AppCompatActivity {

    EditText etTitle;
    EditText etContent;
    View btnAdd;
    TextView tvNotes;
    NoteController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        bindViews(findViewById(android.R.id.content));
        controller = new NoteController();
        btnAdd.setOnClickListener(v->{
            String title = etTitle.getText().toString();
            String content = etContent.getText().toString();
            controller.createNote(title, content);
            tvNotes.setText(controller.getAllNotes().toString());
        });
    }

    private void bindViews(View view){
        etTitle = view.findViewById(R.id.etTitle);
        etContent = view.findViewById(R.id.etContent);
        btnAdd = view.findViewById(R.id.btnAdd);
        tvNotes = view.findViewById(R.id.tvNotes);

    }
}