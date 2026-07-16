package luisa.fizzbuzz;

public class FizzBuzz {

    public String convert(int number) {
        boolean fizz = isFizz(number);
        boolean buzz = isBuzz(number);

        if (fizz && buzz) {
            return "FizzBuzz";
        }
        if (fizz) {
            return "Fizz";
        }
        if (buzz) {
            return "Buzz";
        }
        return String.valueOf(number);
    }

    private boolean isFizz(int number) {
        return number % 3 == 0 || String.valueOf(number).contains("3");
    }

    private boolean isBuzz(int number) {
        return number % 5 == 0 || String.valueOf(number).contains("5");
    }
}