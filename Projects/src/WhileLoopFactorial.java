class WhileLoopFactorial{
    public static void main(String args[])
    {
        int x = 1, factorial = 1;

        // Exit when x becomes greater than 10
        while (x <= 10) {
            // multiplying by x
            factorial = factorial * x;

            // Increment the value of x for
            // next iteration
            x++;
        }
        System.out.println("Factorial of 10: " + factorial);
    }
}

/*
What is the Output?
Factorial of 10: 3628800
What are the advantages and disadvantages of using a while loop?
The advantage of using a while loop is that the code will always run whenever the condition is true,
but the other problem is that if you don't have a condition then the code will always run.
 */