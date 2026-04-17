package exam.student.service;

import java.util.ArrayList;
import java.util.LinkedList;

import examcom.student.model.Student;

public class LinkedListService {
	
	public LinkedList<Student> process(ArrayList<Student> arrayList) {
        LinkedList<Student> linkedList = new LinkedList<>(arrayList);

        
        linkedList.addFirst(new Student(100, "FirstStudent", "ML"));

     
        linkedList.removeLast();

        return linkedList;
    }

    public void display(LinkedList<Student> list) {
        System.out.println("--- LinkedList ---");
        for (Student s : list) {
            System.out.println(s);
        }
    }
}
