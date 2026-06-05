import analyzer.StateCensusAnalyser;
import exception.CensusAnalyserException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StateCensusAnalyserTest {

    //TC1:Happy Test case
    @Test
    void givenStateCensusCSV_WhenCorrect_ShouldReturnRecordCount()

        throws CensusAnalyserException
        {
            StateCensusAnalyser analyser= new StateCensusAnalyser();
            int count = analyser.loadCensusData("C:\\Users\\Abinaya S\\OneDrive\\Desktop\\JAVA\\Census_Analyze_Problem\\Day29\\src\\main\\resources\\IndianStateCensusData.csv");
            assertEquals(29,count);
        }
        //TC2:No file exception
    @Test
    void givenWrongFile_ShouldThrowException()

    {
        StateCensusAnalyser analyser=new StateCensusAnalyser();

            CensusAnalyserException exception= assertThrows(CensusAnalyserException.class,()->analyser.loadCensusData("wrong.csv"));
            assertEquals(CensusAnalyserException.ExceptionType.NO_SUCH_FILE,exception.type);
    }
    //TC3:Wrong Type Exception
    @Test
    void givenWrongType_ShouldThrowException()
    {
        StateCensusAnalyser analyser=new StateCensusAnalyser();
        CensusAnalyserException exception= assertThrows(CensusAnalyserException.class,()->analyser.loadCensusData("IndiaStateCensusData.txt"));
        assertEquals(CensusAnalyserException.ExceptionType.INVALID_FILE_TYPE,exception.type);
    }
}
