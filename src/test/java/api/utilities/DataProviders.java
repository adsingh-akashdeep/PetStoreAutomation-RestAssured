package api.utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {
    @DataProvider(name = "Data")
    public String[][] getAllData() throws IOException {
        // Path to your Excel file
        String path = System.getProperty("user.dir") + "//testData//Userdata.xlsx";
        XLUtility xl = new XLUtility(path);

        int totalRows = xl.getRowCount("Userdata");
        int totalCols = xl.getCellCount("Userdata", 1);

        String[][] apiData = new String[totalRows][totalCols];

        // i=1 because row 0 is usually the header
        for (int i = 1; i <= totalRows; i++) {
            for (int j = 0; j < totalCols; j++) {
                apiData[i - 1][j] = xl.getCellData("Userdata", i, j);
            }
        }
        return apiData;
    }
    @DataProvider(name="UserNames")
    public String[] getUserNames() throws IOException {
        String path = System.getProperty("user.dir") + "//testData//Userdata.xlsx";
        XLUtility xl = new XLUtility(path);

        int rowNum = xl.getRowCount("Userdata");
        String[] apiData = new String[rowNum];

        for(int i = 1; i<= rowNum; i++) {
            apiData[i-1] = xl.getCellData("Userdata", i, 1); // Assuming usernames are in column 1
        }
        return apiData;
    }
}
