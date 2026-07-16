package luisa.fizzbuzz;

import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;

public class FizzBuzzTest {

    @Test
    public void returns_the_number_as_string_when_not_multiple_of_3_or_5() {
        FizzBuzz fizzBuzz = new FizzBuzz();
        assertThat(fizzBuzz.convert(1), is("1"));
    }

    @Test
    public void returns_fizz_when_number_is_multiple_of_3() {
        FizzBuzz fizzBuzz = new FizzBuzz();
        assertThat(fizzBuzz.convert(3), is("Fizz"));
    }
    @Test
    public void returns_buzz_when_number_is_multiple_of_5() {
    FizzBuzz fizzBuzz = new FizzBuzz();
    assertThat(fizzBuzz.convert(5), is("Buzz"));
    }
    @Test
    public void returns_fizzbuzz_when_number_is_multiple_of_3_and_5() {
    FizzBuzz fizzBuzz = new FizzBuzz();
    assertThat(fizzBuzz.convert(15), is("FizzBuzz"));
    }
    @Test
    public void returns_fizz_when_number_contains_digit_3() {
    FizzBuzz fizzBuzz = new FizzBuzz();
    assertThat(fizzBuzz.convert(13), is("Fizz"));
    }
    @Test
    public void returns_buzz_when_number_contains_digit_5() {
    FizzBuzz fizzBuzz = new FizzBuzz();
    assertThat(fizzBuzz.convert(52), is("Buzz"));
    }

    @Test
    public void returns_fizzbuzz_when_number_contains_digit_3_and_5() {
    FizzBuzz fizzBuzz = new FizzBuzz();
    assertThat(fizzBuzz.convert(53), is("FizzBuzz"));
    }

}