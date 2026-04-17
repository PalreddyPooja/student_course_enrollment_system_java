package exam.student.service;

import java.util.HashSet;
import java.util.Iterator;

import examcom.student.model.Student;

public class IteratorService {
	
    public void traverse(HashSet<Student> set) {
        System.out.println("--- Iterator Traversal ---");

        Iterator<Student> iterator = set.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

}
