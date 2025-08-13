//class to represent a student and calculate their grade
//Author: Modaka Priya
public class Student {
        private String name;
        private int rollNumber;
        private double marks;
        private String grade;

        public Student(String name, int rollNumber, double marks) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.marks = marks;
            this.grade = calculateGrade();
        }

        private String calculateGrade() {
            if (marks >= 90) return "A";
            else if (marks >= 75) return "B";
            else if (marks >= 50) return "C";
            else return "F";
        }

        public String getDetails() {
            return rollNumber + " - " + name + " - Marks: " + marks + " - Grade: " + grade;
        }
    }
