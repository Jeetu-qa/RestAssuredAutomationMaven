package Day74_testngAttributes;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OtherAttributesOfOtherAnnotations {
    //Only For the Regression Group, Before method needs to be executed
    //@BeforeMethod(onlyForGroups = "Regression")
    @BeforeMethod(groups = {"Regression","Smoke"},onlyForGroups ="Regression")
    public void beforeMethod(){
        System.out.println("Before method case");
    }
    //Only for the Regression Group, After Method needs to be executed
   // @AfterMethod(onlyForGroups = "Regression")
    @AfterMethod(groups = {"Regression","Smoke"},onlyForGroups ="Regression")
    public void afterMethod(){
        System.out.println("After method case");
    }

    @Test(description ="Sample test Case one", groups ="Regression")
    public void sampleTestCaseOne(){
        System.out.println("Sample test Case one");
    }

    @Test(description ="Sample test Case two", groups ="Smoke")
    public void sampleTestCaseTwo(){
        System.out.println("Sample test Case Two");
    }

    @Test(description ="Sample test Case Three", groups ="Regression")
    public void sampleTestCaseThree(){
        System.out.println("Sample test Case Three");
    }

    @Test(description ="Sample test Case Four", groups ="Sanity")
    public void sampleTestCaseFour(){
        System.out.println("Sample test Case Four");
    }
}