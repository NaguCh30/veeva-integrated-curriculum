package tests;

import org.testng.annotations.*;

public class AnnotationsPractice {

    @Test(priority = 1)
    public void method1() {
        System.out.println("Executing Test Method 1");
    }

    @Test(priority = 2)
    public void method2() {
        System.out.println("Executing Test Method 2");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Executing Before Method: 'beforeMethod()'");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("Executing After Method: 'afterMethod()");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("Executing Before Test: 'beforeTest()'");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("Executing After Test: 'afterTest()'");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("Executing Before Class: 'beforeClass()'");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("Executing After Class: 'afterClass()'");
    }

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Executing Before Suite: 'beforeSuite()'");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("Executing After Suite: 'afterSuite()'");
    }
}
