public class DegreePrintclass {
    public static void main(String[] args) {
        // Sample student details
        String rollNo = "abc";
        String regNo = "20XX";
        String studentName = "xyz";

        String[] subjects = {"S1", "S2", "S3", "S4", "S5", "S6"};
        
        int[] obtainedMarks = {85, 75, 65, 88, 92, 70}; 
        int[] maxMarks = {100, 100, 100, 100, 100, 100};

        int totalObtained = 0;
        int totalMax = 0;

        System.out.println("Bachelor of Technology\n");
        System.out.println("Roll no : " + rollNo);
        System.out.println("Reg. No : " + regNo);
        System.out.println("Student name : " + studentName + "\n");
        // used AI for this:
        System.out.println("---------------------------------------------------------");
        System.out.printf("%-12s %-18s %-12s %-10s\n", "Subject", "Obtained Marks", "Max Marks", "Grade");
        System.out.println("---------------------------------------------------------");

        for (int i = 0; i < subjects.length; i++) {
            totalObtained += obtainedMarks[i];
            totalMax += maxMarks[i];
            
            String grade = calculateGrade(obtainedMarks[i]);
            System.out.printf("%-12s %-18d %-12d %-10s\n", subjects[i], obtainedMarks[i], maxMarks[i], grade);
        }

        System.out.println("---------------------------------------------------------");
        
        double percentage = (double) totalObtained / totalMax * 100;
        String overallGrade = calculateGrade((int) percentage);

        System.out.println("Total:       " + totalObtained + " / " + totalMax);
        System.out.printf("Percentage:  %.2f%%\n", percentage);
        System.out.println("Grade:       " + overallGrade);
    }

    public static String calculateGrade(int marks) {
        if (marks >= 90) {
            return "O";
        } else if (marks >= 80) {
            return "A";
        } else if (marks >= 70) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else if (marks >= 50) {
            return "D";
        } else {
            return "F";
        }
    }
}
    
