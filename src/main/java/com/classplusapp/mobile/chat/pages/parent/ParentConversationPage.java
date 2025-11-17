package com.classplusapp.mobile.chat.pages.parent;

import static org.testng.Assert.expectThrows;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class ParentConversationPage extends ChatsPage {

	@FindBy(xpath = "//android.widget.TextView[@text = 'Gunjand']")
	private WebElement lblSpecificUserProfile;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBack;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnOkay;
	
	
	
	@FindBys({
		@FindBy(id = "co.classplus.app.test:id/tv_option_2") })
private List<WebElement> lblDeleteMessage;

	By selectMsg = By.xpath("(//android.widget.RelativeLayout/android.widget.RelativeLayout/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.TextView)[last()]");

	private static final Logger logger = Logger.getLogger(ParentConversationPage.class.getName());

	public ParentConversationPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of ParentConversationPage method");

		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);

		logger.info("Starting of ParentConversationPage method");
	}

	public void clickOnSpecificTutorMessageCard() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		this.lblSpecificUserProfile.click();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}

	public void clickOnBtnBack() {
		logger.info("Starting of clickOnBackIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBack.click();

		logger.info("Ending of clickOnBackIcon method");
	}

	public void clickOnDeleteConversationParentEnd() {
		logger.info("Starting of clickOnDeleteConversationParentEnd method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnOkay.click();

		logger.info("Ending of clickOnDeleteConversationParentEnd method");
	}
	
	public void selectMessageToDelete() {
		logger.info("Starting of selectMessageToDelete method");

		this.getLongPressAction(selectMsg);
		
		logger.info("Ending of selectMessageToDelete method");

	}
	
	public void unSelectMessage() {
		logger.info("Starting of unSelectMessage method");

		this.driver.findElement(selectMsg).click();
		
		logger.info("Ending of unSelectMessage method");

	}
	
	public boolean getDeleteMessageTxt() {
		logger.info("Starting of getDeleteMessageTxt method");
		logger.info("Ending of getDeleteMessageTxt method");

		for (WebElement list : lblDeleteMessage) {
			if(list.getText().equals("Delete Message"))
				return true;
		}
		
		return false;
	}
}