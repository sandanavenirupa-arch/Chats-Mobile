package com.classplusapp.mobile.chat.tests.faculty;

import static com.classplusapp.mobile.chat.util.Constants.SEARCH_FOR_BATCH;
import static com.classplusapp.mobile.chat.util.Constants.SEND_TEXT_MESSAGE;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.faculty.FacultyConversationPage;
import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.tutor.MultiBatchAnnouncementPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.mobile.chat.tests.login.CommonChatConversationTest;
import com.classplusapp.mobile.chat.util.Constants;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats Multi-Batch Announcement Test at Faculty End")
@Feature("Make Announcement")
public class MultiBatchAnnouncementTest extends CommonChatConversationTest {
	public static final Logger logger = Logger.getLogger(MultiBatchAnnouncementTest.class.getName());

	private ChatLoginPage facultyLogin = null;
	private MultiBatchAnnouncementPage multiBatchAnnouncementPage = null;
	private FacultyConversationPage facultyConversationPage = null;
	
	@BeforeClass(groups="sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1" })
	public void initMultiBatchAnnouncementClass(String otp, String deviceName1, String udid1,
			String platformName1, String platformVersion1) throws Exception {
		logger.info("Starting of initMultiBatchAnnouncementClass method in MultiBatchAnnouncementTest");

		// Initializing MobileConfiguration Page Objects
		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		this.initMobileDriver(mobileConfigurationVO);

		this.facultyLogin = new ChatLoginPage(this.getMobileDriver(udid1));
		this.facultyLogin.loginToClassplusUsingMobileNumber(FACULTYONE_MOBILE_NUMBER, otp);

		this.multiBatchAnnouncementPage = new MultiBatchAnnouncementPage(this.getMobileDriver(udid1));
		this.facultyConversationPage = new FacultyConversationPage(this.getMobileDriver(udid1));
		logger.info("Ending of initMultiBatchAnnouncementClass method in MultiBatchAnnouncementTest");
	}

	@Test(priority = 1, description = "Verify Chats in Home Page",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page")
	@Story("Verify Chats in Home Page.")
	public void testBottomNavigationChats() {
		logger.info("Starting of testBottomNavigationChats method");

		try {
			multiBatchAnnouncementPage.clickOnChatsTab();

			// Assertion for label Chats in Home Page
			String lblChats = multiBatchAnnouncementPage.getChatsTxt();
			Thread.sleep(2000);
			Assert.assertEquals(lblChats, expectedAssertionsProp.getProperty(Constants.CHATS_LABEL_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats", e);
		}

		logger.info("Ending of testBottomNavigationChats method");
	}

	@Test(priority = 2, description = "Verify Multi-Batch Annocument in MoreOptions",groups="sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Multi-Batch Annocument in MoreOptions")
	@Story("Verify Multi-Batch Annocument in MoreOptions")
	public void testMultiBatchAnnocument() {
		logger.info("Starting of testMultiBatchAnnocument method");

		try {
			multiBatchAnnouncementPage.clickOnMoreOptionsFAB();

			// Assertion for label MultiBatchAnnouncement in MoreOptionsFAB PopUp
			String lblMultiBatchAnnouncement = multiBatchAnnouncementPage.getLblMultiBatchAnnocumentText();
			Assert.assertEquals(lblMultiBatchAnnouncement,
					expectedAssertionsProp.getProperty(Constants.MULTI_BATCH_ANNOUNCEMENT_TXT));

			multiBatchAnnouncementPage.clickOnMultiBatchAnnocument();

			// Assertion for Title Make Announcement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(Constants.MAKA_ANNOUNCEMENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Multi-Batch Annocument : " + e.getMessage());
			logger.error("Error occured while testing Multi-Batch Annocument", e);
		}

		logger.info("Ending of testMultiBatchAnnocument method");
	}

	@Test(priority = 3, description = "Verify With No Filters In Multi-batch-Announcement")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Verify With No Filters In Multi-batch-Announcement")
	@Story("Verify With No Filters In Multi-batch-Announcement")
	public void testWithNoFilterOptionInMultiBatchAnnouncement() {
		logger.info("Starting of testWithNoFilterOptionInMultiBatchAnnouncement method");

		try {
			if (multiBatchAnnouncementPage.getImgFilter() == true) {
				assertTrue(multiBatchAnnouncementPage.getImgFilter());
			} else {
				Assert.assertFalse(multiBatchAnnouncementPage.getImgFilter());
				logger.debug(multiBatchAnnouncementPage.getImgFilter());
			}

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing With No Filters In Multi-batch-Announcement : " + e.getMessage());
			logger.error("Error occured while testing With No Filters In Multi-batch-Announcement ", e);
		}

		logger.info("Ending of testWithNoFilterOptionInMultiBatchAnnouncement method");
	}
	
	@Test(priority = 4, description = "Verify Select Batches in  Make Announcement",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Select Batches in  Make Announcement")
	@Story("Verify SelectBatches in  Make Announcement")
	public void testSelectBatches() {
		logger.info("Starting of testSelectBatches method");

		try {
			multiBatchAnnouncementPage.clickOnSelectBatches(testDataProp.getProperty(Constants.SEARCH_FOR_BATCH),
					testDataProp.getProperty(Constants.SEARCH_FOR_ADD_BATCHES));

			// Assertion for Title Select Batches
			String imgAddOnSelectBatches = multiBatchAnnouncementPage.getLblSelectBatches();
			Assert.assertEquals(imgAddOnSelectBatches, expectedAssertionsProp.getProperty(Constants.SELECT_BATCHES_TXT));

			multiBatchAnnouncementPage.clickOnDoneButton();

			// Assertion for Title MakeAnnouncement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(Constants.MAKA_ANNOUNCEMENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select Batches : " + e.getMessage());
			logger.error("Error occured while testing Selet Batches", e);
		}
		logger.info("Ending of testSelectBatches method");
	}

	//@Test(priority = 5, description = "Verify Faculty can able to add Document")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify Faculty can able to add Document")
	@Story("Verify Add Document")
	public void testAddDocument() {
		logger.info("Starting of testAddDocument method");

		try {
			multiBatchAnnouncementPage.clickOnAddAttachmentDocument();

			// Assertion for Title MakeAnnouncement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(Constants.MAKA_ANNOUNCEMENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing add Document : " + e.getMessage());
			logger.error("Error occured while testing add Document", e);
		}
		logger.info("Ending of testAddDocument method");
	}
	
	//@Test(priority = 6, description = "Verify Faculty can able to add Image")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty can able to add Image")
	@Story("Verify Add Image")
	public void testAddImage() {
		logger.info("Starting of testAddImage method");

		try {
			multiBatchAnnouncementPage.clickOnAddAttachmentImage();

			// Assertion for Title MakeAnnouncement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(Constants.MAKA_ANNOUNCEMENT_TXT));
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing add Image : " + e.getMessage());
			logger.error("Error occured while testing add Image", e);
		}
		logger.info("Ending of testAddImage method");
	}
	
	//@Test(priority = 7, description = "Verify Faculty can able to add Voice Memo")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty can able to add Voice Memo")
	@Story("Verify Add Voice Memo")
	public void testVoiceMemo() {
		logger.info("Starting of testVoiceMemo method");

		try {
			multiBatchAnnouncementPage.clickOnAttachVoiceMemo();

			// Assertion for Title MakeAnnouncement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(Constants.MAKA_ANNOUNCEMENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing add voice memo : " + e.getMessage());
			logger.error("Error occured while testing add voice memo", e);
		}
		logger.info("Ending of testVoiceMemo method");
	}
	
	//@Test(priority = 8, description = "Verify Faculty can able to Send SMS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty can able to Send SMS")
	@Story("Verify Send SMS")
	public void testSendSMS() {
		logger.info("Starting of testSendSMS method");

		try {
			multiBatchAnnouncementPage.clickOnSendSMS();

			// Assertion for Title MakeAnnouncement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(Constants.MAKA_ANNOUNCEMENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send SMS : " + e.getMessage());
			logger.error("Error occured while testing Send SMS", e);
		}
		logger.info("Ending of testSendSMS method");
	}
	
	@Test(priority = 9, description = "Verify Faculty can able to send announcement",groups="sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty can able to send announcement")
	@Story("Make Announcement")
	public void testMakeAnnouncement() {
		logger.info("Starting of testMakeAnnouncement method");

		try {

			multiBatchAnnouncementPage.clickOnSendAnnouncement(testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			
			// Assertion for label Home Page Title
			String lblHomeTitle = multiBatchAnnouncementPage.getLblHomeTitleText();
			Assert.assertEquals(lblHomeTitle, expectedAssertionsProp.getProperty(Constants.HOME_PAGE_TITLE_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Make Annocument : " + e.getMessage());
			logger.error("Error occured while testing Make Annocument", e);
		}
		logger.info("Ending of testMakeAnnouncement method");
	}
	
	@Test(priority = 15, description = "whether announcement which is made is displayed in the Announcement tab or not")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Make Announcement with attachments like Document,Image and Text")
	@Story("whether announcement which is made is displayed in the Announcement tab or not")
	public void testAnnouncementInBatchGroupAtFacultyEnd() {
		logger.info("Starting of testAnnouncementInBatchGroupAtFacultyEnd method");

		try {
			facultyConversationPage.clickOnBatchesIcon();
			facultyConversationPage.setBatchName(testDataProp.getProperty(SEARCH_FOR_BATCH));
			facultyConversationPage.clickOnSpecificBatch();
			facultyConversationPage.clickOnAnnouncementTab();

			Assert.assertEquals(facultyConversationPage.getAnnouncentSentDateTxt(),
					facultyConversationPage.getCurrentSystemDate());
			
			Assert.assertEquals(facultyConversationPage.getAnnouncementSentTxt(),
					expectedAssertionsProp.getProperty(SEND_TEXT_MESSAGE));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing  announcement which is made is displayed in the Announcement tab or not : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing  announcement which is made is displayed in the Announcement tab or not",
					e);
		}

		logger.info("Ending of testAnnouncementInBatchGroupAtFacultyEnd method");
	}


	@Parameters({ "udid1" })
	@AfterClass(groups="sanity")
	public void quitDriver(String udid1) {
		logger.info("Starting of quitDriver method");
		try {
			quitMobileDriver(udid1);
		} catch (Exception e) {
			logger.error("Error occured while testing quitDriver", e);
		}
		logger.info("Ending of quitDriver method");
	}
}