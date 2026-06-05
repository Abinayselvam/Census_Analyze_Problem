package analyzer;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import dao.CSVStateCensus;
import exception.CensusAnalyserException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Iterator;
import java.util.List;

public class StateCensusAnalyser {
    public int loadCensusData(String csvFilePath)
        throws CensusAnalyserException

    {
        try {

            if (!csvFilePath.endsWith(".csv")) {

                throw new CensusAnalyserException(

                        "Invalid File Type",

                        CensusAnalyserException
                                .ExceptionType
                                .INVALID_FILE_TYPE
                );
            }

            FileReader reader =
                    new FileReader(csvFilePath);

            CsvToBean<CSVStateCensus> csvToBean =

                    new CsvToBeanBuilder<CSVStateCensus>(reader)
                            .withType(CSVStateCensus.class)
                            .build();

            List<CSVStateCensus> censusList =
                    csvToBean.parse();

            return censusList.size();
        }
        catch (FileNotFoundException e) {

            throw new CensusAnalyserException(

                    "File Not Found",

                    CensusAnalyserException
                            .ExceptionType
                            .NO_SUCH_FILE
            );
        }

    }
}
