class Main1 {
    public static void main(String[] args) {

        int count = 0;
        int n = 1000;

        // for loop
        for (int i = 1; i <= n; i++) {
            if (i % 7 != 0) {
                count ++;
            }
        }

        System.out.println("Number of that are NOT multiples by 7 are: " + count);
    }
}

/*
What is the output?
Number of multiples by 7 are: 142
What is the output if you replace i % 7 == 0 with i % 7 != 0?
Number of that are NOT multiples by 7 are: 858

 */