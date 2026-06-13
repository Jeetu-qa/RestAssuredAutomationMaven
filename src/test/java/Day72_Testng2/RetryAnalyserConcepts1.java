package Day72_Testng2;

import framework.IO;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.Test;

public class RetryAnalyserConcepts1 {


    int counter = 0;

    //Retrying/re-eun the failed test cases  for a certain number of iterations, before we actually fail the test case.
// retryAnalyser is the attribute used to mention which class is responsible for retrying the failed test cases
    //Below scenario , it will not re-run for failed case.
    //So we create a logic or class which implements iRetryAnalzer
//IRetryAnalyser is the interface present in TESTNG Library where we need to override the method present inside the interface
    @Test(description = "Understanding the Retry Concept", retryAnalyzer = RetryLogic.class)
    public void rerunFailedTestCases() {
        IO.println("Re run the failed test cases");
        if (counter != 1) {
            counter++;
            throw new RuntimeException("Failing the test cases/scenarios");
        }
    }

}