package exception;

public class CensusAnalyserException extends Exception {
    public enum ExceptionType
    {
        NO_SUCH_FILE,
        INVALID_FILE_TYPE,
        INCORRECT_DELIMITER,
        INCORRECT_HEADER,
        CENSUS_FILE_PROBLEM
    }
    public ExceptionType type;
    public CensusAnalyserException(String message,ExceptionType type)
    {
        super(message);
        this.type=type;
    }
}
