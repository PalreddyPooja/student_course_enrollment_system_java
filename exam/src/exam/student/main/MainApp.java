package exam.student.main;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;

import exam.student.service.ArrayListServiceDemo;
import exam.student.service.DuplicateService;
import exam.student.service.HashSetService;
import exam.student.service.IteratorService;
import exam.student.service.LinkedHashSetService;
import exam.student.service.LinkedListService;
import examcom.student.model.Student;

public class MainApp {
	
	public static void main(String[] args) {

        ArrayListServiceDemo arrayService = new ArrayListServiceDemo();
        ArrayList<Student> list = arrayService.createList();
        arrayService.display(list);

        DuplicateService dupService = new DuplicateService();
        dupService.addStudent(list, new Student(3, "Duplicate", "Java")); 
        dupService.addStudent(list, new Student(6, "NewStudent", "Cloud")); 

        LinkedListService linkedService = new LinkedListService();
        LinkedList<Student> linkedList = linkedService.process(list);
        linkedService.display(linkedList);

        HashSetService hashService = new HashSetService();
        HashSet<Student> hashSet = hashService.createSet();
        hashService.display(hashSet);

        LinkedHashSetService linkedHashService = new LinkedHashSetService();
        LinkedHashSet<Student> linkedHashSet = linkedHashService.createSet();
        linkedHashService.display(linkedHashSet);

        IteratorService iteratorService = new IteratorService();
        iteratorService.traverse(hashSet);
    }

}
