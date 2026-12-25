package com.example.day25lab7.Service;

import com.example.day25lab7.Model.Classes;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ClassesService {

    ArrayList<Classes> classes = new ArrayList<>();

    public ArrayList<Classes> getClasses () {

        return classes;
    }

    public void addClass (Classes classes1) {

        classes.add(classes1);
    }

    public boolean updateClass (Classes classes1, String id) {

        for (int i = 0; i < classes.size(); i++) {

            if (classes.get(i).getId().equals(id)) {
                classes.set(i, classes1);
                return true;
            }
        }

        return false;
    }

    public boolean deleteClass (String id) {

        for (int i = 0; i < classes.size(); i++) {

            if (classes.get(i).getId().equals(id)) {
                classes.remove(i);
                return true;
            }
        }

        return false;
    }

   public ArrayList<Classes> getClassOccupied (String s) {

        ArrayList<Classes> classesOccupied = new ArrayList<>();
        ArrayList<Classes> classesNotOccupied = new ArrayList<>();

        for (Classes classes1 : classes) {
            if (s.equalsIgnoreCase("on")) {
                if (classes1.isOccupied()) {
                    classesOccupied.add(classes1);
                    return classesOccupied;
                }
            }
            if (s.equalsIgnoreCase("off")) {
                if (!classes1.isOccupied()) {
                    classesNotOccupied.add(classes1);
                    return classesNotOccupied;
                }
            }
        }

        return null;
   }
}
