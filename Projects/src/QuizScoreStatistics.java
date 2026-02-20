import java.util.Scanner;

public class QuizScoreStatistics {
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)) {
            int highest = 0;
            int lowest = 10;
            int count = 0;


            int sum_total = 0;
            System.out.println("Introduce your note between 0-10");
            while (sum_total <99){

                int note = sc.nextInt();
                if(note >= 0 && note <=10){
                    count += 1;
                    sum_total += note;
                    if (highest < note) {
                        highest = note;
                    } else if (note < lowest) {
                        lowest = note;
                    }
                }else{
                    System.out.println("Not Valid Note!");
                }

            }
            float average = (float) sum_total / count;
            System.out.println("Your exams were:" + count);
            System.out.println("Your Highest Score: " + highest);
            System.out.println("Your Lowest Score: " + lowest);
            System.out.println("Your average notes:" + average);

        }
    }
}
