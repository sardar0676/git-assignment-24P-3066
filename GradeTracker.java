
public class GradeTracker {

    public static void main(String[] args) {

        Student s1 = new Student("Ali", "101", 85);
        Student s2 = new Student("Ahmed", "102", 90);
        Student s3 = new Student("Sara", "103", 78);

        System.out.println("Student Grade Tracker");

        System.out.println(s1.name + " Average: " + s1.average());
        System.out.println(s2.name + " Average: " + s2.average());
        System.out.println(s3.name + " Average: " + s3.average());
    }
}
