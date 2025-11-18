public class AverageMarksForEach {
    public static void main(String[] args) {
        int[][] marks = {
            {85, 90, 78},
            {72, 88, 95},
            {91, 84, 89}
        };

        int totalMarks = 0;
        int count = 0;

        for (int[] student : marks) {
            for (int mark : student) {
                totalMarks += mark;
                count++;
            }
        }

        double average = (double) totalMarks / count;
        System.out.println("Average Marks: " + average);
    }
}
