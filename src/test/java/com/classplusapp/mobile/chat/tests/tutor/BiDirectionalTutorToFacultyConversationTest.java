package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.faculty.FacultyConversationPage;
import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorConversationPage;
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

@Epic("Chats - Start a Conversation")
@Feature("Tutor to Faculty Conversation")
public class BiDirectionalTutorToFacultyConversationTest extends CommonChatConversationTest {
	public static final Logger logger = Logger.getLogger(BiDirectionalTutorToStudentConversationTest.class.getName());

	private ChatLoginPage tutorLoginPage, facultyLoginPage = null;
	private TutorConversationPage tutorConversationPage = null;
	private FacultyConversationPage facultyConversationPage = null;


	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2",
			"platformName2", "platformVersion2" })
	public void initTutorToFacultyConversationClass(String otp, String deviceName1, String udid1, String platformName1,
			String platformVersion1, String deviceName2, String udid2, String platformName2, String platformVersion2)
			throws Exception {
		logger.info(
				"Starting of initTutorToFacultyConversationClass method in BiDirectionalTutorToFacultyConversationTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);

		this.tutorLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.tutorLoginPage.loginToClassplusUsingMobileNumber(TUTOR_MOBILE_NUMBER, otp);

		this.initMobileDriver(mobileConfigurationVO2);

		this.facultyLoginPage = new ChatLoginPage(this.getMobileDriver(udid2));
		this.facultyLoginPage.loginToClassplusUsingMobileNumber(FACULTYONE_MOBILE_NUMBER, otp);

		this.tutorConversationPage = new TutorConversationPage(this.getMobileDriver(udid1));
		this.facultyConversationPage = new FacultyConversationPage(this.getMobileDriver(udid2));

		logger.info(
				"Ending of initTutorToFacultyConversationClass method in BiDirectionalTutorToFacultyConversationTest");
	}
	
	@Test(priority = 3, description = "Verify Chats in Home Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.")
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChatsForTutorAndFaculty() {
		logger.info("Starting of testBottomNavigationChatsForTutorAndFaculty method");

		try {
			tutorConversationPage.clickOnCloseButton();
			// chats status for tutor end
			super.testChatsTab(tutorLoginPage);
			super.testChatsTab(facultyLoginPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats method", e);
		}

		logger.info("Ending of testBottomNavigationChatsForTutorAndFaculty method");
	}

	@Test(priority = 1, description = "Verify Start a Conversation in More Options",groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a Conversation in More Options")
	@Story("Verify Start a Conversation")
	public void testStartConversation() {
		logger.info("Starting of testStartConversation method");

		try {
			tutorConversationPage.clickOnMoreOptionsFAB();
			tutorConversationPage.clickOnStartConversation();

			// Assertion for label Chats in Home Page
			String lblSelectRecipient = tutorConversationPage.getLblSelectRecepientText();
			Assert.assertEquals(lblSelectRecipient,
					expectedAssertionsProp.getProperty(Constants.SELECT_RECEPIENT_IN_START_CONVERSATION_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start Conversationt: " + e.getMessage());
			logger.error("Error occured while testing Start Conversationt", e);
		}

		logger.info("Ending of testStartConversation method");
	}

	@Test(priority = 2, description = "Verify Tutor can able to apply filters for a Specific Faculty",groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to apply filters for a Specific Faculty")
	@Story("Verify Tutor can able to apply filters for a Specific Faculty")
	public void testFilters() {
		logger.info("Starting of testFilters method");

		try {
			tutorConversationPage.clickOnFiltersIcon();
			tutorConversationPage.chkSelectFacultyRecipient();
			tutorConversationPage.clickOnApplyButton();

			// Assertion for label Chats in Home Page
			String lblSelectRecipient = tutorConversationPage.getLblSelectRecepientText();
			Assert.assertEquals(lblSelectRecipient,
					expectedAssertionsProp.getProperty(Constants.SELECT_RECEPIENT_IN_START_CONVERSATION_TXT));

		} catch (Exception e) {
			logger.error("Error occured while testing apply Filters", e);
		}

		logger.info("Ending of testFilters method");
	}

	@Parameters({ "udid1"})
	@Test(priority = 3, description = "Verify Tutor can able to send message in Chat Page",groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page")
	@Story("Verify Send Message By Tutor")
	public void testSendMessageByTutor(String udid1) {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			//tutorConversationPage.setSearchForFaculty(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY));
			tutorConversationPage.setUserNameInBatchsPage(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY));
			super.testSendMessage(tutorConversationPage, testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			super.testSendButton(tutorConversationPage); 
			quitMobileDriver(udid1);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1" })
	@Test(priority = 4, description = "Verify Chat History When Application Is Closed By Tutor")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Chat History When Application Is Closed By Tutor")
	@Story("Verify Chat History When Application Is Closed By Tutor")
	public void testChatHistoryWhenApplicationIsClosedByTutor(String otp, String udid1, String deviceName1,
			String platformName1, String platformVersion1) {
		logger.info("Starting of testChatHistoryWhenApplicationIsClosedByTutor method");

		try {

/*			tutorConversationPage.setUserNameInChatsPage(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY));
			tutorConversationPage.clickOnFacultyRecepient();

			Assert.assertTrue(tutorConversationPage.getChatHistoryTxt());*/

			

			MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
					platformVersion1);
			this.initMobileDriver(mobileConfigurationVO1);
			this.tutorLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
			this.tutorLoginPage.loginToClassplusUsingMobileNumber(TUTOR_MOBILE_NUMBER, otp);
			this.tutorConversationPage = new TutorConversationPage(this.getMobileDriver(udid1));

			tutorConversationPage.clickOnChatsTab();
			tutorConversationPage.setUserNameInBatchsPage(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY));
			tutorConversationPage.clickOnFacultyRecepient();
			// Asserting status of day
			logger.debug(tutorConversationPage.getDayTxt());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Send Message With Time Stamp\" : " + e.getMessage());
			logger.error("Error occured while testing Validate Send Message With Time Stamp", e);
		}

		logger.info("Ending of testChatHistoryWhenApplicationIsClosedByTutor method");
	}

	@Test(priority = 5, description = "Verify Sent Message Timestamp with Message card Timestamp")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Sent Message Timestamp with Message card Timestamp")
	@Story("Verify Sent Message Timestamp with Message card Timestamp")
	public void testSentTimeStampWithMessageCardTimestampByTutor() {
		logger.info("Starting of testSentTimeStampWithMessageCardTimestampByTutor method");

		try {
			String lastMessageTimeStamp = tutorConversationPage.getLastMessageSentTimeStampTxt();
			tutorConversationPage.clickOnBtnBack();
			Assert.assertEquals(lastMessageTimeStamp, tutorConversationPage.getLastMessageSentLHSTimeStampTxt());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Validate Sent Message Time Stamp With Message card Timestamp\" : "
							+ e.getMessage());
			logger.error("Error occured while testing Validate Sent Message Time Stamp With Message card Timestamp", e);
		}

		logger.info("Ending of testSentTimeStampWithMessageCardTimestampByTutor method");
	}

	@Test(priority = 6, description = "Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Story("Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	public void testStatusOfChatWithLHSDateAtTutorEnd() {
		logger.info("Starting of testStatusOfChatWithLHSDateAtTutorEnd method");

		try {
			tutorConversationPage.clickOnRecepientLHSDateTxt();

			// Asserting status of day
			logger.debug("Long Back Date in the chat list" + tutorConversationPage.getDayTxt());
			if (tutorConversationPage.getDayTxt().matches("([0-9]{4})/([0-9]{2})/([0-9]{2})")) {
				logger.debug("Long Back Date in the chat list" + tutorConversationPage.getDayTxt());
			} else {

				logger.debug("There are no long days back chat conversations");
			}
			// tutorConversationPage.setSearchForFaculty(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS",
					e);
		}

		logger.info("Ending of testStatusOfChatWithLHSDateAtTutorEnd method");
	}

	@Test(priority = 7, description = "Verify that how many number of words or characters can be send at a time.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify that how many number of words or characters can be send at a time.")
	@Story("Verify that how many number of words or characters can be send at a time.")
	public void testNumberOfCharactersWhileSendingMessageByFaculty() {
		logger.info("Starting of testNumberOfCharactersWhileSendingMessageByFaculty method");

		try {
			// Tutor sent message to Faculty
			super.testSendMessage(facultyConversationPage, testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			// Assert for text
			Assert.assertEquals(facultyConversationPage.getTxtSentMessage(),
					testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			// Assert for no of characters
			Assert.assertEquals(facultyConversationPage.getTxtSentMessage().length(),
					facultyConversationPage.getNoOfCharacters(testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE)));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that how many number of words or characters can be send at a time.: "
							+ e.getMessage());
			logger.error(
					"Error occured while testingVerify that how many number of words or characters can be send at a time.",
					e);
		}

		logger.info("Ending of testNumberOfCharactersWhileSendingMessageByFacultys method");
	}

	@Test(priority = 8, description = "Verify Faculty can able to send message in Chat Page",groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty can able to send message in Chat Page")
	@Story("Verify Send Message By Faculty")
	public void testSendMessageAndTimestampByFaculty() {
		logger.info("Starting of testSendMessageAndTimestampByFaculty method");

		try {
			facultyConversationPage.clickOnSpecificTutorMessageCard();

			super.testSendMessage(facultyConversationPage, testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			super.testSendButton(facultyConversationPage);

			Assert.assertEquals(facultyConversationPage.getTxtSentMessage(),
					testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			Assert.assertEquals(facultyConversationPage.getLastMessageSentTimeStampTxt(),
					facultyConversationPage.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Faculty : " + e.getMessage());
			logger.error("Error occured while testing Send Message By Faculty", e);
		}

		logger.info("Ending of testSendMessageAndTimestampByFaculty method");
	}

	@Test(priority = 9, description = "Verify Student Can Send HyperLink URL Or Not", dataProvider = "testDataForChatBox")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Student Can Send HyperLink URL Or Not")
	@Story("Verify Student Can Send HyperLink URL Or Not,  ")
	public void testSendMessageWithDifferentDataInChatBoxByFaculty(String testDataForChatBox) {
		logger.info("Starting of testSendMessageWithDifferentDataInChatBoxByFaculty method");

		try {
			super.testSendMessage(facultyConversationPage, testDataForChatBox);
			super.testSendButton(facultyConversationPage);

			super.testValidateSendMessage(facultyConversationPage, testDataForChatBox);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing with different data sent  By Student : " + e.getMessage());
			logger.error("Error occured while testing with different data sent By Student", e);
		}

		logger.info("Ending of testSendMessageWithDifferentDataInChatBoxByFaculty method");
	}

	@Test(priority = 10, description = "Verify Send Blank Space Message in Chat Box")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Box")
	@Story("Verify Sending Blank Space Message")
	public void testSendBlankSpaceMessageByFaculty() {
		logger.info("Starting of testSendBlankSpaceMessageByFaculty method");

		try {
			super.testSendMessage(facultyConversationPage,
					testDataProp.getProperty(Constants.SEARCH_QUERY_WITH_BLANK_SPACE));
			super.testSendButton(facultyConversationPage);

			Assert.assertNotEquals(facultyConversationPage.getLastMessageSentTimeStampTxt(),
					facultyConversationPage.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Sending Blank Space as message : " + e.getMessage());
			logger.error("Error occured while testing Sending Blank Space as message", e);
		}

		logger.info("Ending of testSendBlankSpaceMessageByFaculty method");
	}

	@AfterClass
	@Parameters({ "udid1", "udid2" })
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method in BiDirectionalTutorToFacultyConversationTest");

		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);
		} catch (Exception e) {
			logger.error("Error occured while quitDriver", e);
		}

		logger.info("Ending of quitDriver method in BiDirectionalTutorToFacultyConversationTest");
	}

}
