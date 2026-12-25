package com.example.day25lab7.Service;

import com.example.day25lab7.API.ApiResponse;
import com.example.day25lab7.Model.Courses;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CoursesService {

    ArrayList<Courses> courses = new ArrayList<>();

    public ArrayList<Courses> getCourses() {
        return courses;
    }

    public void addCourse(Courses course) {
        courses.add(course);
    }

    public boolean updateCourse (Courses course, String id) {

        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                courses.set(i, course);
                return true;
            }
        }

        return false;
    }

    public boolean deleteCourse (String id) {

//        for (int i = 0; i < courses.size(); i++) {
//            if (courses.get(i).getId().equals(id)) {
//                courses.remove(i);
//                return true;
//            }
//        }

        for (Courses courses1 : courses) {
            if (courses1.getId().equals(id)) {
                courses.remove(courses1);
                return true;
            }
        }

        return false;
    }

    //get not started courses
//    public ArrayList<Courses> getNotStartedCourses (String status)



    //get short courses (less than or equal 8 weeks)

    public ArrayList<Courses> getCoursesByPeriod (String period) {
        ArrayList<Courses> shortCourses = new ArrayList<>();
        ArrayList<Courses> longCourses = new ArrayList<>();

        for (Courses courses1 : courses) {
            if (period.equalsIgnoreCase("short")) {
                if (courses1.getPeriod() <= 8) {
                    shortCourses.add(courses1);
                    return shortCourses;
                }
            }
            if (period.equalsIgnoreCase("long")) {
                if (courses1.getPeriod() > 8) {
                    longCourses.add(courses1);
                    return longCourses;
                }
            }
        }

        return null;
    }
}
