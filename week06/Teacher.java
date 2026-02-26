package week06;
public class Teacher extends Person {
    private String department;
    private String [] courses;

public Teacher(String FirstName,String LastName,String Gender,String department,String[] courses){
    super(FirstName, LastName, Gender);
    this.department=department;
    this.courses=courses;
}
public String getDepartment(){
    return department;
}
public void setDepartment(String department){
    this.department=department;
}
public String[] getCourses(){
    return courses;
}
public void setCourses(String[] courses){
    this.courses=courses;
}
public String toString(){
    return super.toString() + ", Department: "+ department+", Courses are: "+courses; 
}
public boolean equals(Teacher t){
    return super.equals(t) && this.department.equals(t.department) && this.courses.equals(t.courses);
}
}