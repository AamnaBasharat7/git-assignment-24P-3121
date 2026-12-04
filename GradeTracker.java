
public class GradeTracker{

    public static void main(String[] args){

        Student s1 = new Student("Ali", "24P-1001", new double[]{85, 90, 80});
        Student s2 = new Student("Sara", "24P-1002", new double[]{75, 80, 85});
        Student s3 = new Student("Ahmed", "24P-1003", new double[]{90, 95, 88});

        System.out.println("Student Average Marks");

        System.out.println(s1.name + ": " + s1.average());
        System.out.println(s2.name + ": " + s2.average());
        System.out.println(s3.name + ": " + s3.average());
    }
}
