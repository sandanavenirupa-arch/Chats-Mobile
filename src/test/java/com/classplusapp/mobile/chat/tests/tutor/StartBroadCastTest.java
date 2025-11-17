package com.classplusapp.mobile.chat.tests.tutor;

import static com.classplusapp.mobile.chat.util.Constants.*;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.tutor.StartBroadCastPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Start a BroadCast Test at Tutor End")
@Feature("Start a BroadCast")
public class StartBroadCastTest extends BaseMobileAutomationTest {

	public static final Logger logger = Logger.getLogger(StartBroadCastTest.class.getName());
	private StartBroadCastPage startBroadCastPage = null;
	private ChatLoginPage tutorLoginPage = null;

	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1" })
	public void initStartBroadCastClass(String otp, String deviceName1, String udid1, String platformName1,
			String platformVersion1) throws Exception {
		logger.info("Starting of initStartBroadCastClass method in StartBroadCastTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		this.initMobileDriver(mobileConfigurationVO);

		this.tutorLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.tutorLoginPage.loginToClassplusUsingMobileNumber(TUTOR_MOBILE_NUMBER, otp);

		this.startBroadCastPage = new StartBroadCastPage(this.getMobileDriver(udid1));

		logger.info("Ending of initStartBroadCastClass method in StartBroadCastTest");
	}

	@Test(priority = 1, description = "Verify Start a BroadCast in More Options", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:SVerify Start a BroadCast in More Options")
	@Story("Verify Start a BroadCast in More Options")
	public void testStartBroadCast() {
		logger.info("Starting of testStartBroadCast method");

		try {
			Thread.sleep(5000);
			startBroadCastPage.clickOnCloseButton();
		
			startBroadCastPage.clickOnChatsTab();
			startBroadCastPage.clickOnMoreOptionsFAB();

			// Assertion for label StartBroadCast in MoreOptionsFAB PopUp
			Assert.assertEquals(startBroadCastPage.getStartBroadCastTxt(),
					expectedAssertionsProp.getProperty(START_BROAD_CAST_LABEL_TXT));

			startBroadCastPage.clickOnStartBroadCast();

			// Assertion for Title Select Recipients
			Assert.assertEquals(startBroadCastPage.getSelectRecepientTitleTxt(),
					expectedAssertionsProp.getProperty(SELECT_RECEPIENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select Recepients : " + e.getMessage());
			logger.error("Error occured while testing  Select Recepients", e);
		}
		logger.info("Ending of testStartBroadCast method");
	}

	@Test(priority = 2, description = "Verify selected list  green dot or not if online in Start a broadcast Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify selected list  green dot or not if online in Start a broadcast Pagee")
	@Story("Verify selected list  green dot or not if online in Start a broadcast Page")
	public void testGreenDotInStartBroadCastByTutor() {
		logger.info("Starting of testGreenDotInStartBroadCastByTutor method");

		try {
			Assert.assertFalse(startBroadCastPage.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing selected list  green dot or not if online : " + e.getMessage());
			logger.error("Error occured while testing selected list  green dot or not if online ", e);
		}

		logger.info("Ending of testGreenDotInStartBroadCastByTutor method");
	}

	//@Test(priority = 3, description = "Verify Search Element With Invalid Quries")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Search Element With Invalid Quries")
	@Story("Verify Search Element With Invalid Quries")
	public void testSearchElementWithInvalidQueries() {
		logger.info("Starting of testSearchElementWithInvalidQueries method");

		try {
			// searchQuery with Empty space
			startBroadCastPage
					.clickOnSearchElementInSelectRecepients(testDataProp.getProperty(SEARCH_QUERY_WITH_BLANK_SPACE));
			startBroadCastPage.clickOnNextButton();

			// Assertion for Select Recepient
			String msgSelectAtleastOneBatch = startBroadCastPage.getToastMessage();
			Assert.assertEquals(msgSelectAtleastOneBatch, expectedAssertionsProp.getProperty(SELECT_RECEPIENT_TXT));

			// searchQuery with Invalid Text
			startBroadCastPage.clickOnClearQuery();
			startBroadCastPage
					.clickOnSearchElementInSelectRecepients(testDataProp.getProperty(SEARCH_QUERY_WITH_INVALID_TXT));

			// Assertion for Invalid Text
			// assertTrue(this.startBroadCastPage.getItsEmptyOutTxt());

			// searchQuery with emojis
			startBroadCastPage.clickOnClearQuery();
			startBroadCastPage
					.clickOnSearchElementInSelectRecepients(testDataProp.getProperty("searchQuery.with.emojis"));

			// Assertion for Invalid Text as emojis is inprogress in application it is not
			// working
			// assertTrue(this.startBroadCastPage.getItsEmptyOutTxt());

			startBroadCastPage.clickOnClearQuery();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing SearchElement With Invalid Queries : " + e.getMessage());
			logger.error("Error occured while testing Search Element With Invalid Queries", e);
		}

		logger.info("Ending of testSearchElementWithInvalidQueries method");
	}

	@Test(priority = 4, description = "Verify Tutor can able to click Filters Options and Set to Clear", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify Tutor can able to click Filters Options and Set to Clear")
	@Story("Verify Filters with Clear Option")
	public void testSettingsOfAppliedFilters() {
		logger.info("Starting of testSettingsOfAppliedFilters method");
		try {
			startBroadCastPage.clickOnFiltersIcon();
			startBroadCastPage.chkSelectStudentRecipient();
			startBroadCastPage.clickOnApplyButton();
			startBroadCastPage.clickOnFiltersIcon();

			Assert.assertEquals(startBroadCastPage.isSelectedStudentCheckBox(),
					expectedAssertionsProp.getProperty(SELECTED_CHECKBOX_TXT));

			startBroadCastPage.clickOnClearFilters();
			startBroadCastPage.clickOnApplyButton();
			startBroadCastPage.clickOnFiltersIcon();

			Assert.assertEquals(startBroadCastPage.isSelectedStudentCheckBox(),
					expectedAssertionsProp.getProperty(UNSELECTED_CHECKBOX_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Filters: " + e.getMessage());
			logger.error("Error occured while testing Filters", e);
		}

		logger.info("Ending of testSettingsOfAppliedFilters method");
	}

	//@Test(priority = 5, description = "Verify Search Element With Invalid Quries in ViewALL Batches")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Search Element With Invalid Queries in ViewALL Batches")
	@Story("Verify Search Element With Invalid Queries in  Make Announcement.")
	public void testSearchElementWithInvalidQueriesInFilters() {
		logger.info("arting of testSearchElementWithInvalidQueries method");

		try {
			// searchQuery with Empty space
			startBroadCastPage.clickOnViewAllLabel();
			startBroadCastPage.clickOnSearchForBatch(testDataProp.getProperty(SEARCH_QUERY_WITH_BLANK_SPACE));
			startBroadCastPage.clickOnDoneButton();

			// Assertion for empty space

			// searchQuery with Invalid Text
			startBroadCastPage.clickOnSearchForBatch(testDataProp.getProperty(SEARCH_QUERY_WITH_INVALID_TXT));

			// Assertion for Invalid Text

			// searchQuery with emojis
			startBroadCastPage.clearQuery();
			startBroadCastPage.clickOnSearchForBatch(testDataProp.getProperty("searchQuery.with.emojis"));

			// Assertion for Invalid Text as emojis

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Element With Invalid Quries : " + e.getMessage());
			logger.error("Error occured while testing Search Element With Invalid Quries", e);
		}

		logger.info("Ending of testSearchElementWithInvalidQuries method");
	}

	@Test(priority = 5, description = "Verify Select Rcepients in Start a broadcast", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify Select Rcepients in Start a broadcast")
	@Story("Verify Select Rcepients in Start a broadcast")
	public void testSelectRecepients() {
		logger.info("Starting of testSelectRecepients method");
		try {
			startBroadCastPage.chkSelectStudentRecipient();
			startBroadCastPage.chkSelectParentRecipient();
			startBroadCastPage.chkSelectFacultyRecipient();
			startBroadCastPage.clickOnViewAllLabel();
			startBroadCastPage.clickOnSearchForBatch(testDataProp.getProperty(SEARCH_FOR_BATCH));
			startBroadCastPage.clickOnSelectBatch();
			startBroadCastPage.clickOnDoneButton();
			startBroadCastPage.clickOnApplyButton();
			startBroadCastPage.clickOnSelectAllLabel();
			startBroadCastPage.clickOnNextButton();

			// Assertion for label in Start a BroadCast Page Title
			String lblStartBroadCast = startBroadCastPage.getLblStartBroadCastTitleText();
			Assert.assertEquals(lblStartBroadCast, expectedAssertionsProp.getProperty(START_BROAD_CAST_TITLE_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select Recepients : " + e.getMessage());
			logger.error("Error occured while testing  SelectRecepients", e);
		}

		logger.info("Ending of testSelectRecepients method");
	}

	@Test(priority = 6, description = "Send a BroadCast with Empty Blank Space")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Send a BroadCast with Empty Blank Space")
	@Story("Verify Send a BroadCast with Empty Blank Space")
	public void testStartBroadCastWithBlankSpace() {
		logger.info("Starting of testStartBroadCastWithBlankSpace method");

		try {
			// make announcement with empty blank space
			startBroadCastPage.setTextMessage(testDataProp.getProperty(SEARCH_QUERY_WITH_BLANK_SPACE));

			// Assert as message cannot be empty
			String errorMsg = startBroadCastPage.getSnackBarTxt();
			Assert.assertEquals(errorMsg, expectedAssertionsProp.getProperty(ERROR_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Send Start Broad Cast With Blank Space : " + e.getMessage());
			logger.error("Error occured while testing  Send Start BroadCast With Blank Space", e);
		}

		logger.info("Ending of testStartBroadCastWithBlankSpace method");
	}

	@Test(priority = 7, description = "Send a BroadCast with message/document/image/audio", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Send a BroadCast with message/document/image/audio")
	@Story("Verify Send a BroadCast with message/document/image/audio")
	public void testSendStartBroadCast() {
		logger.info("Starting of testSendStartBroadCast method");

		try {
			startBroadCastPage.clickOnAttachment();
			startBroadCastPage.clickOnDocument();
			startBroadCastPage.clickOnEnablePermissionsAcceptButton();
			startBroadCastPage.clickOnStaggingClassplusAllowButton();
			startBroadCastPage.clickOnAttachment();
			startBroadCastPage.clickOnDocument();
			startBroadCastPage.setDocument();
			startBroadCastPage.setTextMessage(testDataProp.getProperty(SEND_TEXT_MESSAGE));

			// Assertion for label Home Page Title
			Assert.assertEquals(startBroadCastPage.getLblHomeTitleText(),
					expectedAssertionsProp.getProperty(HOME_PAGE_TITLE_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Send Start Broad Cast : " + e.getMessage());
			logger.error("Error occured while testing  Send Start BroadCast", e);
		}

		logger.info("Ending of testSendStartBroadCast method");
	}

	@AfterClass(groups = "sanity")
	@Parameters({ "udid1" })
	public void quitDriver(String udid1) {
		logger.info("Starting of quitDriver method in StartBroadCastTest");
		try {
			quitMobileDriver(udid1);
		} catch (Exception e) {
			logger.error("Error occured while testing quitDriver", e);
		}
		logger.info("Ending of quitDriver method in StartBroadCastTest");
	}
}
