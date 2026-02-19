package com.automation.FinalProject.TestClass;


import com.automation.FinalProject.BaseClass.BaseClass;
import com.automation.FinalProject.PageClass.CricbuzzPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CricbuzzTest extends BaseClass {

    CricbuzzPage page;

    @BeforeMethod
    public void start() {
        setup();
        page = new CricbuzzPage(driver);
    }

    @Test
    public void cricbuzzWorkflowTest() throws InterruptedException {

        page.openIPL2026Squads();
        Thread.sleep(7000);
        

        System.out.println("✅ Cricbuzz POM Test Completed Successfully");
    }

    @AfterMethod
    public void close() {
        tearDown(); 
    }
}
