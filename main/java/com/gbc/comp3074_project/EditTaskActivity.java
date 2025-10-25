package com.gbc.comp3074_project;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class EditTaskActivity extends AppCompatActivity {

    private EditText editTitle, editDescription, editDate;
    private Button save;
    private int taskIndex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_task);

        editTitle = findViewById(R.id.editTitle);
        editDescription = findViewById(R.id.editDescription);
        editDate = findViewById(R.id.editDate);
        save = findViewById(R.id.save);

        // Get task index passed via Intent
        taskIndex = getIntent().getIntExtra("taskIndex", -1);

        if (taskIndex != -1 && MainActivity.taskList != null && taskIndex < MainActivity.taskList.size()) {
            MainActivity.Task task = MainActivity.taskList.get(taskIndex);
            editTitle.setText(task.title);
            editDescription.setText(task.description);
            editDate.setText(task.dueDate);
        }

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

                DatePickerDialog datePickerDialog = new DatePickerDialog(EditTaskActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int y, int m, int d) {
                                editDate.setText(d + "/" + (m + 1) + "/" + y);
                            }
                        }, year, month, day);
                datePickerDialog.show();
            }
        });

        // Save changes button
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (taskIndex != -1 && MainActivity.taskList != null && taskIndex < MainActivity.taskList.size()) {
                    MainActivity.Task task = MainActivity.taskList.get(taskIndex);
                    task.title = editTitle.getText().toString();
                    task.description = editDescription.getText().toString();
                    task.dueDate = editDate.getText().toString();
                }
                finish();
            }
        });
    }
}