import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {
        File studentsFile = new File("C:\\Users\\Raverton\\IdeaProjects\\Assignment2\\src\\source\\students_data");
        File employeesFile = new File("C:\\Users\\Raverton\\IdeaProjects\\Assignment2\\src\\source\\employees_data");

        Scanner studentsScanner = new Scanner(studentsFile);
        Scanner employeesScanner = new Scanner(employeesFile);

        ArrayList<Person> people = new ArrayList<>();

        while(studentsScanner.hasNext()){
            String name = studentsScanner.next();
            String surname = studentsScanner.next();
            double gpa = studentsScanner.nextDouble();


            people.add(new Student(name, surname, gpa));

        }
        while(employeesScanner.hasNext()) {
            String name = employeesScanner.next();
            String surname = employeesScanner.next();
            String position = employeesScanner.next();
            double salary = employeesScanner.nextDouble();



            people.add(new Employee(name, surname, position, salary));

        }
        Collections.sort(people);
        printData(people);
    }
    public static void printData(Iterable<Person> people){
        for(Person p : people){
            System.out.println(p.toString() + "earns " + p.getPaymentAmount() + "tenge");
        }
    }
}
