package week06;
public class Student extends Person {
    private String studentId;

    public Student(String FirstName,String LastName, String Gender,String studentId){
        super(FirstName, LastName, Gender);
        this.studentId=studentId;
    }
     public String getStudentId(){
        return studentId;
     }
      public void setStudentId(String studentId){
        this.studentId=studentId;
      }
       public String toString(){
        return super.toString()+ ", StudentId is "+ studentId;
       }
        public boolean equals(Student s){
            return super.equals(s) && this.studentId.equals(s.studentId);

        }
    
}
