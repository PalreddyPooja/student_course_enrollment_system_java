package exam.student.service;

import java.util.HashSet;

import examcom.student.model.Student;

public class HashSetService {
	
	public HashSet<Student> createSet() {
        HashSet<Student> set = new HashSet<>();

        set.add(new Student(1, "Pooja", "Java"));
        set.add(new Student(2, "Sowmya", "Python"));
        set.add(new Student(3, "Ammu", "C++"));
        set.add(new Student(1, "Duplicate", "Java"));

        return set;
    }
	
    public void display(HashSet<Student> set) {
        System.out.println("HashSet");
        for (Student s : set) {
            System.out.println(s);
        }
    }
}
