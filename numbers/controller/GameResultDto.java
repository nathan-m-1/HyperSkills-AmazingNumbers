package numbers.controller;

import numbers.model.GameResult;

public record GameResultDto(
        boolean isBuzz,
        boolean isDuck,
        boolean isPalindromic,
        boolean isGapful,
        boolean isEven,
        boolean isOdd
) {

    public static GameResultDto fromDomain(GameResult result){
        return new GameResultDto(
                result.isBuzz(),
                result.isDuck(),
                result.isPalindromic(),
                result.isGapful(),
                result.isEven(),
                result.isOdd()
        );
    }
}
