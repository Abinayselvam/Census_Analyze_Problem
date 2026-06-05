package analyzer;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import dao.CSVStateCensus;
import exception.CensusAnalyserException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class StateCensusAnalyser {

    // UC1

    public int loadCensusData(String csvFilePath)
            throws CensusAnalyserException {

        return loadCSVData(
                CSVStateCensus.class,
                csvFilePath
        );
    }

    // Generic Method for UC1 & UC2

    public <E> int loadCSVData(
            Class<E> csvClass,
            String csvFilePath)
            throws CensusAnalyserException {

        try {

            if (!csvFilePath.endsWith(".csv")) {

                throw new CensusAnalyserException(
                        "Invalid File Type",
                        CensusAnalyserException.ExceptionType.INVALID_FILE_TYPE
                );
            }

            List<String> lines =
                    Files.readAllLines(
                            Paths.get(csvFilePath)
                    );

            String header =
                    lines.get(0);

            // Delimiter Validation

            if (header.contains(";")) {

                throw new CensusAnalyserException(
                        "Incorrect Delimiter",
                        CensusAnalyserException.ExceptionType.INCORRECT_DELIMITER
                );
            }

            // Header Validation for Census File

            if (csvClass == CSVStateCensus.class) {

                String expectedHeader =
                        "State,Population,AreaInSqKm,DensityPerSqKm";

                if (!header.equals(expectedHeader)) {

                    throw new CensusAnalyserException(
                            "Incorrect Header",
                            CensusAnalyserException.ExceptionType.INCORRECT_HEADER
                    );
                }
            }

            // Header Validation for State Code File

            if (csvClass.getSimpleName().equals("CSVStateCode")) {

                String expectedHeader =
                        "SrNo,State Name,TIN,StateCode";

                if (!header.equals(expectedHeader)) {

                    throw new CensusAnalyserException(
                            "Incorrect Header",
                            CensusAnalyserException.ExceptionType.INCORRECT_HEADER
                    );
                }
            }

            Reader reader =
                    Files.newBufferedReader(
                            Paths.get(csvFilePath)
                    );

            CsvToBean<E> csvToBean =
                    new CsvToBeanBuilder<E>(reader)
                            .withType(csvClass)
                            .withIgnoreLeadingWhiteSpace(true)
                            .build();

            List<E> records =
                    csvToBean.parse();

            return records.size();

        }

        catch (java.nio.file.NoSuchFileException e) {

            throw new CensusAnalyserException(
                    "File Not Found",
                    CensusAnalyserException.ExceptionType.NO_SUCH_FILE
            );
        }

        catch (CensusAnalyserException e) {

            throw e;
        }

        catch (Exception e) {

            throw new CensusAnalyserException(
                    e.getMessage(),
                    CensusAnalyserException.ExceptionType.CENSUS_FILE_PROBLEM
            );
        }
    }
}