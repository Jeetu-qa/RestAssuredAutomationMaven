package Day73_DataProviders;

import framework.IO;
import Day72_Testng2.RetryLogic;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class DataProviders {

    @DataProvider(name = "getData_1DArray")

    public Object[] getData_OneDimensionalArray() {
        Object[] data = new Object[4];
        data[0] = true;
        data[1] = 'h';
        data[2] = "Hello";
        data[3] = 189.332;
        return data;
    }

    @DataProvider(name = "getData_2DArray")
    public Object[] getData_TwoDimensionalArray() {
        Object[][] data = new Object[4][2];
        //Referring the data that is present at first row and first column  with value as 500
        data[0][0] = 500;
        data[0][1] = 200;

        //Referring the data that is present at first row and first column  with value as Hello World
        data[1][0] = "Hello World";
        data[1][1] = -4555;


        Arrays.fill(data[2], "Sample Info");  //it means filling both the column of third row with value Sample Info
        Arrays.fill(data[3], 888.888); //it means filling both the column of fourth row with value 888.888
        return data;
    }

    @Test(description = "Running the test case with multiple test data", dataProvider = "getData_1DArray")

    public void testWithMultipleData_1DArray(Object data) {
        IO.println("Testing with multiple test data :" + data);
    }

    @Test(description = "Running the test case with multiple test data ->2D array", dataProvider = "getData_2DArray")
    public void testWithMultipleData_2DArray(Object data1, Object data2) { //We will be passing 2 arguments as no of columns are 2
      IO.println("Test data is : " + data1+ " for first column");
        IO.println("Test data is : " + data2+ " for second column");
        IO.println("****************");
    }


    //Iterator concept across collection is best approach .

    @DataProvider(name ="getData_IteratorCollections",retryUsing = RetryDataProvider.class)
    public Iterator<String> getData_IteratorCollections() {
        List<String> name = new ArrayList<String>();
        name.add("A");
        name.add("B");
        name.add("C");
        name.add("D");
        throw new RuntimeException("Error in generating the data");
        //return name.iterator();

    }
    @Test(description = "Running the multiple set of data ->iterator collections", dataProvider = "getData_IteratorCollections")
    public void testWithMultipleData_IteratorCollections(String name) {
        IO.println("The test data from iterator is :" + name);
    }
}