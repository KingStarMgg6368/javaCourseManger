package com.example.emtehan;

import android.os.AsyncTask;
import java.util.List;

public class CourseRepository {
    private CourseDao courseDao;

    public CourseRepository(CourseDao courseDao) {
        this.courseDao = courseDao;
    }

    public void insertCourse(Course course, OnTaskCompleteListener listener) {
        new InsertAsyncTask(courseDao, listener).execute(course);
    }

    public void deleteCourse(Course course, OnTaskCompleteListener listener) {
        new DeleteAsyncTask(courseDao, listener).execute(course);
    }

    public void getAllCourses(OnCoursesLoadedListener listener) {
        new GetAllAsyncTask(courseDao, listener).execute();
    }

    // AsyncTask for Insert
    private static class InsertAsyncTask extends AsyncTask<Course, Void, Void> {
        private CourseDao courseDao;
        private OnTaskCompleteListener listener;

        InsertAsyncTask(CourseDao courseDao, OnTaskCompleteListener listener) {
            this.courseDao = courseDao;
            this.listener = listener;
        }

        @Override
        protected Void doInBackground(Course... courses) {
            courseDao.insertCourse(courses[0]);
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            if (listener != null) listener.onTaskComplete();
        }
    }

    // AsyncTask for Delete
    private static class DeleteAsyncTask extends AsyncTask<Course, Void, Void> {
        private CourseDao courseDao;
        private OnTaskCompleteListener listener;

        DeleteAsyncTask(CourseDao courseDao, OnTaskCompleteListener listener) {
            this.courseDao = courseDao;
            this.listener = listener;
        }

        @Override
        protected Void doInBackground(Course... courses) {
            courseDao.deleteCourse(courses[0]);
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            if (listener != null) listener.onTaskComplete();
        }
    }

    // AsyncTask for GetAll
    private static class GetAllAsyncTask extends AsyncTask<Void, Void, List<Course>> {
        private CourseDao courseDao;
        private OnCoursesLoadedListener listener;

        GetAllAsyncTask(CourseDao courseDao, OnCoursesLoadedListener listener) {
            this.courseDao = courseDao;
            this.listener = listener;
        }

        @Override
        protected List<Course> doInBackground(Void... voids) {
            return courseDao.getAllCourses();
        }

        @Override
        protected void onPostExecute(List<Course> courses) {
            if (listener != null) listener.onCoursesLoaded(courses);
        }
    }

    // Listeners
    public interface OnTaskCompleteListener {
        void onTaskComplete();
    }

    public interface OnCoursesLoadedListener {
        void onCoursesLoaded(List<Course> courses);
    }
}