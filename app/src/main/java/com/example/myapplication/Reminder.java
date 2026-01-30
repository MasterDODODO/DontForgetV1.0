package com.example.myapplication;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(tableName = "reminders")
public class Reminder implements Serializable {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String title;
    public String time;
    public String priority;
    public int type; // 0: Birthday, 1: Medicine, 2: Meeting, 3: Custom

    public Reminder(String title, String time, String priority, int type) {
        this.title = title;
        this.time = time;
        this.priority = priority;
        this.type = type;
    }
}