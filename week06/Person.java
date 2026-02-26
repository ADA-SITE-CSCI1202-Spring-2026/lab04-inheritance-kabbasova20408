package week06;
public class Person {
    private String FirstName;
    private String LastName;
    private String Gender;

    public Person(String Firstname,String LastName, String Gender){
        this.FirstName= Firstname;
        this.LastName=LastName;
        this.Gender=Gender;
    }

    public String getFirst(){
        return FirstName;
    }
    public void setFirst(String FirstName){
        this.FirstName=FirstName;
    }
    public String getLast(){
        return LastName;
    }
    public void setLast(String LastName){
        this.LastName=LastName;

    }
    public String getGender(){
       return Gender;
    }
    public void setGender(String Gender){
        this.Gender=Gender;
    }
    public String toString(){
        return "Name is " + FirstName+ "Surname is "+ LastName+ "Gender is "+Gender;
    }
    public boolean equals(Person p){
        return this.FirstName.equals(p.FirstName) && this.LastName.equals(p.LastName) && this.Gender.equals(p.Gender);
    }

}
