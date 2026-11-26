package numbers.model;

public class NumberPropertyChecker {

    public static boolean isEven(long number) {
        return number % 2 == 0;
    }

    public static boolean isOdd(long number) {
        return !isEven(number);
    }

    public static boolean isDivisibleBySeven(long number) {
        return number % 7 == 0;
    }

    public static boolean endsWithSeven(long number) {
        return number % 10 == 7;
    }

    public static boolean isDuck(long number){
        while(number > 0){
            if(number % 10 == 0){
                return true;
            }
            number /= 10;
        }
        return false;
    }

    public static boolean isPalindromic(long number){
        if(number != 0 && number % 10 == 0) {
            return false;
        }

        long divisor = 1;

        while(number / divisor >= 10){
            divisor *= 10;
        }

        while(number > 0){
            long first = number / divisor;
            long last = number % 10;

            if(first != last){
                return false;
            }

            number = (number % divisor) / 10;
            divisor /= 100;
        }

        return true;
    }

    public static boolean isGapful(long number){
        if(number < 100){
            return false;
        }
        long originalNumber = number;
        int lastDigit = (int) (number % 10);

        while(number >= 10){
            number /= 10;
        }

        int divisor = (int) number * 10 + lastDigit;

        return (originalNumber % divisor) == 0;
    }

    public static boolean isSpy(long number){

        long sum = 0;
        long multi = 1;
        int digit;
        while(number > 0){
            digit = (int) (number % 10);
            sum += digit;
            multi *= digit;
            number /= 10;
        }
        return sum == multi;
    }

    public static boolean isSunny(long number){
        return isSquare(number + 1);
    }

    public static boolean isSquare(long number){
        double sqrt = Math.sqrt(number);
        return sqrt % 1 == 0;
    }

    public static boolean isBuzz(long number){
        return isDivisibleBySeven(number) || endsWithSeven(number);
    }

    public static boolean isJumping(long number){

        if (number < 10) {
            return true;
        }

        int previous = (int) (number % 10);
        number /= 10;

        while(number > 0){
            int current = (int) (number % 10);
            number /= 10;
            if(Math.abs(previous - current) != 1) {
                return false;
            }
            previous = current;
        }

        return true;
    }

    public static boolean isHappy(long number){

        long originalNumber = number;
        long sum = 0;
        while(sum != 1){
            sum = 0;
            while(number > 0){
                int digit = (int) (number % 10);
                sum += digit * digit;
                number /= 10;
            }
            if(sum == originalNumber){
                return false;
            }
            number = sum;
        }
        return true;
    }
}
