package testPackage;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SampleTest {
    @Parameters("URL")
    @Test //-->Represent the test case in TESTNG

    public void sampleTestMethod(String appURL){
        System.out.println("Hello World");
        System.out.println("URL:"+appURL);

    }
    @Test
    public void sampleTestMethod2(){
        System.out.println("SampleTest sampleTestMethod2");
    }
}