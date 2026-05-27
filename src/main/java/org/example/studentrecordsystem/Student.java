package org.example.studentrecordsystem;

import javafx.beans.property.*;

public class Student {
    private IntegerProperty id;
    private StringProperty name;
    private StringProperty course;
    private StringProperty yearLevel;
    private StringProperty mobile;

    public Student(int id, String name, String course, String yearLevel, String mobile) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.course = new SimpleStringProperty(course);
        this.yearLevel = new SimpleStringProperty(yearLevel);
        this.mobile = new SimpleStringProperty(mobile);
    }

    // Getters
    public int getId() { return id.get(); }
    public String getName() { return name.get(); }
    public String getCourse() { return course.get(); }
    public String getYearLevel() { return yearLevel.get(); }
    public String getMobile() { return mobile.get(); }

    public IntegerProperty idProperty() { return id; }
    public StringProperty nameProperty() { return name; }
    public StringProperty courseProperty() { return course; }
    public StringProperty yearLevelProperty() { return yearLevel; }
    public StringProperty mobileProperty() { return mobile; }
}