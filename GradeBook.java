package gradetracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class GradeBook {
    private final List<Student> students = new ArrayList<>();

    public void add(Student s) {
        students.add(s);
    }

    public void removeAt(int index) {
        students.remove(index);
    }

    public void clear() {
        students.clear();
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public List<Student> all() {
        return Collections.unmodifiableList(students);
    }

    public Stats computeStats() {
        if (students.isEmpty()) {
            throw new IllegalStateException("No students to compute stats.");
        }
        double sum = 0.0;
        double highest = students.get(0).getGrade();
        double lowest = highest;
        String highestName = students.get(0).getName();
        String lowestName = highestName;

        for (Student s : students) {
            double g = s.getGrade();
            sum += g;
            if (g > highest) {
                highest = g;
                highestName = s.getName();
            }
            if (g < lowest) {
                lowest = g;
                lowestName = s.getName();
            }
        }
        double avg = sum / students.size();
        return new Stats(students.size(), avg, highest, lowest, highestName, lowestName);
    }
}

