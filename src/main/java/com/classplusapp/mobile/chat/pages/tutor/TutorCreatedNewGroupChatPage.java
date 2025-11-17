package com.classplusapp.mobile.chat.pages.tutor;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class TutorCreatedNewGroupChatPage extends ChatsPage {

	@FindBy(xpath = "//android.widget.LinearLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.LinearLayout[1]/android.widget.CheckBox")
	private WebElement lblSelectRecipientStudent;

	@FindBy(xpath = "//android.widget.LinearLayout[2]/androidx.recyclerview.widget.RecyclerView[2]/android.widget.LinearLayout[2]/android.widget.CheckBox")
	private WebElement lblSelectRecipientParent;
	
	@FindBy(xpath = "//android.widget.Button[@text = 'APPLY']")
	private WebElement btnApply;

	@FindBy(id = "co.classplus.app.test:id/et_search")
	private WebElement lblSearchStudent;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Rupa']")
	private WebElement chkAddParticipant;

	@FindBy(xpath = "//android.widget.TextView[@text = 'parent']")
	private WebElement chkAddParticipantParent;

	@FindBy(xpath = "//android.widget.TextView[@text = 'sciencegrp']")
	private WebElement lblNewGroupChatName;

	@FindBy(id = "co.classplus.app.test:id/tv_option_1")
	private WebElement lblTurnOffOrOnReplies;

	@FindBy(xpath = "//android.widget.ImageButton[@content-desc = 'Navigate up']")
	private WebElement btnBackIconInGroup;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Home']")
	private WebElement lblHomeTab;
	
	@FindBy(xpath = "//android.widget.TextView[@text = 'QUICK ACTIONS']")
	private WebElement lblQuickActions;
	
	@FindBy(xpath = "//android.widget.LinearLayout[4]//android.widget.TextView")
	private WebElement lblCreateGroupChat;

	public String lblAssertChat;

	private static final Logger logger = Logger.getLogger(TutorCreatedNewGroupChatPage.class.getName());

	public TutorCreatedNewGroupChatPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of NewGroupChatPage method");
		
		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
		
		logger.info("Starting of NewGroupChatPage method");
	}

	public void chkSelectRecipientStudent() {
		logger.info("Starting of chkSelectRecipientStudent method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSelectRecipientStudent.click();

		logger.info("Ending of chkSelectRecipientStudent method");
	}
	
	public void chkSelectRecipientParent() {
		logger.info("Starting of chkSelectRecipientParent method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSelectRecipientParent.click();

		logger.info("Ending of chkSelectRecipientParent method");
	}

	public void clickOnSearchParticipant(String studentName) {
		logger.info("Starting of clickOnSearchParticipant method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchStudent.sendKeys(studentName);

		logger.info("Ending of clickOnSearchParticipant method");
	}

	public void clickOnStudentParticipant() {
		logger.info("Starting of clickOnStudentParticipant method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.getElementIfVisible(driver, chkAddParticipant);
		this.chkAddParticipant.click();

		logger.info("Ending of clickOnStudentParticipant method");
	}

	public void clickOnParentParticipant() {
		logger.info("Starting of clickOnParentParticipant method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.getElementIfVisible(driver, chkAddParticipantParent);
		this.chkAddParticipantParent.click();

		logger.info("Ending of clickOnParentParticipant method");
	}

	public void clickOnAddParticipantParentCheckBox(String studentName) {
		logger.info("Starting of clickOnAddParticipantParentCheckBox method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchStudent.sendKeys(studentName);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.chkAddParticipantParent.click();

		logger.info("Ending of clickOnAddParticipantParentCheckBox method");
	}

	public void clickOnNewGroupChatCreatedByTutor() {
		logger.info("Starting of clickOnNewGroupChatCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblNewGroupChatName.click();

		logger.info("Ending of clickOnNewGroupChatCreatedByTutor method");
	}

	public void clickOnBtnBackInGroupInfo() {
		logger.info("Starting of clickOnBtnBackInGroupInfo method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIconInGroup.click();

		logger.info("Ending of clickOnBtnBackInGroupInfo method");
	}

	public void clickOnIndividualTurnOffOnReplies() {
		logger.info("Starting of clickOnIndividualTurnOffOnReplies method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblTurnOffOrOnReplies.click();

		logger.info("Starting of clickOnIndividualTurnOffOnReplies method");
	}
	
	public void clickOnHomeTab() {
		logger.info("Starting of clickOnHomeTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblHomeTab.click();

		logger.info("Ending of clickOnHomeTab method");
	}

	public String getQuickActionsTxt() {
		logger.info("Starting of getQuickActionsTxt method");
		logger.info("Starting of getQuickActionsTxt method");
		
		return lblQuickActions.getText();
	}
	

	public void clickOnCreateGroupChatTxt() {
		logger.info("Starting of clickOnCreateGroupChatTxt method");
		
		this.lblCreateGroupChat.click();
		
		logger.info("Starting of clickOnCreateGroupChatTxt method");
		
	}
	
	public String getCreateGroupChatTxt() {
		logger.info("Starting of getCreateGroupChatTxt method");
		logger.info("Starting of getCreateGroupChatTxt method");
		
		return lblCreateGroupChat.getText();
	}
	
	
	public void scrollToTheLabelNewGroupChat() {
		logger.info("Starting of scrollToTheLabelNewGroupChat method");

		Dimension size = driver.manage().window().getSize();
		int startX = (int) (size.width * 0.9);
		int endX = (int) (size.width * 0.2);
		int startY = size.height / 2;
		int endY = startY;
		for (int i = 0; i < 3; i++) {
			TouchAction t = new TouchAction(driver);
			t.press(PointOption.point(startX, startY)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
					.moveTo(PointOption.point(endX, endY)).release().perform();
		}

		
		logger.info("Ending of scrollToTheLabelNewGroupChat method");
	}

}
