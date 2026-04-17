package examcom.student.model;
import java.util.Objects;

public class Student {
	int id;
	String name;
	String course;
	public Student(int id,String name,String course) {
		this.id=id;
		this.name=name;
		this.course=course;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String toString(){
		return "Student [ID=" + id + ", Name=" + name + ", Course=" + course + "]";
	}
	public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return id == s.id;
    }
    public int hashCode() {
        return Objects.hash(id);
    }

}
