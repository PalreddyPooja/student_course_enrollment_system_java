package exam.student.service;
import java.util.ArrayList;

import examcom.student.model.Student;
public class ArrayListServiceDemo {
	 public ArrayList<Student> createList() {
	        ArrayList<Student> list = new ArrayList<>();

	        list.add(new Student(1, "Pooja", "Java"));
	        list.add(new Student(2, "Sowmya", "Python"));
	        list.add(new Student(3, "Anu", "C++"));
	        list.add(new Student(4, "Amulya", "Java"));
	        list.add(new Student(5, "Jahnavi", "AI"));

	        return list;
	    }

	    public void display(ArrayList<Student> list) {
	        System.out.println("ArrayList");
	        for (Student s : list) {
	            System.out.println(s);
	        }
	    }
	}
