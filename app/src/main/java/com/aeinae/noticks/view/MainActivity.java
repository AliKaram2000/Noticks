package com.aeinae.noticks.view;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.aeinae.noticks.R;
import com.aeinae.noticks.controller.NoteController;
import com.aeinae.noticks.presenter.Presenter;


public class MainActivity extends AppCompatActivity implements ActivityView{

    EditText etTitle;
    EditText etContent;
    View btnAdd;
    TextView tvNotes;
    Presenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        bindViews(findViewById(android.R.id.content));
        presenter = new Presenter(this);
        presenter.getAllNotes();
        btnAdd.setOnClickListener(v->{
            String title = etTitle.getText().toString();
            String content = etContent.getText().toString();
            presenter.createNote(title, content);

        });
    }

    private void bindViews(View view){
        etTitle = view.findViewById(R.id.etTitle);
        etContent = view.findViewById(R.id.etContent);
        btnAdd = view.findViewById(R.id.btnAdd);
        tvNotes = view.findViewById(R.id.tvNotes);

    }

    @Override
    public void showNotes(String notes) {
        tvNotes.setText(notes);
    }

    @Override
    public void showError(String message) {
        tvNotes.setText(message);
    }

    @Override
    public void clearInputs() {
        etTitle.setText("");
        etContent.setText("");
    }
}