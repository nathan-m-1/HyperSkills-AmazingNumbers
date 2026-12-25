//package numbers.owntest.model;
//
//import numbers.model.*;
//import numbers.model.exception.NotNaturalNumberException;
//
//public class AmazingNumbersGameTest {
//
//    private static int passed;
//    private static int failed;
//
//    void main(String[] args) {
//
//        System.out.printf("%n************ Running Test ***********%n");
//
//        AmazingNumbersGameTest test = new AmazingNumbersGameTest();
//        test.init();
//
//        runTest(test::shouldReturnTrueWhenNumberIsEven, "shouldReturnTrueWhenNumberIsEven");
//        runTest(test::shouldReturnFalseWhenNumberIsOdd, "shouldReturnFalseWhenNumberIsOdd");
//        runTest(test::shouldReturnTrueWhenNumberIsDivisibleBySeven, "shouldReturnTrueWhenNumberIsDivisibleBySeven");
//        runTest(test::shouldReturnFalseWhenNumberIsNotDivisibleBySeven, "shouldReturnFalseWhenNumberIsNotDivisibleBySeven");
//        runTest(test::shouldReturnTrueWhenNumberEndsWithSeven, "shouldReturnTrueWhenNumberEndsWithSeven");
//        runTest(test::shouldReturnFalseWhenNumberNotEndsWithSeven, "shouldReturnFalseWhenNumberNotEndsWithSeven");
//        runTest(test::shouldReturnExceptionWhenIsNotNaturalNumber, "shouldReturnExceptionWhenIsNotNaturalNumber");
//        runTest(test::shouldReturnTrueWhenIsDuckNumber, "shouldReturnTrueWhenIsDuckNumber");
//        runTest(test::shouldReturnFalseWhenIsNotDuckNumber, "shouldReturnFalseWhenIsNotDuckNumber");
//        runTest(test::shouldReturnTrueWhenIsPalindromic, "shouldReturnTrueWhenIsPalindromic");
//        runTest(test::shouldReturnFalseWhenIsNotPalindromic, "shouldReturnFalseWhenIsNotPalindromic");
//        runTest(test::shouldReturnTrueWhenIsGapful, "shouldReturnTrueWhenIsGapful");
//        runTest(test::shouldReturnFalseWhenIsNotGapful, "shouldReturnFalseWhenIsNotGapful");
//
//        System.out.println("Passed: " + passed);
//        System.out.println("Failed: " + failed);
//
//        System.out.println("********** End Running Test *********");
//    }
//
//    private void init() {
//        passed = 0;
//        failed = 0;
//    }
//
//    private static void runTest(Runnable test, String testName) {
//        try {
//            test.run();
//            passed++;
//        } catch(AssertionError | RuntimeException e) {
//            System.out.printf("%s FAILED: %s%n", testName, e.getMessage());
//            failed++;
//        }
//    }
//
//    private void shouldReturnTrueWhenNumberIsEven(){
//        boolean expected = true;
//        boolean isEven = NumberPropertyChecker.isEven(4);
//        if(expected != isEven){
//            throw new AssertionError(String.format("Expected %B, but got %B", expected, isEven));
//        }
//    }
//
//    private void shouldReturnFalseWhenNumberIsOdd(){
//        boolean expected = false;
//        boolean isEven = NumberPropertyChecker.isEven(5);
//        if(expected != isEven){
//            throw new AssertionError(String.format("Expected %B, but got %B", expected, isEven));
//        }
//    }
//
//    private void shouldReturnTrueWhenNumberIsDivisibleBySeven(){
//        boolean expected = true;
//        boolean isDivisibleBySeven = NumberPropertyChecker.isDivisibleBySeven(14);
//        if(expected != isDivisibleBySeven){
//            throw new AssertionError(String.format("Expected %B, but got %B", expected, isDivisibleBySeven));
//        }
//    }
//
//    private void shouldReturnFalseWhenNumberIsNotDivisibleBySeven(){
//        boolean expected = false;
//        boolean isDivisibleBySeven = NumberPropertyChecker.isDivisibleBySeven(20);
//        if(expected != isDivisibleBySeven){
//            throw new AssertionError(String.format("Expected %B, but got %B", expected, isDivisibleBySeven));
//        }
//    }
//
//    private void shouldReturnTrueWhenNumberEndsWithSeven(){
//        boolean expected = true;
//        boolean endsWithSeven = NumberPropertyChecker.endsWithSeven(47);
//        if(expected != endsWithSeven){
//            throw new AssertionError(String.format("Expected %B, but got %B", expected, endsWithSeven));
//        }
//    }
//
//    private void shouldReturnFalseWhenNumberNotEndsWithSeven(){
//        boolean expected = false;
//        boolean endsWithSeven = NumberPropertyChecker.endsWithSeven(50);
//        if(expected != endsWithSeven){
//            throw new AssertionError(String.format("Expected %B, but got %B", expected, endsWithSeven));
//        }
//    }
//
//    private void shouldReturnExceptionWhenIsNotNaturalNumber(){
//
//        boolean isDivisibleBySeven = false;
//        try {
//            isDivisibleBySeven = NumberPropertyChecker.isDivisibleBySeven(-10);
//            throw new AssertionError(String.format("Expected %s but got %B",
//                    NotNaturalNumberException.class.getSimpleName(),
//                    isDivisibleBySeven
//            ));
//        } catch(NotNaturalNumberException e) {
//            // Expected result
//        } catch (Exception e) {
//            throw new AssertionError(String.format("Expected %s, but got %s",
//                    NotNaturalNumberException.class.getSimpleName(),
//                    e.getClass().getSimpleName()
//            ));
//        }
//    }
//
//    private void shouldReturnTrueWhenIsDuckNumber(){
//        boolean expected = true;
//        boolean result = NumberPropertyChecker.isDuck(640860);
//        if(expected != result) {
//            throw new AssertionError(String.format("Expected [%B], but got [%B]", expected, result));
//        }
//    }
//
//    private void shouldReturnFalseWhenIsNotDuckNumber(){
//        boolean expected = false;
//        boolean result = NumberPropertyChecker.isDuck(936512);
//        if(expected != result){
//            throw new AssertionError(String.format("Expected [%B], but got [%B]", expected, result));
//        }
//    }
//
//    private void shouldReturnTrueWhenIsPalindromic(){
//        boolean expected = true;
//        boolean result = NumberPropertyChecker.isPalindromic(12321);
//        if(expected != result){
//            throw new AssertionError(String.format("Expected [%B], but got [%B]", expected, result));
//        }
//    }
//
//    private void shouldReturnFalseWhenIsNotPalindromic(){
//        boolean expected = false;
//        boolean result = NumberPropertyChecker.isPalindromic(12345);
//        if(expected != result){
//            throw new AssertionError(String.format("Expected [%B], but got [%B]", expected, result));
//        }
//    }
//
//    private void shouldReturnTrueWhenIsGapful(){
//        boolean expected = true;
//        boolean result = NumberPropertyChecker.isGapful(7881);
//        if(expected != result){
//            throw new AssertionError(String.format("Expected [%B], but got [%B]", expected, result));
//        }
//    }
//
//    private void shouldReturnFalseWhenIsNotGapful(){
//        boolean expected = false;
//        boolean result = NumberPropertyChecker.isGapful(78813);
//        if(expected != result){
//            throw new AssertionError(String.format("Expected [%B], but got [%B]", expected, result));
//        }
//    }
//}
