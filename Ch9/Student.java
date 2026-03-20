public class Student {
    private int StudentId;
    private String Name;
    private double gpa;

    public Student(int StudentId, String Name, double gpa) {
        this.StudentId = StudentId;
        this.Name = Name;
        this.gpa = gpa;
    }

    public void displayInfo() {
        System.out.println("----- student Info -----");
        System.out.println("Student ID : " + this.StudentId);
        System.out.println("Student Name : " + this.Name);
        System.out.println("Gpa : " + this.gpa);
    }
    public String getinfo(){
        return this.StudentId+" "+this.Name+""+this.gpa;
    
    }
}