package com.classplusapp.mobile.chat.pages.login;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;

public class ChatLoginRelaseBuildPage extends ChatsPage {

	@FindBy(xpath = "//android.widget.Button[@text = 'NONE OF THE ABOVE']")
	private WebElement btnnNoneOfTheAbove;
	
	@FindBy(id = "co.classplus.learn:id/tv_enter_number_email")
	private WebElement lblEnterNumberEmail;
	
	@FindBy(id = "co.classplus.learn:id/tv_enter_number_email")
	private WebElement lblPhoneNumber;
	
	@FindBy(id = "co.classplus.learn:id/iv_build_info")
	private WebElement imgInformationIcon;

	@FindBy(xpath = "//android.widget.TextView[@txt = '1 - clp | STAGING']")
	private WebElement lblClpStaging;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Login or Signup']")
	private WebElement lblLoginOrSignUp;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Verify your mobile number']")
	private WebElement lblVerifyNumber;

	@FindBy(id = "co.classplus.learn:id/tvDescription")
	private WebElement lblPopUpDescription;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Classplus']")
	private WebElement lblHomeTitle;

	@FindBy(id = "co.classplus.learn:id/et_mobile")
	private WebElement txtMobileNumber;

	@FindBy(xpath = "//android.widget.EditText[@text = 'Mobile Number']")
	private WebElement txtEnterMobileNumberField;

	@FindBy(id = "co.classplus.learn:id/text_view")
	private WebElement btnProceedSecurelyButton;

	@FindBy(id = "co.classplus.learn:id/et_enter_otp")
	private WebElement txtOTPField;

	@FindBy(id = "co.classplus.learn:id/btnRoot")
	private WebElement btnVerifyOTP;

	@FindBy(id = "co.classplus.learn:id/bt_change_env")
	private WebElement btnChangeEnvironment;

	@FindBy(xpath = "//android.widget.RadioButton[@text = 'PREPROD']")
	private WebElement rdoPreprod;

	@FindBy(xpath = "//android.widget.RadioButton[6][@text = 'https://apip-gcp.classplusapp.com/']")
	private WebElement rdoBaseURL;

	@FindBy(xpath = "//android.widget.RadioButton[1][@text = 'https://apip-gcp.classplusapp.com/']")
	private WebElement rdoCAMSURL;

	@FindBy(xpath = "//android.widget.RadioButton[@text = 'https://chat-api-gcp.preprod.classplus.co']")
	private WebElement rdoChatURL;

	@FindBy(xpath = "//android.widget.RadioButton[@text = 'https://chat-socket-gcp-preprod.classplusapp.com']")
	private WebElement rdoChatSocketURL;

	@FindBy(xpath = "//android.widget.RadioButton[@text = 'https://staging-livesocket.teach-r.com']")
	private WebElement rdoAMSChatSocketURL;

	@FindBy(id = "co.classplus.learn:id/bt_save")
	private WebElement btnSave;

	public WebElement scrollToElement = null;

	public ChatLoginRelaseBuildPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of ChatLoginPage method");

		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);

		logger.info("Ending of ChatLoginPage method");
	}

	private static final Logger logger = Logger.getLogger(ChatLoginRelaseBuildPage.class.getName());

	public void clickOnImgInfo() {
		logger.info("Starting of clickOnImgInfo method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgInformationIcon.click();

		logger.info("Ending of clickOnImgInfo method");
	}
		
	public void clickOnChangeEnvironmentButton() {
		logger.info("Starting of clickOnChangeEnvironment method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnChangeEnvironment.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.rdoPreprod.click();

		try {
			this.verticalScroll();
		} catch (InterruptedException e1) {
			e1.printStackTrace();
		}

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.rdoBaseURL.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.rdoCAMSURL.click();

		try {
			this.verticalScroll();
		} catch (InterruptedException e1) {
			e1.printStackTrace();
		}

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.rdoChatURL.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.rdoChatSocketURL.click();

		try {
			this.verticalScroll();
		} catch (InterruptedException e1) {
			e1.printStackTrace();
		}
		
	//	driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	//	this.rdoAMSChatSocketURL.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnSave.click();

		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	public void clickOnNoneOfTheAbove() {
		logger.info("Starting of clickOnNoneOfTheAbove method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);		
		this.btnnNoneOfTheAbove.click();

		logger.info("Ending of clickOnNoneOfTheAbove method");

	}

	public void setMobileNumber(String mobilenumber) {
		logger.info("Starting of setMobileNumber method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.txtMobileNumber.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.getElementIfVisible(driver, txtEnterMobileNumberField);
		this.txtEnterMobileNumberField.sendKeys(mobilenumber);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnProceedSecurelyButton.click();

		logger.info("Ending of setMobileNumber method");
	}

	public void setOTP(String otp) {
		logger.info("Starting of setOTP method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.txtOTPField.sendKeys(otp);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnVerifyOTP.click();

		logger.info("Ending of setOTP method");
	}

	public String getLblClpStagingText() {
		logger.info("Starting of getLblClpStaging method");
		logger.info("Ending of getLblClpStaging method");

		return lblClpStaging.getText();
	}

	public String getLblLoginOrSignUpText() {
		logger.info("Starting of getLblLoginOrSignUp method");
		logger.info("Ending of getLblLoginOrSignUp method");

		return lblLoginOrSignUp.getText();
	}

	public String getLblVerifyNumberText() {
		logger.info("Starting of getLblVerifyNumber method");
		logger.info("Ending of getLblVerifyNumber method");

		return lblVerifyNumber.getText();
	}

	public String getLblPopUpDescriptionText() {
		logger.info("Starting of getLblPopUpDescription method");
		logger.info("Ending of getLblPopUpDescription method");

		return lblPopUpDescription.getText();
	}

	public String getLblHomeTitleText() {
		logger.info("Starting of getLblHomeTitle method");
		logger.info("Ending of getLblHomeTitle method");

		return lblHomeTitle.getText();
	}

	public void loginToClassplusUsingMobileNumber(String strMobileNumber, String strOTP) {
		logger.info("Starting of LoginToClassplusUsingMobileNumber method");

		this.clickOnImgInfo();
		this.clickOnChangeEnvironmentButton();
		loginUsingMobileNumber(strMobileNumber);
		this.setOTP(strOTP);

	/*	try {
		/*	driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.clickOnNoneOfTheAbove();
			
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.clickOnImgInfo();

			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.clickOnChangeEnvironmentButton();
			
			/*driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.clickOnNoneOfTheAbove();*/

		/*	driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.setMobileNumber(strMobileNumber);
			loginUsingMobileNumber(strMobileNumber);

			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.setOTP(strOTP);
			
		}catch(Exception e) {
			/*	driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.clickOnNoneOfTheAbove();
			
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.clickOnImgInfo();

			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.clickOnChangeEnvironmentButton();
			
		/*	driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.clickOnNoneOfTheAbove();

			//driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			//this.setMobileNumber(strMobileNumber);
			loginUsingMobileNumber(strMobileNumber);

			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.setOTP(strOTP);
		}
		*/
		logger.info("Ending of LoginToClassplusUsingMobileNumber method");
	}
	
	public void loginUsingMobileNumber(String strMobileNumber) {
		logger.info("Starting of loginUsingMobileNumber method");
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		System.out.println(lblEnterNumberEmail.getText());
			if(lblEnterNumberEmail.getText().equalsIgnoreCase("Please enter your mobile number or continue with email")) {
				driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
				this.setMobileNumber(strMobileNumber);
			}
		else{
			this.lblPhoneNumber.click();
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			/*lblEnterNumberEmail.getLocation();
			lblEnterNumberEmail.getLocation().getX();
			lblEnterNumberEmail.getLocation().getY();
			//this.clickOnNoneOfTheAbove();*/
			this.setMobileNumber(strMobileNumber);
	
		}
		
	
	
		logger.info("Ending of loginUsingMobileNumber method");
	}
	
	
}
;