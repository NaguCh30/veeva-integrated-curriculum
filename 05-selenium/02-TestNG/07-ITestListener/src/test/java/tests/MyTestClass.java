package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(MyListener.class)
public class MyTestClass {

    @Test(priority = 1)
    public void passedTest() {
        System.out.println("Executing Test: 'passedTest()'");
        Assert.assertTrue(true);
    }

    @Test(priority = 2)
    public void failedTest() {
        System.out.println("Executing Test: 'failedTest()'");
        Assert.assertTrue(false, "Test Failed!");
    }

    @Test(dependsOnMethods = {"failedTest"})
    public void skippedTest() {
        System.out.println("This test will be skipped.");
    }
}
