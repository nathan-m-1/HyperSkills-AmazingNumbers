package numbers.model;

public record GameResult(
        boolean isBuzz,
        boolean isDuck,
        boolean isPalindromic,
        boolean isGapful,
        boolean isEven,
        boolean isOdd,
        boolean isSpy
) {
}
