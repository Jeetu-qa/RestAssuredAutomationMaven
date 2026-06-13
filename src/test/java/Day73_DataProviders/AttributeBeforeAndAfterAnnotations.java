package Day73_DataProviders;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AttributeBeforeAndAfterAnnotations {

    //firstTimeOnly works when the invocationCount of a particular test case is greater than 1 and we do not want to trigger
//the Before method for each and every iteration of the invocation count
    @BeforeMethod(firstTimeOnly = true)
    public void beforeMethod(){
        System.out.println("Before method for each and every test cases");
    }

    //lastTimeOnly = true-->runs only for the last test cases
    //It will not be executed for the remaining set of test cases
    @AfterMethod(lastTimeOnly = true)
    public void afterMethod(){
        System.out.println("After method for each and every test cases");
    }
    @Test(description ="First test case",invocationCount = 10)
    public void firstTest(){
        System.out.println("First test case");
    }

    @Test(description ="Second test case")
    public void secondTest(){
        System.out.println("Second test case");
    }

    @Test(description ="Third test case")
    public void thirdTest(){
        System.out.println("Third test case");
    }

    @Test(description ="Fourth test case")
    public void fourthTest(){
        System.out.println("Fourth test case");
    }
}