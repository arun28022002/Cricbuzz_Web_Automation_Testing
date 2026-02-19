package com.automation.FinalProject.PageClass;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;
import java.time.Duration;

public class CricbuzzPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public CricbuzzPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        js = (JavascriptExecutor) driver; 
    }

    // ================= LIVE SCORES =================

    @FindBy(linkText = "Live Scores")
    WebElement liveScores;

    @FindBy(xpath = "//a[contains(text(),'Current & Future Series')]")
    WebElement currentFutureSeries;

    @FindBy(xpath = "//input[@placeholder='Search Series...']")
    WebElement searchBox;

    @FindBy(xpath = "(//div[text()='Indian Premier League 2026'])[1]")
    WebElement ipl2026;

    @FindBy(linkText = "Squads")
    WebElement squadsTab;

    // ================= RANKINGS =================

    @FindBy(linkText = "Rankings")
    WebElement rankings;

    @FindBy(linkText = "ICC Rankings - Men")
    WebElement iccMen;

    @FindBy(linkText = "Bowling")
    WebElement bowling;

    @FindBy(linkText = "ODI")
    WebElement odi;

    @FindBy(linkText = "All Rounder")
    WebElement allRounder;

    @FindBy(linkText = "T20")
    WebElement t20;

    @FindBy(linkText = "Teams")
    WebElement teams;

    // ================= ACTION METHODS =================

    public void openIPL2026Squads() {

        wait.until(ExpectedConditions.elementToBeClickable(liveScores)).click();
        wait.until(ExpectedConditions.elementToBeClickable(currentFutureSeries)).click();

        wait.until(ExpectedConditions.visibilityOf(searchBox))
                .sendKeys("Indian Premier League 2026");

        wait.until(ExpectedConditions.elementToBeClickable(ipl2026));
        js.executeScript("arguments[0].click();", ipl2026);

        wait.until(ExpectedConditions.elementToBeClickable(squadsTab));
        js.executeScript("arguments[0].click();", squadsTab);
        
        takeScreenshot("IPL2026_CSK_Squads"); 
    }
    
    public void takeScreenshot(String fileName) {

        try {
            // Scroll a little for better capture
            js.executeScript("window.scrollTo(0, 300)");

            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            String path = "C:\\Users\\Arunkumar\\eclipse-workspace\\FinalProject\\Screenshots" + fileName + ".png";

            File dest = new File(path);
            dest.getParentFile().mkdirs();   // create folder if not exists

            org.apache.commons.io.FileUtils.copyFile(src, dest);

            System.out.println("✅ Screenshot saved at: " + path);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    
}
