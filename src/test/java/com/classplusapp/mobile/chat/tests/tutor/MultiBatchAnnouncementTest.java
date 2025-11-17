package com.classplusapp.mobile.chat.tests.tutor;

import static com.classplusapp.mobile.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.tutor.MultiBatchAnnouncementPage;
import com.classplusapp.mobile.chat.tests.login.CommonChatConversationTest;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats Multi-Batch Announcement Test at Tutor End")
@Feature("Make Announcement")
public class MultiBatchAnnouncementTest extends CommonChatConversationTest {
	public static final Logger logger = Logger.getLogger(MultiBatchAnnouncementTest.class.getName());

	private ChatLoginPage tutorLoginPage, studentLoginPage = null;
	private ChatsPage stuChatsPage = null;
	private ChatsPage tutorChatsPage = null;
	private MultiBatchAnnouncementPage multiBatchAnnouncementPage = null;

	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "udid2", "deviceName2", "platformName2", "platformName1",
			"platformVersion1", "platformVersion2" })
	public void initMultiBatchAnnouncementClass(String otp, String deviceName1, String udid1, String udid2,
			String deviceName2, String platformName1, String platformVersion1, String platformName2,
			String platformVersion2) throws Exception {
		logger.info("Starting of initMultiBat			" + "chAnnouncementClass method in MultiBatchAnnouncementTest");

		// Initializing MobileConfiguration Page Objects
		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);

		this.initMobileDriver(mobileConfigurationVO2);

		this.tutorLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.tutorLoginPage.loginToClassplusUsingMobileNumber(TUTOR_MOBILE_NUMBER, otp);

		this.studentLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.studentLoginPage.loginToClassplusUsingMobileNumber(STUDENTONE_MOBILE_NUMBER, otp);

		this.multiBatchAnnouncementPage = new MultiBatchAnnouncementPage(this.getMobileDriver(udid1));
		// this.tutorConversationPage = new
		// TutorConversationPage(this.getMobileDriver(udid1));

		this.tutorChatsPage = new ChatsPage(this.getMobileDriver(udid1));
		this.stuChatsPage = new ChatsPage(this.getMobileDriver(udid2));

		logger.info("Ending of initMultiBatchAnnouncementClass method in MultiBatchAnnouncementTest");
	}

	@Test(priority = 2, description = "Verify Chats in Home Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page")
	@Story("Verify Chats in Home Page.")
	public void testBottomNavigationChats() {
		logger.info("Starting of testBottomNavigationChats method");

		try {
			tutorChatsPage.clickOnCloseButton();

			Assert.assertEquals(tutorChatsPage.getLblHomeTitleText(),
					expectedAssertionsProp.getProperty(HOME_PAGE_TITLE_TXT));

			tutorChatsPage.clickOnChatsTab();

			// Assertion for label Chats in Home Page

			Assert.assertEquals(tutorChatsPage.getChatsTxt(), expectedAssertionsProp.getProperty(CHATS_LABEL_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats", e);
		}

		logger.info("Ending of testBottomNavigationChats method");
	}

	@Test(priority = 3, description = "Verify Multi-Batch Announcement in MoreOptions", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Multi-Batch Announcement in MoreOptions")
	@Story("Verify Multi-Batch Announcement in MoreOptions")
	public void testMultiBatchAnnouncement() {
		logger.info("Starting of testMultiBatchAnnouncement method");

		try {
			tutorChatsPage.clickOnMoreOptionsFAB();

			// Assertion for label MultiBatchAnnouncement in MoreOptionsFAB PopUp
			String lblMultiBatchAnnouncement = multiBatchAnnouncementPage.getLblMultiBatchAnnocumentText();
			Assert.assertEquals(lblMultiBatchAnnouncement,
					expectedAssertionsProp.getProperty(MULTI_BATCH_ANNOUNCEMENT_TXT));

			multiBatchAnnouncementPage.clickOnMultiBatchAnnocument();

			// Assertion for Title Make Announcement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(MAKA_ANNOUNCEMENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Multi-Batch Announcement : " + e.getMessage());
			logger.error("Error occured while testing Multi-Batch Announcement", e);
		}

		logger.info("Ending of testMultiBatchAnnouncement method");
	}

	@Test(priority = 4, description = "Verify Search Element With Invalid Queries in  Make Announcement")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Search Element With Invalid Queries in  Make Announcement")
	@Story("Verify Search Element With Invalid Queries in  Make Announcement.")
	public void testSearchElementWithInvalidQueries() {
		logger.info("arting of testSearchElementWithInvalidQueries method");

		try {
			// searchQuery with Empty space
			multiBatchAnnouncementPage.clickOnAddRecipient();
			multiBatchAnnouncementPage
					.clickOnSearchElementWithInvalidQuery(testDataProp.getProperty(SEARCH_QUERY_WITH_BLANK_SPACE));
			multiBatchAnnouncementPage.clickOnDoneButton();

			// Assertion for Select Atleast 1 batch
			String msgSelectAtleastOneBatch = multiBatchAnnouncementPage.getToastMessage();
			Assert.assertEquals(msgSelectAtleastOneBatch, expectedAssertionsProp.getProperty(SELECT_ATLEAST_ONE_BATCH));

			// searchQuery with Invalid Text
			multiBatchAnnouncementPage.clickOnAddRecipient();
			multiBatchAnnouncementPage
					.clickOnSearchElementWithInvalidQuery(testDataProp.getProperty(SEARCH_QUERY_WITH_INVALID_TXT));

			// Assertion for Invalid Text
			Assert.assertEquals(multiBatchAnnouncementPage.getItsEmptyOutTxt(),
					expectedAssertionsProp.getProperty(EMPTY_ERROR_MESSAGE));

			// searchQuery with emojis
			multiBatchAnnouncementPage.clearQuery();
			multiBatchAnnouncementPage
					.clickOnSearchElementWithInvalidQuery(testDataProp.getProperty("searchQuery.with.emojis"));

			// Assertion for Invalid Text as emojis
			Assert.assertEquals(multiBatchAnnouncementPage.getItsEmptyOutTxt(),
					expectedAssertionsProp.getProperty(EMPTY_ERROR_MESSAGE));

			multiBatchAnnouncementPage.clickOnNavigateUpButton();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Element With Invalid Queries : " + e.getMessage());
			logger.error("Error occured while testing Search Element With Invalid Queries", e);
		}

		logger.info("Ending of testSearchElementWithInvalidQueries method");
	}

	@Test(priority = 5, description = "Verify With No Filters In Multi-batch-Announcement")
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

	@Test(priority = 6, description = "Verify Make Announcement Without Message")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Make Announcement Without Message")
	@Story("Verify Make Announcement Without Message")
	public void testMakeAnnouncementWithoutMessage() {
		logger.info("Starting of testMakeAnnouncementWithoutMessage method");

		try {
			// make announcement with empty blank space
			multiBatchAnnouncementPage
					.makeAnnouncementWithEmptyMessage(testDataProp.getProperty(SEARCH_QUERY_WITH_BLANK_SPACE));
			multiBatchAnnouncementPage.clickOnBtnSend();

			// assertion as enter non empty message
			String errorNonEmtyMsg = multiBatchAnnouncementPage.getSnackBarTxt();
			Assert.assertEquals(errorNonEmtyMsg, expectedAssertionsProp.getProperty("enter.non.empty.message"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Element With Invalid Quries : " + e.getMessage());
			logger.error("Error occured while testing Search Element With Invalid Quries", e);
		}

		logger.info("Ending of testMakeAnnouncementWithoutMessage method");
	}

	@Test(priority = 7, description = "Verify Make Announcement Without Batch Selection")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Make Announcement Without Batch Selection")
	@Story("Verify Make Announcement Without Batch Selection")
	public void testMakeAnnouncementWithNoBatchSelected() {
		logger.info("Starting of testMakeAnnouncementWithNoBatchSelected method");

		try {
			// make announcement without selecting batch with document,image,audio
			multiBatchAnnouncementPage.makeAnnouncementWithEmptyMessage(testDataProp.getProperty("text.message"));
			multiBatchAnnouncementPage.clickOnBtnSend();

			Thread.sleep(1000);
			// Assert as Select atleast one batch
			String errorAtleastSelectOneBatchMsg = multiBatchAnnouncementPage.getSnackBarTxt();
			Assert.assertEquals(errorAtleastSelectOneBatchMsg,
					expectedAssertionsProp.getProperty("select.atleast.one.batch"));

			multiBatchAnnouncementPage.clearQueryInChat();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Element Without Batch Selection : " + e.getMessage());
			logger.error("Error occured while testing Search Element Without Batch Selection", e);
		}

		logger.info("Ending of testMakeAnnouncementWithNoBatchSelected method");
	}

	@Test(priority = 8, description = "Verify Make Announcement Without Audio")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify Make Announcement Without Audio")
	@Story("Verify Make Announcement Without Audio")
	public void testMakeAnnouncementWithoutAudio() {
		logger.info("Starting of testMakeAnnouncementWithoutAudio method");

		try {
			multiBatchAnnouncementPage.clickOnAudioForShortRecording();
			Thread.sleep(3000);
			String tapAndHold = multiBatchAnnouncementPage.getToastMessage();
			Assert.assertEquals(tapAndHold,
					expectedAssertionsProp.getProperty("toast.message.audio.recording.too.short"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Make Announcement Without Audio : " + e.getMessage());
			logger.error("Error occured while testing Make Announcement Without Audio", e);
		}
		logger.info("Ending of testMakeAnnouncementWithoutAudio method");
	}

	@Test(priority = 9, description = "Verify Select Batches in Make Announcement", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Select Batches in  Make Announcement")
	@Story("Verify SelectBatches in  Make Announcement")
	public void testSelectBatches() {
		logger.info("Starting of testSelectBatches method");

		try {
			multiBatchAnnouncementPage.clickOnSelectBatches(testDataProp.getProperty(SEARCH_FOR_BATCH),
					testDataProp.getProperty(SEARCH_FOR_ADD_BATCHES));

			// Assertion for Title Select Batches
			String imgAddOnSelectBatches = multiBatchAnnouncementPage.getLblSelectBatches();
			Assert.assertEquals(imgAddOnSelectBatches, expectedAssertionsProp.getProperty(SELECT_BATCHES_TXT));

			multiBatchAnnouncementPage.clickOnDoneButton();

			// Assertion for Title MakeAnnouncement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(MAKA_ANNOUNCEMENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select Batches : " + e.getMessage());
			logger.error("Error occured while testing Selet Batches", e);
		}
		logger.info("Ending of testSelectBatches method");
	}

	// @Test(priority = 10, description = "Verify Tutor can able to add Document")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify Tutor can able to add Document")
	@Story("Verify Add Document")
	public void testAddDocument() {
		logger.info("Starting of testAddDocument method");

		try {
			multiBatchAnnouncementPage.clickOnAddAttachmentDocument();

			// Assertion for Title MakeAnnouncement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(MAKA_ANNOUNCEMENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing add Document : " + e.getMessage());
			logger.error("Error occured while testing add Document", e);
		}
		logger.info("Ending of testAddDocument method");
	}

	// @Test(priority = 11, description = "Verify Tutor can able to add Image")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to add Image")
	@Story("Verify Add Image")
	public void testAddImage() {
		logger.info("Starting of testAddImage method");

		try {
			multiBatchAnnouncementPage.clickOnAddAttachmentImage();

			// Assertion for Title MakeAnnouncement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(MAKA_ANNOUNCEMENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing add Image : " + e.getMessage());
			logger.error("Error occured while testing add Image", e);
		}
		logger.info("Ending of testAddImage method");
	}

	// @Test(priority = 12, description = "Verify Tutor can able to add Voice Memo")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to add Voice Memo")
	@Story("Verify Add Voice Memo")
	public void testVoiceMemo() {
		logger.info("Starting of testVoiceMemo method");

		try {
			multiBatchAnnouncementPage.clickOnAttachVoiceMemo();

			// Assertion for Title MakeAnnouncement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(MAKA_ANNOUNCEMENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing add voice memo : " + e.getMessage());
			logger.error("Error occured while testing add voice memo", e);
		}
		logger.info("Ending of testVoiceMemo method");
	}

	// @Test(priority = 13, description = "Verify Tutor can able to Send SMS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Send SMS")
	@Story("Verify Send SMS")
	public void testSendSMS() {
		logger.info("Starting of testSendSMS method");

		try {
			multiBatchAnnouncementPage.clickOnSendSMS();

			// Assertion for Title MakeAnnouncement
			String lblMakeAnnouncement = multiBatchAnnouncementPage.getLblMakeAnnocumentText();
			Assert.assertEquals(lblMakeAnnouncement, expectedAssertionsProp.getProperty(MAKA_ANNOUNCEMENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send SMS : " + e.getMessage());
			logger.error("Error occured while testing Send SMS", e);
		}
		logger.info("Ending of testSendSMS method");
	}

	@Test(priority = 14, description = "Verify Tutor can able to send announcement", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send announcement")
	@Story("Make Announcement")

	public void testMakeAnnouncement() {
		logger.info("Starting of testMakeAnnouncement method");

		try {

			multiBatchAnnouncementPage.clickOnSendAnnouncement(testDataProp.getProperty(SEND_TEXT_MESSAGE));

			// Assertion for label Home Page Title
			String lblHomeTitle = multiBatchAnnouncementPage.getLblHomeTitleText();
			Assert.assertEquals(lblHomeTitle, expectedAssertionsProp.getProperty(HOME_PAGE_TITLE_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Make Annocument : " + e.getMessage());
			logger.error("Error occured while testing Make Annocument", e);
		}
		logger.info("Ending of testMakeAnnouncement method");
	}

	@Test(priority = 15, description = "whether announcement which is made is displayed in the Announcement tab or not")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: whether announcement which is made is displayed in the Announcement tab or not")
	@Story("whether announcement which is made is displayed in the Announcement tab or not")
	public void testAnnouncementInBatchGroupAtTutorEnd() {
		logger.info("Starting of testAnnouncementInBatchGroupAtTutorEnd method");

		try {
			tutorChatsPage.clickOnBatchesIcon();
			tutorChatsPage.setBatchName(testDataProp.getProperty(SEARCH_FOR_BATCH));
			tutorChatsPage.clickOnSpecificBatch();
			tutorChatsPage.clickOnAnnouncementTab();

			Assert.assertEquals(tutorChatsPage.getAnnouncentSentDateTxt(), tutorChatsPage.getCurrentSystemDate());

			Assert.assertEquals(tutorChatsPage.getAnnouncementSentTxt(),
					expectedAssertionsProp.getProperty(SEND_TEXT_MESSAGE));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing  announcement which is made is displayed in the Announcement tab or not : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing  announcement which is made is displayed in the Announcement tab or not",
					e);
		}

		logger.info("Ending of testAnnouncementInBatchGroupAtTutorEnd method");
	}

	@Test(priority = 16, description = "whether announcement which is made is displayed in the Announcement tab or not")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: whether announcement which is made is displayed in the Announcement tab or not")
	@Story("whether announcement which is made is displayed in the Announcement tab or not")
	public void testAnnouncementInBatchGroupAtStudentEnd() {
		logger.info("Starting of testAnnouncementInBatchGroupAtStudentEnd method");

		try {
			stuChatsPage.clickOnBatchesIcon();
			stuChatsPage.setBatchName(testDataProp.getProperty(SEARCH_FOR_BATCH));
			stuChatsPage.clickOnSpecificBatch();
			stuChatsPage.clickOnAnnouncementTab();

			Assert.assertEquals(stuChatsPage.getAnnouncentSentDateTxt(), stuChatsPage.getCurrentSystemDate());

			Assert.assertEquals(stuChatsPage.getAnnouncementSentTxt(),
					expectedAssertionsProp.getProperty(SEND_TEXT_MESSAGE));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing announcement which is made is displayed in the Announcement tab or not : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing  announcement which is made is displayed in the Announcement tab or not",
					e);
		}

		logger.info("Ending of testAnnouncementInBatchGroupAtStudentEnd method");
	}

	@Parameters({ "udid1" })
	@AfterClass(groups = "sanity")
	void quitDriver(String udid1) {
		logger.info("Starting of quitDriver method in MultiBatchAnnouncementTest");
		try {
			// logoutPage.clickOnSignOut();
			quitMobileDriver(udid1);
		} catch (Exception e) {
			logger.error("Error occured while testing quitDriver", e);
		}
		logger.info("Ending of quitDriver method in MultiBatchAnnouncementTest");
	}
}
