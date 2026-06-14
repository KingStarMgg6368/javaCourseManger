package com.example.emtehan;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;

public class CourseViewModel extends ViewModel {
    private MutableLiveData<List<Course>> courses = new MutableLiveData<>();
    private List<Course> courseList = new ArrayList<>();
    private CourseRepository repository;

    public CourseViewModel(CourseRepository repository) {
        this.repository = repository;
        loadCourses();
    }

    public LiveData<List<Course>> getCourses() {
        return courses;
    }

    private void loadCourses() {
        repository.getAllCourses(new CourseRepository.OnCoursesLoadedListener() {
            @Override
            public void onCoursesLoaded(List<Course> courseList) {
                courses.setValue(courseList);
            }
        });
    }

    public boolean addCourse(String courseName, String teacherName) {
        if (courseName == null || teacherName == null ||
                courseName.trim().isEmpty() || teacherName.trim().isEmpty()) {
            return false;
        }

        Course course = new Course(courseName.trim(), teacherName.trim());
        repository.insertCourse(course, new CourseRepository.OnTaskCompleteListener() {
            @Override
            public void onTaskComplete() {
                loadCourses();
            }
        });
        return true;
    }

    public void deleteCourse(Course course) {
        repository.deleteCourse(course, new CourseRepository.OnTaskCompleteListener() {
            @Override
            public void onTaskComplete() {
                loadCourses();
            }
        });
    }
}