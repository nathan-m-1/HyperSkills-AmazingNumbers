package numbers.controller;

import numbers.model.GameResult;

import java.util.ArrayList;
import java.util.List;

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

    public List<String> trueProperties(){
        List<String> properties = new ArrayList<>();
        if(isBuzz) {properties.add("buzz");}
        if(isDuck) {properties.add("duck");}
        if(isPalindromic) {properties.add("palindromic");}
        if(isGapful) {properties.add("gapful");}
        if(isEven) {properties.add("even");}
        if(isOdd) {properties.add("odd");}
        return properties;
    }
}
