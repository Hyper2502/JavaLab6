import java.util.Scanner;

public class Population {
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){
            int counter = 0;
            double mexico_pop = 128_000_000;
            double us_pop = 323_000_000;
            System.out.println("Please enter the porcentage of increase. Format = (0.02 = 2%)");
            double increase_mexico = sc.nextDouble();
            System.out.println("Please enter the porcentage of decrease. Format = (0.02 = 2%)");
            double decrease_us = sc.nextDouble();

            if(increase_mexico <= 0 && decrease_us <= 0){
                System.out.println("Mexico nor US will never increase/decrease");
                return;
            }
            while(mexico_pop <= us_pop){
                System.out.println("Year "+ counter);
                System.out.printf("Population of Mexico: %, .0f%n", mexico_pop);
                System.out.printf("Population of US: %, .0f%n", us_pop);

                mexico_pop = mexico_pop + (mexico_pop * increase_mexico);
                us_pop = us_pop - (us_pop * decrease_us);
                counter += 1;
            }
            System.out.println("Year "+ counter);
            System.out.printf("Population of Mexico: %, .0f%n", mexico_pop);
            System.out.printf("Population of US: %, .0f%n", us_pop);



        }
    }
}
