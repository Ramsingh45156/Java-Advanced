import java.util.Scanner;

class Student {
    int roll;
    String name;
    double marks;

    // Constructor
    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }
}

public class StudentAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        Student[] students = new Student[n];

        // Input student data
        for(int i = 0; i < n; i++) {
            System.out.println("\nEnter details for student " + (i+1));

            System.out.print("Roll Number: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Marks: ");
            double marks = sc.nextDouble();

            students[i] = new Student(roll, name, marks);
        }

        double total = 0;
        double highest = students[0].marks;
        Student topper = students[0];

        // Calculate total & highest
        for(int i = 0; i < n; i++) {
            total += students[i].marks;

            if(students[i].marks > highest) {
                highest = students[i].marks;
                topper = students[i];
            }
        }

        double average = total / n;

        int aboveAverageCount = 0;

        // Count above average students
        for(int i = 0; i < n; i++) {
            if(students[i].marks > average) {
                aboveAverageCount++;
            }
        }

        // Output
        System.out.println("\nAverage Marks: " + average);
        System.out.println("Topper: " + topper.name + 
                           " (Roll: " + topper.roll + 
                           ", Marks: " + topper.marks + ")");
        System.out.println("Students above average: " + aboveAverageCount);

        sc.close();
    }
}