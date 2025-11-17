package com.classplusapp.mobile.chat.pages.login;

import java.time.Duration;
import java.util.Random;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.touch.offset.PointOption;

public class BaseMobileAutomationPage {

	protected AppiumDriver<WebElement> driver = null;

	protected VisualComparisionPage visualComparisionPage = null;

	public static final Logger logger = Logger.getLogger(BaseMobileAutomationPage.class);

	public BaseMobileAutomationPage(AppiumDriver<WebElement> driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
	}
	
	public void verticalScroll() throws InterruptedException {
		logger.info("Starting of verticalScroll Method");			
		
		Thread.sleep(3000);
		Dimension size = driver.manage().window().getSize();
		int startX = size.width / 2;
		int endX = startX;
		int startY = (int) (size.height * 0.7);
		int endY = (int) (size.height * 0.2);
		TouchAction t = new TouchAction(driver);
		t.press(PointOption.point(startX, startY)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(2000)))
				.moveTo(PointOption.point(endX,endY)).release().perform();
		logger.info("Ending of verticalScroll Method");
	}
	
	
	public void verticalScrollDown() throws InterruptedException {
		logger.info("Starting of verticalScrollDown Method");			
					
		Thread.sleep(3000);
		Dimension size = driver.manage().window().getSize();
		int startX = size.width / 2;
		int endX = startX;
		int startY = (int) (size.height * 0.7);
		int endY = (int) (size.height * 0.2);
		TouchAction t = new TouchAction(driver);
		t.press(PointOption.point(startX, startY)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(2000)))
				.moveTo(PointOption.point(endX,-endY)).release().perform();
		
		logger.info("Ending of verticalScrollDown Method");
	}
	
	protected void fluentWait(WebElement element) {
		logger.info("Starting of fluentWait method");

		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(50L))
				.pollingEvery(Duration.ofSeconds(5L)).ignoring(NoSuchElementException.class)
				.ignoring(StaleElementReferenceException.class);
		wait.until(ExpectedConditions.visibilityOf(element));
		JavascriptExecutor jsExec = (JavascriptExecutor) driver;
		jsExec.executeScript("arguments[0].click();", element);

		logger.info("Ending of fluentWait method");
	}

	public String getUniqueMail(String value) {

		logger.info("Starting of getUniqueMail method");
		logger.info("Ending of getUniqueMail method");

		Random rand = new Random();
		// Generate random integers in range 0 to 99
		int rand_int1 = rand.nextInt(100);
		return value + rand_int1 + "@gmail.com";
	}

	public String getUniqueNumber(String value) {

		logger.info("Starting of getUniqueNumber method");
		logger.info("Ending of getUniqueNumber method");

		Random rand = new Random();
		// Generate random integers in range 0 to 9
		int rand_int1 = rand.nextInt(10);

		return value + rand_int1;
	}
	
	public WebElement getElementIfVisible(WebDriver driver, WebElement element) {
		try {
			element = (new WebDriverWait(driver, 30).until(ExpectedConditions.visibilityOf(element)));

		} catch (StaleElementReferenceException se) {
			try {
				element = new WebDriverWait(driver, 20)
						.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(element)));
			} catch (Exception e) {
				logger.error("Element unavailable\n" + se.getMessage());
			}
		} catch (Exception e) {
			logger.error("Element unavailable\n" + e.getMessage());
		}
		return element;
	}
	
	public WebElement getElementIfClickable(WebDriver driver, WebElement element) {
		try {
			element = (new WebDriverWait(driver, 20).until(ExpectedConditions.elementToBeClickable(element)));
		} catch (StaleElementReferenceException se) {
			try {
				element = new WebDriverWait(driver, 20)
						.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element)));
			} catch (Exception e) {
				logger.error("Element unavailable to click\n" + se.getMessage());
			}
		} catch (Exception e) {
			logger.error("Element unavailable to click\n" + e.getMessage());
		}
		return element;
	}
	
	public void clickOnWebElement(WebElement webelement) {
		logger.info("Starting of clickOnWebElement method");

		JavascriptExecutor jsExec = (JavascriptExecutor) driver;
		jsExec.executeScript("arguments[0].click();", webelement);

		logger.info("Ending of clickOnWebElement method");
	}
	
	// LongPressAction Method
	protected void getLongPressAction(By longPressElement) {

		WebElement holdElement = driver.findElement(longPressElement);

		AndroidTouchAction t = new AndroidTouchAction(driver);
		t.longPress(LongPressOptions.longPressOptions().withElement(ElementOption.element(holdElement))
				.withDuration(Duration.ofMillis(3000))).release().perform();
	}

	public Integer getCountText(WebElement lblCount) {
		logger.info("Starting of getCountText method");
		logger.info("Ending of getCountText method");
		String participantsCount = lblCount.getText();
		String returnCount="";
		System.out.println("Participants count is   " + participantsCount);
		String str[] = participantsCount.split("\\D");
		for(String s:str)
			if(s!="")
				returnCount=s;
		int countValue=0;
		if(!returnCount.equals(""))
		countValue=Integer.parseInt(returnCount);
		System.out.println("Count" + countValue);
		return countValue;
	}

}
