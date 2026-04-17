package exam.student.service;

import java.util.LinkedHashSet;

import examcom.student.model.Student;

public class LinkedHashSetService {
    public LinkedHashSet<Student> createSet() {
        LinkedHashSet<Student> set = new LinkedHashSet<>();

        set.add(new Student(1, "Ammu", "Java"));
        set.add(new Student(2, "Chinnoda", "Python"));
        set.add(new Student(3, "Amulya", "C++"));

        return set;
    }

    public void display(LinkedHashSet<Student> set) {
        System.out.println("LinkedHashSet");
        for (Student s : set) {
            System.out.println(s);
        }
    }

}
