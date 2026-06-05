import analyzer.StateCensusAnalyser;
import dao.CSVStateCensus;
import dao.CSVStateCode;
import exception.CensusAnalyserException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StateCensusAnalyserTest {

    //TC1.1:Happy Test case
    @Test
    void givenStateCensusCSV_WhenCorrect_ShouldReturnRecordCount()
            throws CensusAnalyserException {

        StateCensusAnalyser analyser =
                new StateCensusAnalyser();

        int count =
                analyser.loadCSVData(
                        CSVStateCensus.class,
                        "src/main/resources/IndianStateCensusData.csv"
                );

        assertEquals(29, count);
    }
        //TC1.2:No file exception
    @Test
    void givenWrongFile_ShouldThrowException()

    {
        StateCensusAnalyser analyser=new StateCensusAnalyser();

            CensusAnalyserException exception= assertThrows(CensusAnalyserException.class,()->analyser.loadCensusData("wrong.csv"));
            assertEquals(CensusAnalyserException.ExceptionType.NO_SUCH_FILE,exception.type);
    }
    //TC1.3:Wrong Type Exception
    @Test
    void givenWrongType_ShouldThrowException()
    {
        StateCensusAnalyser analyser=new StateCensusAnalyser();
        CensusAnalyserException exception= assertThrows(CensusAnalyserException.class,()->analyser.loadCensusData("IndiaStateCensusData.txt"));
        assertEquals(CensusAnalyserException.ExceptionType.INVALID_FILE_TYPE,exception.type);
    }

    //TC 2.1
    @Test
    void givenStateCodeCSV_WhenCorrect_ShouldReturnRecordCount()
            throws CensusAnalyserException {

        StateCensusAnalyser analyser =
                new StateCensusAnalyser();

        int count =
                analyser.loadCSVData(
                        CSVStateCode.class,
                        "src/main/resources/IndianStateCode.csv"
                );

        assertEquals(36, count);
    }

    //TC 2.2
    @Test
    void givenStateCodeCSV_WhenWrongFile_ShouldThrowException()
    {
        StateCensusAnalyser analyser=new StateCensusAnalyser();
        CensusAnalyserException exception= assertThrows(CensusAnalyserException.class,()->analyser.loadCensusData("wrongFile.csv"));
        assertEquals(CensusAnalyserException.ExceptionType.NO_SUCH_FILE,exception.type);

    }

    //TC2.3
    @Test
    void givenStateCodeCSV_WhenWrongType_ShouldThrowException()
    {
        StateCensusAnalyser analyser=new StateCensusAnalyser();
        CensusAnalyserException exception= assertThrows(CensusAnalyserException.class,()->analyser.loadCensusData("src/main/resources/IndianStateCode.txt"));
        assertEquals(CensusAnalyserException.ExceptionType.INVALID_FILE_TYPE,exception.type);

    }

    //TC2.4
    @Test
    void givenStateCodeCSV_WhenDelimiterIncorrect_ShouldThrowException()
    {
        StateCensusAnalyser analyser =
                new StateCensusAnalyser();

        CensusAnalyserException exception =

                assertThrows(

                        CensusAnalyserException.class,

                        () -> analyser.loadCSVData(

                                CSVStateCode.class,

                                "src/main/resources/IndianStateCodeWrongDelimiter.csv"
                        )
                );

        assertEquals(

                CensusAnalyserException
                        .ExceptionType
                        .INCORRECT_DELIMITER,

                exception.type
        );
    }

    //TC2.5
    @Test
    void givenStateCodeCSV_WhenHeaderIncorrect_ShouldThrowException()
    {
        StateCensusAnalyser analyser =
                new StateCensusAnalyser();

        CensusAnalyserException exception =

                assertThrows(

                        CensusAnalyserException.class,

                        () -> analyser.loadCSVData(

                                CSVStateCode.class,

                                "src/main/resources/IndianStateCodeWrongHeader.csv"
                        )
                );

        assertEquals(

                CensusAnalyserException
                        .ExceptionType
                        .INCORRECT_HEADER,

                exception.type
        );
    }
}
