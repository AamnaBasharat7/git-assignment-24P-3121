
public class Student{

    String name;
    String rollNumber;
    double[] marks;

    Student(String name, String rollNumber, double[] marks){
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    double average(){
        double total = 0;

        for(int i = 0; i < marks.length; i++){
            total = total + marks[i];
        }

        return total / marks.length;
    }
}
