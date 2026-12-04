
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

    String grade(){

        double avg = average();

        if(avg >= 85){
            return "A";
        }
        else if(avg >= 80){
            return "B";
        }
        else if(avg >= 70){
            return "C";
        }
        else if(avg >= 60){
            return "D";
        }
        else{
            return "F";
        }
    }
}
