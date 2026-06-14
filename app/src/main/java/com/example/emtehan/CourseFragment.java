package com.example.emtehan;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.List;

public class CourseFragment extends Fragment {

    private TextInputEditText etCourseName, etTeacherName;
    private MaterialButton btnAdd;
    private RecyclerView rvCourses;
    private CourseAdapter courseAdapter;
    private CourseViewModel viewModel;
    private CourseDatabase database;
    private CourseRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_course, container, false);

        etCourseName = view.findViewById(R.id.etCourseName);
        etTeacherName = view.findViewById(R.id.etTeacherName);
        btnAdd = view.findViewById(R.id.btnAdd);
        rvCourses = view.findViewById(R.id.rvCourses);

        // Initialize Database and Repository
        database = CourseDatabase.getDatabase(requireContext());
        repository = new CourseRepository(database.courseDao());
        viewModel = new CourseViewModel(repository);

        setupRecyclerView();
        observeCourses();
        setupAddButton();

        return view;
    }

    private void setupRecyclerView() {
        courseAdapter = new CourseAdapter(new java.util.ArrayList<>(), course -> {
            viewModel.deleteCourse(course);
            Toast.makeText(requireContext(), "دوره حذف شد", Toast.LENGTH_SHORT).show();
        });
        rvCourses.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvCourses.setAdapter(courseAdapter);
    }

    private void observeCourses() {
        viewModel.getCourses().observe(getViewLifecycleOwner(), new Observer<List<Course>>() {
            @Override
            public void onChanged(List<Course> courses) {
                if (courses != null) {
                    courseAdapter.updateCourses(courses);
                }
            }
        });
    }

    private void setupAddButton() {
        btnAdd.setOnClickListener(v -> {
            String courseName = etCourseName.getText().toString().trim();
            String teacherName = etTeacherName.getText().toString().trim();

            if (viewModel.addCourse(courseName, teacherName)) {
                etCourseName.setText("");
                etTeacherName.setText("");
                Toast.makeText(requireContext(), "دوره با موفقیت اضافه شد", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(requireContext(), "لطفاً تمام فیلدها را پر کنید", Toast.LENGTH_SHORT).show();
            }
        });
    }
}