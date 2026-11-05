package numbers.console;

public record Params(Long number, Integer range, Properties property) {

    public boolean isOnlyOneNumber(){
        return number != null && range == null && property == null;
    }

    public boolean isForRangeNumbers(){
        return number != null && range != null && property == null;
    }

    public boolean isForRangeAndProperty(){
        return number != null && range != null && property != null;
    }
}
