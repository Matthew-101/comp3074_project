package com.gbc.comp3074_project;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Calendar;

public class AddTaskActivity extends AppCompatActivity {

    private EditText editTitle, editDescription, editDate;
    private Button save;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        editTitle = findViewById(R.id.editTitle);
        editDescription = findViewById(R.id.editDescription);
        editDate = findViewById(R.id.editDate);
        save = findViewById(R.id.save);

        // Due date picker
        editDate.setFocusable(false);
        editDate.setClickable(true);
        editDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(AddTaskActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int y, int m, int d) {
                                editDate.setText(d + "/" + (m + 1) + "/" + y);
                            }
                        }, year, month, day);
                datePickerDialog.show();
            }
        });

        // Save button
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String title = editTitle.getText().toString();
                String desc = editDescription.getText().toString();
                String due = editDate.getText().toString();

                if (!title.isEmpty()) {
                    if (MainActivity.taskList == null) {
                        MainActivity.taskList = new ArrayList<>();
                    }
                    MainActivity.taskList.add(new MainActivity.Task(title, desc, due));
                }
                finish(); // Return to MainActivity
            }
        });
    }
}