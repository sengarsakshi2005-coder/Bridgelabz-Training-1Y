import java.util.Random;

public class StudentGradeSystem {

   
    public static int[][] generateMarks(int students) {

        Random r = new Random();
        int[][] marks = new int[students][3]; 

        for (int i = 0; i < students; i++) {
            for (int j = 0; j < 3; j++) {// 10–99
            }
        }
        return marks;
    }

    
    public static double[][] calculateStats(int[][] marks) {

        int n = marks.length;
        double[][] stats = new double[n][3]; 

        for (int i = 0; i < n; i++) {

            int total = marks[i][0] + marks[i][1] + marks[i][2];
            double avg = total / 3.0;
            double percent = (total / 300.0) * 100;

            
            avg = Math.round(avg * 100.0) / 100.0;
            percent = Math.round(percent * 100.0) / 100.0;

            stats[i][0] = total;
            stats[i][1] = avg;
            stats[i][2] = percent;
        }
        return stats;
    }

    
    public static String[] calculateGrade(double[][] stats) {

        int n = stats.length;
        String[] grade = new String[n];

        for (int i = 0; i < n; i++) {

            double p = stats[i][2];

            if (p >= 80) grade[i] = "A";
            else if (p >= 70) grade[i] = "B";
            else if (p >= 60) grade[i] = "C";
            else if (p >= 50) grade[i] = "D";
            else if (p >= 40) grade[i] = "E";
            else grade[i] = "R";
        }
        return grade;
    }

    
    public static void display(int[][] marks, double[][] stats, String[] grade) {

        System.out.println("\n-------------------------------------------------------------");
        System.out.println("Stu  Phy  Chem  Math  Total  Avg   %     Grade");
        System.out.println("-------------------------------------------------------------");

        for (int i = 0; i < marks.length; i++) {

            System.out.printf("%-4d %-4d %-5d %-5d %-6.0f %-5.2f %-6.2f %-5s\n",
                    (i + 1),
                    marks[i][0],
                    marks[i][1],
                    marks[i][2],
                    stats[i][0],
                    stats[i][1],
                    stats[i][2],
                    grade[i]);
        }
    }

   
    public static void main(String[] args) {

        int students = 5;

        int[][] marks = generateMarks(students);
        double[][] stats = calculateStats(marks);
        String[] grade = calculateGrade(stats);

        display(marks, stats, grade);
    }
}