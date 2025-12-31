public class Student extends Person {
    private static double STIPEND = 36660.00;
    private double gpa;

    public Student(){
        super();
        this.gpa = 0.0;;
    }
    public Student(String name, String surname,double gpa){
        super(name, surname);
        this.gpa = gpa;
    }

    @Override
    public String getPosition() {
        return "Student:";
    }
    @Override
    public String toString(){
        return "Student:" + super.toString();
    }

    @Override
    public double getPaymentAmount() {
        if (gpa > 2.67){
            return 36660.00;
        }else{
            return 0.0;
        }
    }
}
