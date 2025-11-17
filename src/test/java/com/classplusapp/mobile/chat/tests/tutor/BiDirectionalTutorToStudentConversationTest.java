package com.classplusapp.mobile.chat.tests.tutor;

import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.hamcrest.core.IsEqual;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.login.ChatLogoutPage;
import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.student.StudentConversationPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorConversationPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.mobile.chat.tests.login.CommonChatConversationTest;
import com.classplusapp.mobile.chat.util.Constants;

import static com.classplusapp.mobile.chat.util.Constants.*;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats - Start a Conversation")
@Feature("Tutor to Student Conversation")
public class BiDirectionalTutorToStudentConversationTest extends CommonChatConversationTest {
	public static final Logger logger = Logger.getLogger(BiDirectionalTutorToStudentConversationTest.class.getName());

	private TutorConversationPage tutorConversationPage = null;
	private StudentConversationPage studentConversationPage = null;
	private ChatsPage tutorChatsPage = null;
	private ChatsPage studentChatsPage = null;
	private ChatLogoutPage chatLogoutPage, studentChatLogoutPage = null;
	private ChatLoginPage tutorLoginPage = null;
	private ChatLoginPage studentLoginPage = null;

	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2",
			"platformName2", "platformVersion2" })
	public void initBiDirectionalTutorToStudentConversationClass(String otp, String deviceName1, String udid1,
			String platformName1, String platformVersion1, String deviceName2, String udid2, String platformName2,
			String platformVersion2) throws Exception {
		logger.info(
				"Starting of initBiDirectionalTutorToStudentConversationClass method in BiDirectionalTutorToStudentConversationTest ");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);

		this.tutorLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.tutorLoginPage.loginToClassplusUsingMobileNumber(TUTOR_MOBILE_NUMBER, otp);

		this.initMobileDriver(mobileConfigurationVO2);

		this.studentLoginPage = new ChatLoginPage(this.getMobileDriver(udid2));
		this.studentLoginPage.loginToClassplusUsingMobileNumber(STUDENTONE_MOBILE_NUMBER, otp);

		this.chatLogoutPage = new ChatLogoutPage(this.getMobileDriver(udid1));
		this.studentChatLogoutPage = new ChatLogoutPage(this.getMobileDriver(udid2));
		this.tutorConversationPage = new TutorConversationPage(this.getMobileDriver(udid1));
		this.tutorChatsPage = new ChatsPage(this.getMobileDriver(udid1));
		this.studentChatsPage = new ChatsPage(this.getMobileDriver(udid2));
		this.studentConversationPage = new StudentConversationPage(this.getMobileDriver(udid2));

		logger.info(
				"Ending of initBiDirectionalTutorToStudentConversationClass method in BiDirectionalTutorToStudentConversationTest");
	}

	@Test(priority = 1, description = "Verify 'Talk to tutor' from Store module in a course", groups = "sanity")
	@Severity(SeverityLevel.NORMAL)
	@Description("Test Description:Verify 'Talk to tutor' from Store module in a course")
	@Story("Verify 'Talk to tutor' from Store module in a course")
	public void testTalkToTutorFromStore() {
		logger.info("Starting of testTalkToTutorFromStore method");

		try {
			studentConversationPage.clickOnStore();
			studentConversationPage.setUserNameInStorePage(testDataProp.getProperty(COURSE_NAME));
			studentConversationPage.clickOnCourse();
			studentConversationPage.clickOnTalkToTutor();

			super.testSendMessage(studentChatsPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(studentChatsPage);

			Assert.assertTrue(studentConversationPage.isDisplayedHeaderName());

			studentConversationPage.clickOnBtnBack();

			Assert.assertEquals(studentConversationPage.getLabelOverViewInStoreTxt(),
					expectedAssertionsProp.getProperty(Constants.LABEL_OVERVIEW));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing TalkToTutor : " + e.getMessage());
			logger.error("Error occured while testing TalkToTutor ", e);
		}

		logger.info("Ending of testTalkToTutor method");

	}

	@Test(priority = 2, description = "Verify Setting the Profile by Tutor")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Setting the Profile by Tutor")
	@Story("Verify Setting the Profile by Tutor")
	public void testSetProfileByTutor() {
		logger.info("Starting of testSetProfileByTutor method");

		try {
			tutorConversationPage.clickOnCloseButton();
			chatLogoutPage.clickOnMenuBar();
			tutorConversationPage.clickOnEditProfile();
			tutorConversationPage.clickOnEditProfilePicture();
			tutorConversationPage.clickOnUploadPhoto();
			tutorConversationPage.clickOnEnablePermissionsAcceptButton();
			tutorConversationPage.clickOnWhileUsingThisAppButton();
			tutorConversationPage.clickOnStaggingClassplusAllowButton();
			tutorConversationPage.clickOnMedia();
			tutorConversationPage.selectPhoto();

			String uploadedSuccessfullyTxt = tutorConversationPage.getToastMessage();
			Assert.assertEquals(uploadedSuccessfullyTxt,
					expectedAssertionsProp.getProperty(Constants.PROFILE_UPLOADED_SUCCESSFULL_TXT));
			
			tutorConversationPage.clickOnNavigateUp();

		} catch (Exception e) {
			logger.error("Error occured while testing Set Profile By Tutor", e);
		}

		logger.info("Ending of testSetProfileByTutor method");
	}

	@Test(priority = 3, description = "Verify Chats in Home Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.")
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChatsForTutorAndStudent() {
		logger.info("Starting of testBottomNavigationChatsForTutorAndStudent method");

		try {
			tutorConversationPage.clickOnCloseButton();
			super.testChatsTab(tutorChatsPage);
			super.testChatsTab(studentChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats method", e);
		}

		logger.info("Ending of testBottomNavigationChatsForTutorAndStudent method");
	}

	@Test(priority = 4, description = "Verify that time/date for chats is in decending order on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that time/date for chats is in decending order on LHS")
	@Story("Verify that time/date for chats is in decending order on LHS")
	public void testDayStatusInDescendingOrderInMessagesListByTutorEnd() {
		logger.info("Starting of testDayStatusInDescendingOrderInMessagesListByTutorEnd method");

		try {

			logger.debug(tutorConversationPage.getDescendingOrderDayStatusOfLHSTxt());
			logger.debug(tutorConversationPage.getDescendingOrder());
			Assert.assertTrue(tutorConversationPage.getDescendingOrderDayStatusOfLHSTxt()
					.equals(tutorConversationPage.getDescendingOrder()));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing that time/date for chats is in decending order on LHS\" : "
					+ e.getMessage());
			logger.error("Error occured while testing that time/date for chats is in decending order on LHS", e);
		}

		logger.info("Ending of testDayStatusInDescendingOrderInMessagesListByTutorEnd method");
	}

	@Test(priority = 5, description = "Verify Start a Conversation in More Options", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a Conversation in More Options")
	@Story("Verify Start a Conversation")
	public void testStartConversation() {
		logger.info("Starting of testStartConversationt method");

		try {
			tutorConversationPage.clickOnMoreOptionsFAB();
			tutorConversationPage.clickOnStartConversation();

			// Assertion for label Chats in Home Page
			String lblSelectRecipient = tutorConversationPage.getLblSelectRecepientText();
			Assert.assertEquals(lblSelectRecipient,
					expectedAssertionsProp.getProperty(SELECT_RECEPIENT_IN_START_CONVERSATION_TXT));

		} catch (Exception e) {
			logger.error("Error occured while testing Start a Conversation", e);
		}

		logger.info("Ending of testStartConversationt method");
	}

	@Test(priority = 6, description = "Verify selected list green dot or not if online in Start a Conversation Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify selected list  green dot or not if online in Start a Conversation Pagee")
	@Story("Verify selected list  green dot or not if online in Start a Conversation Page")
	public void testGreenDotInStartConcersationByTutor() {
		logger.info("Starting of testGreenDotInStartConcersationByTutor method");

		try {
			Assert.assertFalse(tutorConversationPage.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing selected list  green dot or not if online : " + e.getMessage());
			logger.error("Error occured while testing selected list  green dot or not if online ", e);
		}

		logger.info("Ending of testGreenDotInStartConcersationByTutor method");
	}

	@Test(priority = 7, description = "Verify Tutor can able to apply filters for a Specific Student", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to apply filters for a Specific Student")
	@Story("Verify Tutor can able to apply filters for a Specific Student")
	public void testFilters() {
		logger.info("Starting of testFilters method");

		try {
			tutorConversationPage.clickOnFiltersIcon();
			tutorConversationPage.chkSelectStudentRecipient();
			tutorConversationPage.clickOnApplyButton();

			// Assertion for label Chats in Home Page
			String lblSelectRecipient = tutorConversationPage.getLblSelectRecepientText();
			Assert.assertEquals(lblSelectRecipient,
					expectedAssertionsProp.getProperty(SELECT_RECEPIENT_IN_START_CONVERSATION_TXT));

		} catch (Exception e) {
			logger.error("Error occured while testing apply Filters", e);
		}

		logger.info("Ending of testFilters method");
	}

	@Test(priority = 8, description = "Verify Search With Invalid Query")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search With Invalid Query")
	@Story("Verify Search With Invalid Query")
	public void testSearchWithInvalidQueryByTutor() {
		logger.info("Starting of testSearchWithInvalidQueryByTutor method");

		try {
			tutorConversationPage
					.clickOnSearchElementInSelectRecepients(testDataProp.getProperty(SEARCH_QUERY_WITH_INVAID_TXT));

			// Assertion for Invalid Text
			Assert.assertEquals(tutorConversationPage.getItsEmptyOutTxt(),
					expectedAssertionsProp.getProperty(EMPTY_ERROR_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search With Invalid Query  : " + e.getMessage());
			logger.error("Error occured while testing Search With Invalid Query", e);
		}

		logger.info("Ending of testSearchWithInvalidQueryByTutor method");
	}

	@Test(priority = 9, description = "Verify Tutor can able to send message in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page")
	@Story("Verify Send Message By Tutor")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			tutorConversationPage.setSearchForStudent(testDataProp.getProperty(SEARCH_FOR_STUDENT)); 
			super.testEnablePermission(tutorConversationPage);
			super.testSendMessage(tutorLoginPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(tutorLoginPage);

			Assert.assertEquals(tutorConversationPage.getTxtSentMessage(), testDataProp.getProperty(SEND_TEXT_MESSAGE));
			Assert.assertEquals(tutorConversationPage.getLastMessageSentTimeStampTxt(),
					tutorConversationPage.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutors : " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@Test(priority = 10, description = "Verify Select With Single Image", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Single Image")
	@Story("Verify Select With Single Image")
	public void testSelectWithSingleImageByTutor() {
		logger.info("Starting of testSelectWithSingleImageByTutor method");

		try {
			super.testSelectAttachment(tutorChatsPage);
			// super.testAllowPermission(tutorChatsPage);
			super.testSelectImageFromMedia(tutorChatsPage);
			// 20/20 Selected
			// Assertion for Selected Image
			super.testSelectedImageTextIsDisplayed(tutorChatsPage,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_SINGLE_IMAGE));

			super.testUploadImage(tutorChatsPage);

			// Asserting for get back to normal chat
			super.testHeaderNameIsDisplayed(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Single Images : " + e.getMessage());
			logger.error("Error occured while testing Select With Single Images", e);
		}

		logger.info("Ending of testSelectWithSingleImageByTutor method");
	}

	@Test(priority = 11, description = "Verify Select With Single Image for Multiple Times")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Single Image for Multiple Times")
	@Story("Verify Select With Single Image for Multiple Times")
	public void testSelectWithSingleImageMultipleTimesByTutor() {
		logger.info("Starting of testSelectWithSingleImageMultipleTimesByTutor method");

		try {
			super.testSelectSingleImageForMultipleTimes(tutorChatsPage,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_SINGLE_IMAGE));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Select With Single Image for Multiple Times :" + e.getMessage());
			logger.error("Error occured while testing Select With Single Image for Multiple Times", e);
		}

		logger.info("Ending of testSelectWithSingleImageMultipleTimesByTutor method");
	}

	@Test(priority = 12, description = "Verify Select With Twenty Different Images")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Twenty Different Images")
	@Story("Verify Select With Twenty Different Images")
	public void testSelectWithTwentyDifferentImagesByTutor() {
		logger.info("Starting of testSelectWithTwentyDifferentImagesByTutor method");

		try {
			super.testSelectAttachment(tutorChatsPage);

			super.testSelectMultipleImages(tutorChatsPage);

			// Assertion for Selected Image
			super.testSelectedImageTextIsDisplayed(tutorChatsPage,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_MULTIPLE_IMAGES));

			super.testUploadImage(tutorChatsPage);

			// Asserting for get back to normal chat
			super.testHeaderNameIsDisplayed(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Twenty Different Images : " + e.getMessage());
			logger.error("Error occured while testing Select With Twenty Different Images", e);
		}

		logger.info("Ending of testSelectWithTwentyDifferentImagesByTutor method");
	}

	@Test(priority = 13, description = "Verify how long a chat can be saved at Tutor end")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify how long a chat can be saved at Tutor end")
	@Story("Verify how long a chat can be saved at tutor end")
	public void testHowLongChatSavedAtTutorEnd() {
		logger.info("Starting of testHowLongChatSavedAtTutorEnd method");

		try {
			super.testHowlongChatSaved(tutorChatsPage);
			logger.debug("Last chat was on :" + testHowlongChatSaved(tutorChatsPage) + "Done");

			Assert.assertTrue(tutorChatsPage.isDisplayedLongChatDay());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing how long a chat saved\" : " + e.getMessage());
			logger.error("Error occured while testing how long a chat saved", e);
		}

		logger.info("Ending of testHowLongChatSavedAtTutorEnd method");

	}

	@Test(priority = 14, description = "Verify Tutor can able to navigate to person's profile screen")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to navigate to person's profile screen")
	@Story("Verify Tutor can able to navigate to person's profile screen")
	public void testNavigateToProfileScreen() {
		logger.info("Starting of testNavigateToProfileScreen method");

		try {
			tutorConversationPage.clickOnChatTitle();

			Assert.assertEquals(tutorConversationPage.getInfoTxt(), expectedAssertionsProp.getProperty(INFO_TXT));

			tutorConversationPage.clickOnChatsIcon();

			Assert.assertEquals(tutorConversationPage.getChatsTitleTxt(),
					expectedAssertionsProp.getProperty(STUDENT_NAME_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Tutor can able to navigate to person's profile screen : "
					+ e.getMessage());
			logger.error("Error occured while testing Tutor can able to navigate to person's profile screen ", e);
		}

		logger.info("Ending of testNavigateToProfileScreen method");
	}

	@Test(priority = 15, description = "Verify Setting profile By Student end")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Setting profile By Student end")
	@Story("Verify Setting profile By Student end")
	public void testSetProfileByStudent() {
		logger.info("Starting of testSetProfileByStudent method");

		try {
			studentChatLogoutPage.clickOnMenuBar();
			studentChatsPage.clickOnEditProfilePicture();
			studentChatsPage.clickOnUploadPhoto();
			studentChatsPage.clickOnMedia();
			studentChatsPage.selectPhoto();

			String uploadedSuccessfullyTxt = studentChatsPage.getToastMessage();
			Assert.assertEquals(uploadedSuccessfullyTxt,
					expectedAssertionsProp.getProperty(Constants.PROFILE_UPLOADED_SUCCESSFULL_TXT));
			studentConversationPage.clickOnNavigateUp();

		} catch (Exception e) {
			logger.error("Error occured while testing Set Profile By Student", e);
		}

		logger.info("Ending of testSetProfileByStudent method");
	}

	@Test(priority = 16, description = "Verify that time/date for chats is in decending order on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that time/date for chats is in decending order on LHS")
	@Story("Verify that time/date for chats is in decending order on LHS")
	public void testDayStatusInDescendingOrderInMessagesListByStudentEnd() {
		logger.info("Starting of testDayStatusInDescendingOrderInMessagesListByStudentEnd method");

		try {

			Assert.assertTrue(studentConversationPage.getDescendingOrderDayStatusOfLHSTxt()
					.equals(studentConversationPage.getDescendingOrder()));

		} catch (Exception e) {
			// Assert.fail("Exception occured while testing that time/date for chats is in
			// decending order on LHS\" : "
			// + e.getMessage());
			logger.error("Error occured while testing that time/date for chats is in decending order on LHS", e);
		}

		logger.info("Ending of testDayStatusInDescendingOrderInMessagesListByStudentEnd method");
	}

	@Test(priority = 17, description = "Verify for Tutor Is With Active GreenColor Displayed in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify for Tutor Is With Active Green Color Displayed in Chat Page")
	@Story("Verify for Tutor Is With Active Green Color Displayed in Chat page")
	public void testTutorWithActiveItemGreenDotByStudent() {
		logger.info("Starting of testTutorWithActiveItemGreenDotByStudent method");

		try {
			studentChatsPage.setUserNameInBatchsPage(testDataProp.getProperty(Constants.SEARCH_FOR_TUTOR));

			Assert.assertTrue(studentChatsPage.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Tutor With Active Item Greed Dot By Student: " + e.getMessage());
			logger.error("Error occured while testing Tutor With Active Item Greed Dot By Student", e);
		}

		logger.info("Ending of testTutorWithActiveItemGreenDotByStudent method");
	}

	@Test(priority = 18, description = "Verify that how much time is it taking to send a message from Tutor to Student ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from Tutor to Student")
	@Story("Verify that how much time is it taking to send a message from Tutor to Student")
	public void testConversationTimePeriodForTutorToStudent() {
		logger.info("Starting of testConversationTimePeriodForTutorToStudent method");

		try {
			super.testSendMessage(tutorChatsPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(tutorChatsPage);
			Long SystemTimeAtTutorEnd = super.getConversationTimePeriod();
			// student end able to open tu
			super.testChatsTab(studentLoginPage);
			studentConversationPage.clickOnSpecificTutorMessageCard();

			String[] lastMessageSentTime = tutorConversationPage.getLastMessageSentTimeStampTxt().split("\\s");
			String[] lastMessageRecievedTime = studentConversationPage.getLastMessageRecievedTimeStampTxt()
					.split("\\s");

			Assert.assertEquals(lastMessageSentTime[0], lastMessageRecievedTime[0]);

			Long SystemTimeAtStudentEnd = super.getConversationTimePeriod();
			Long TimeDifference = (SystemTimeAtTutorEnd - SystemTimeAtStudentEnd);
			logger.debug(TimeDifference);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing how much time is it taking to send a message from Tutor to Student\" : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message from Tutor to Student",
					e);
		}

		logger.info("Ending of testConversationTimePeriodForTutorToStudent method");
	}

	@Test(priority = 19, description = "Verify clicking on profile name should not navigate to profile screen ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify clicking on  profile name should not navigate to profile screen ")
	@Story("Verify clicking on  profile name should not navigate to profile screen ")
	public void testProfileNameAtStudentEnd() {
		logger.info("Starting of testProfileNameAtStudentEnd method");

		try {
			Assert.assertFalse(studentChatsPage.isSelectedHeaderName());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing clicking on  profile name should not navigate to profile screen  : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing clicking on  profile name should not navigate to profile screen  ", e);
		}

		logger.info("Ending of testProfileNameAtStudentEnd method");
	}

	@Test(priority = 20, description = "Verify Select With Twenty Different Images")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Twenty Different Images")
	@Story("Verify Select With Twenty Different Images")
	public void testSelectWithTwentyDifferentImagesByStudent() {
		logger.info("Starting of testSelectWithTwentyDifferentImagesByStudent method");

		try {
			super.testSelectAttachment(studentChatsPage);
			// super.testAllowPermission(studentChatsPage);
			studentChatsPage.clickOnMedia();
			studentChatsPage.selectMultipleImages();

			// Assertion for Selected Image
			super.testSelectedImageTextIsDisplayed(studentChatsPage,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_MULTIPLE_IMAGES));

			super.testUploadImage(studentChatsPage);

			// Asserting for get back to normal chat
			super.testHeaderNameIsDisplayed(studentChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Twenty Different Images : " + e.getMessage());
			logger.error("Error occured while testing Select With Twenty Different Images", e);
		}

		logger.info("Ending of testSelectWithTwentyDifferentImagesByStudent method");
	}

	@Test(priority = 21, description = "Verify how long a chat can be saved at Student end")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify how long a chat can be saved at Student end")
	@Story("Verify how long a chat can be saved at Student end")
	public void testHowLongChatSavedAtStudentEnd() {
		logger.info("Starting of testHowLongChatSavedAtStudentEnd method");

		try {
			super.testHowlongChatSaved(studentConversationPage);
			logger.debug("Last chat was on :" + testHowlongChatSaved(studentConversationPage) + "Done");

			Assert.assertTrue(studentConversationPage.isDisplayedLongChatDay());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing how long a chat saved\" : " + e.getMessage());
			logger.error("Error occured while testing how long a chat saved", e);
		}

		logger.info("Ending of testHowLongChatSavedAtStudentEnd method");

	}

	@Test(priority = 22, description = "Verify that how much time is it taking to send a message from Student to Tutor")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from Student to Tutor")
	@Story("Verify that how much time is it taking to send a message from Student to Tutor")
	public void testConversationTimePeriodForStudentToTutor() {
		logger.info("Starting of testConversationTimePeriodForStudentToTutor method");

		try {
			super.testSendMessage(studentChatsPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(studentChatsPage);
			Long SystemTimeAtTutorEnd = super.getConversationTimePeriod();
			String[] lastMessageSentTime = studentConversationPage.getLastMessageSentTimeStampTxt().split("\\s");
			String[] lastMessageRecievedTime = tutorConversationPage.getLastMessageRecievedTimeStampTxt().split("\\s");

			Assert.assertEquals(lastMessageSentTime[0], lastMessageRecievedTime[0]);

			Long SystemTimeAtStudentEnd = super.getConversationTimePeriod();
			Long TimeDifference = (SystemTimeAtTutorEnd - SystemTimeAtStudentEnd);
			logger.debug(TimeDifference);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing how much time is it taking to send a message from Student to Tutor\" : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message from Student to Tutor",
					e);
		}

		logger.info("Ending of testConversationTimePeriodForStudentToTutor method");
	}

	@Test(priority = 23, description = "Verify Sent Message Timestamp with Message card Timestamp")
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

	@Test(priority = 24, description = "Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Story("Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	public void testStatusOfChatWithDateAInMessagesListAtTutorEnd() {
		logger.info("Starting of testStatusOfChatWithDateAInMessagesListAtTutorEnd method");

		try {
			tutorConversationPage.clickOnRecepientLHSDateTxt();

			Assert.assertEquals(tutorConversationPage.getDateTxt(), tutorConversationPage.getDayTxt());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS",
					e);
		}

		logger.info("Ending of testStatusOfChatWithDateAInMessagesListAtTutorEnd method");
	}

	@Test(priority = 25, description = "Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Story("Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	public void testStatusOfChatWithDateAInMessagesListAtStudentEnd() {
		logger.info("Starting of testStatusOfChatWithDateAInMessagesListAtStudentEnd method");

		try {
			studentConversationPage.clickOnRecepientLHSDateTxt();

			Assert.assertEquals(studentConversationPage.getDateTxt(), studentConversationPage.getDayTxt());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS",
					e);
		}

		logger.info("Ending of testStatusOfChatWithDateAInMessagesListAtStudentEnd method");
	}

	@Parameters({ "udid1" })
	@Test(priority = 26, description = "Verify Student can able to send message in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to send message in Chat Page")
	@Story("Verify Send Message By Student")
	public void testSendMessageByStudent(String udid1) {
		logger.info("Starting of testSendMessageByStudent method");

		try {
			quitMobileDriver(udid1);
			studentConversationPage.clickOnSpecificTutorMessageCard();
			super.testSendMessage(studentChatsPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(studentChatsPage);

			Assert.assertEquals(studentConversationPage.getTxtSentMessage(),
					testDataProp.getProperty(SEND_TEXT_MESSAGE));
			Assert.assertEquals(studentConversationPage.getLastMessageSentTimeStampTxt(),
					studentConversationPage.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Student : " + e.getMessage());
			logger.error("Error occured while testing Send Message By Student", e);
		}

		logger.info("Ending of testSendMessageByStudent method");
	}

	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1" })
	@Test(priority = 27, description = "Verify Student are waiting for you in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student are waiting for you in Chat Page")
	@Story("Verify Student are waiting for you in Chat Page")
	public void testStudentsAreWaitingForYouAtTutorEnd(String otp, String deviceName1, String udid1,
			String platformName1, String platformVersion1) {
		logger.info("Starting of testStudentsAreWaitingForYouAtTutorEnd method");
		try {
			MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
					platformVersion1);
			this.initMobileDriver(mobileConfigurationVO1);
			this.tutorLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
			this.tutorConversationPage = new TutorConversationPage(this.getMobileDriver(udid1));
			this.tutorChatsPage = new ChatsPage(this.getMobileDriver(udid1));
			this.tutorLoginPage.loginToClassplusUsingMobileNumber(TUTOR_MOBILE_NUMBER, otp);
//close
			tutorChatsPage.clickOnCloseButton();
			tutorChatsPage.clickOnChatsTab();

			// Assertion for Students are waiting for you header
			Assert.assertTrue(tutorConversationPage.getUnseenHeaderTxt());

			// Assertion for Students are waiting for you header
			Assert.assertEquals(tutorConversationPage.getWaitingStudentTxt(),
					expectedAssertionsProp.getProperty(STUDENT_NAME_TXT));

			tutorConversationPage.clickOnWaitingStudent();

			super.testSendMessage(tutorLoginPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(tutorLoginPage);

			Assert.assertEquals(studentConversationPage.getTxtSentMessage(),
					testDataProp.getProperty(SEND_TEXT_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Student are waiting for you in Chat Page.: " + e.getMessage());
			logger.error("Error occured while testing Student are waiting for you in Chat Page ", e);
		}

		logger.info("Ending of testStudentsAreWaitingForYouAtTutorEnd method");
	}

	@Test(priority = 28, description = "Verify that how many number of words or characters can be send at a time.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify that how many number of words or characters can be send at a time.")
	@Story("Verify that how many number of words or characters can be send at a time.")
	public void testNumberOfCharactersWhileSendingMessageByTutor() {
		logger.info("Starting of testNumberOfCharactersWhileSendingMessageByTutor method");

		try {
			// Tutor sent message to Faculty
			super.testSendMessage(tutorLoginPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			// Assert for text
			Assert.assertEquals(tutorLoginPage.getTxtSentMessage(), testDataProp.getProperty(SEND_TEXT_MESSAGE));
			// Assert for no of characters
			Assert.assertEquals(tutorLoginPage.getTxtSentMessage().length(),
					tutorLoginPage.getNoOfCharacters(testDataProp.getProperty(SEND_TEXT_MESSAGE)));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that how many number of words or characters can be send at a time.: "
							+ e.getMessage());
			logger.error(
					"Error occured while testingVerify that how many number of words or characters can be send at a time.",
					e);
		}

		logger.info("Ending of testNumberOfCharactersWhileSendingMessageByTutor method");
	}

	@Test(priority = 29, description = "Verify that how many number of words or characters can be send at a time.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify that how many number of words or characters can be send at a time.")
	@Story("Verify that how many number of words or characters can be send at a time.")
	public void testNumberOfCharactersWhileSendingMessageByStudent() {
		logger.info("Starting of testNumberOfCharactersWhileSendingMessageByStudent method");

		try {
			// Tutor sent message to Faculty
			super.testSendMessage(studentLoginPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			// Assert for text
			Assert.assertEquals(studentLoginPage.getTxtSentMessage(), testDataProp.getProperty(SEND_TEXT_MESSAGE));
			// Assert for no of characters
			Assert.assertEquals(studentLoginPage.getTxtSentMessage().length(),
					studentLoginPage.getNoOfCharacters(testDataProp.getProperty(SEND_TEXT_MESSAGE)));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that how many number of words or characters can be send at a time.: "
							+ e.getMessage());
			logger.error(
					"Error occured while testingVerify that how many number of words or characters can be send at a time.",
					e);
		}

		logger.info("Ending of testNumberOfCharactersWhileSendingMessageByStudent method");
	}

	@Test(priority = 30, description = "Verify Tutor Can Send HyperLink URL Or Not", dataProvider = "testDataForChatBox")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Tutor Can Send HyperLink URL Or Not")
	@Story("Verify Tutor Can Send HyperLink URL Or Not,  ")
	public void testSendMessageWithDifferentDataInChatBoxByTutor(String testDataForChatBox) {
		logger.info("Starting of testSendMessageWithDifferentDataInChatBoxByParent method");

		try {
			super.testSendMessage(tutorLoginPage, testDataForChatBox);
			super.testSendButton(tutorLoginPage);

			super.testValidateSendMessage(tutorLoginPage, testDataForChatBox);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing with different data sent  By Parent : " + e.getMessage());
			logger.error("Error occured while testing with different data sent By Parent", e);
		}

		logger.info("Ending of testSendMessageWithDifferentDataInChatBoxByParent method");
	}

//	@Test(priority = 31, description = "Verify Send Blank Space Message in Chat Box")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Box")
	@Story("Verify Sending Blank Space Message")
	public void testSendBlankSpaceMessageByStudent() {
		logger.info("Starting of testSendBlankSpaceMessageByStudent method");

		try {
			super.testSendMessage(studentConversationPage, testDataProp.getProperty(SEARCH_QUERY_WITH_BLANK_SPACE));
			super.testSendButton(studentConversationPage);

			Assert.assertNotEquals(studentConversationPage.getLastMessageSentTimeStampTxt(),
					studentConversationPage.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Sending Blank Space as message : " + e.getMessage());
			logger.error("Error occured while testing Sending Blank Space as message", e);
		}

		logger.info("Ending of testSendBlankSpaceMessageByStudent method");
	}

	@Test(priority = 32, description = "Verify Student Can Send HyperLink URL Or Not", dataProvider = "testDataForChatBox")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Student Can Send HyperLink URL Or Not")
	@Story("Verify Student Can Send HyperLink URL Or Not,  ")
	public void testSendMessageWithDifferentDataInChatBoxByStudent(String testDataForChatBox) {
		logger.info("Starting of testSendMessageWithDifferentDataInChatBoxByStudent method");

		try {
			super.testSendMessage(studentLoginPage, testDataForChatBox);
			super.testSendButton(studentLoginPage);

			super.testValidateSendMessage(studentLoginPage, testDataForChatBox);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing with different data sent  By Student : " + e.getMessage());
			logger.error("Error occured while testing with different data sent By Student", e);
		}

		logger.info("Ending of testSendMessageWithDifferentDataInChatBoxByStudent method");
	}

	@Test(priority = 33, description = "Verify Send Blank Space Message in Chat Box")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Box")
	@Story("Verify Sending Blank Space Message")
	public void testSendBlankSpaceMessageByTutor() {
		logger.info("Starting of testSendBlankSpaceMessageByTutor method");

		try {
			tutorLoginPage.setWriteSomethingHere(testDataProp.getProperty(SEARCH_QUERY_WITH_BLANK_SPACE));
			super.testSendButton(tutorLoginPage);

			Assert.assertNotEquals(tutorLoginPage.getLastMessageSentTimeStampTxt(), tutorLoginPage.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Sending Blank Space as message : " + e.getMessage());
			logger.error("Error occured while testing Sending Blank Space as message", e);
		}

		logger.info("Ending of testSendBlankSpaceMessageByTutor method");
	}

	@Test(priority = 34, description = "Verify Chat History When Application Is Closed By Tutor")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Chat History When Application Is Closed By Tutor")
	@Story("Verify Chat History When Application Is Closed By Tutor")
	public void testChatHistoryWhenApplicationIsClosedByTutor(String udid1, String otp) {
		logger.info("Starting of testChatHistoryWhenApplicationIsClosedByTutor method");

		try {
			Assert.assertTrue(tutorChatsPage.isDisplayedLongChatDay());

			quitMobileDriver(udid1);
			this.tutorLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
			this.tutorLoginPage.loginToClassplusUsingMobileNumber(TUTOR_MOBILE_NUMBER, otp);

			tutorChatsPage.clickOnChatsTab();
			tutorConversationPage.setSearchForStudent(testDataProp.getProperty(SEARCH_FOR_STUDENT));

			super.testHowlongChatSaved(tutorChatsPage);
			logger.debug("Last chat was on :" + testHowlongChatSaved(tutorChatsPage) + "Done");

			Assert.assertTrue(tutorChatsPage.isDisplayedLongChatDay());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Send Message With Time Stamp\" : " + e.getMessage());
			logger.error("Error occured while testing Validate Send Message With Time Stamp", e);
		}

		logger.info("Ending of testChatHistoryWhenApplicationIsClosedByTutor method");
	}

	@Test(priority = 35, description = "Verify Tutor can able to Clear Conversation in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Clear Conversation in Chat Page.")
	@Story(" Verify Clear Conversation At Tutor End.")
	public void testClearConversationTutorEnd() {
		logger.info("Starting of testClearConversationTutorEnd method");

		try {
			super.testClearConversation(tutorChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Clear Conversation Tutor End", e);
		}

		logger.info("Ending of testClearConversationTutorEnd method");
	}

	@Test(priority = 36, description = "Verify Tutor can able to Report Conversation in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Tutor can able to Report Conversation in  Chat Page")
	@Story("Verify Report Conversation At Tutor End")
	public void testReportConversationTutorEnd() {
		logger.info("Starting of testReportConversationTutorEnd method");

		try {
			super.testReportConversation(tutorChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Repor tConversation Tutor End", e);
		}

		logger.info("Ending of testReportConversationTutorEnd method");
	}

	@Test(priority = 37, description = "Verify Tutor can able to Mute Conversation for a Student Created Group", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Mute Conversation for a Student Created Group")
	@Story("Verify Mute and Unmute Conversation for Student Created Group By Tutor")
	public void testMuteOrUnmuteConversationByTutor() {
		logger.info("Starting of testMuteOrUnmuteConversationByTutor method");

		try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			super.testMuteAndUnmuteConversation(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By Tutor", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByTutor method");
	}

	@Test(priority = 38, description = "Verify Tutor can able to TurnOffReplies for a Student Conversation", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOffReplies for a Student Conversation")
	@Story("Verify TurnOffReplies")
	public void testTurnOnOffReplies() {
		logger.info("Starting of testTurnOnOffReplies method");

		try {
			// tutorConversationPage.clickOnSpecificStudentMessageCard();
			tutorConversationPage.clickOnMenuVerticalIcon();
			super.testTurnOnOffReplies(tutorChatsPage, studentChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing TurnOffReplies", e);
		}

		logger.info("Ending of testTurnOnOffReplies method");
	}
	
	@Test(priority = 39, description = "Verify Student can able to Mute Conversation", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Mute Conversation")
	@Story("Verify Mute Conversation At Student End")
	public void testMuteConversationAtStudentEnd() {
		logger.info("Starting of testMuteConversationAtStudentEnd method");

		try {
			// studentConversationPage.clickOnSpecificTutorMessageCard();
			studentConversationPage.clickOnMenuVerticalIcon();
			super.testMuteAndUnmuteConversation(studentChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Mute Conversation At Student End", e);
		}

		logger.info("Ending of testMuteConversationAtStudentEnd method");
	}

	@Test(priority = 40, description = "Verify Tutor can able to Chat with the existing user")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Chat with the existing user")
	@Story("Verify Search For Existing User")
	public void testSearchForExistingUser() {
		logger.info("Starting of testSearchForExistingUser method");

		try {
			tutorConversationPage.clickOnSearchUserInChatPage(testDataProp.getProperty(SEARCH_FOR_STUDENT));
			tutorConversationPage.clickOnSpecificStudentMessageCard();

			assertTrue(this.tutorConversationPage.getTxtChatsTitle());

		} catch (Exception e) {
			logger.error("Error occured while testing Search For Existing User", e);
		}

		logger.info("Ending of testSearchForExistingUser method");
	}

	@Test(priority = 41, description = "Verify Tutor can able to copy a message in a chat body", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to copy a message in a chat body")
	@Story("Verify Copy Message")
	public void testCopyMessageByTutor() {
		logger.info("Starting of testCopyMessageByTutor method");

		try {
			super.testCopyMessage(tutorChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Copy Message", e);
		}

		logger.info("Ending of testCopyMessageByTutor method");
	}

	@Test(priority = 42, description = "Verify Tutor can able to delete single message in a chat body", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to delete single message in a chat body")
	@Story("Verify Delete Single Message")
	public void testDeleteSingleMessageByTutor() {
		logger.info("Starting of testDeleteSingleMessageByTutor method");

		try {
			super.testDeleteSingleMessage(tutorChatsPage);
			// tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			logger.error("Error occured while testing Delete Single Message", e);
		}

		logger.info("Ending of testDeleteSingleMessageByTutor method");
	}

	@Test(priority = 43, description = "Verify Student can able to Report Conversation", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Report Conversation")
	@Story("Verify Report Conversation Student End")
	public void testReportConversationStudentEnd() {
		logger.info("Starting of testReportConversationStudentEnd method");

		try {
			super.testReportConversation(studentChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Report Conversation Student End", e);
		}

		logger.info("Ending of testReportConversationStudentEnd method");
	}

	@Test(priority = 44, description = "Verify Student can able to Clear Conversation", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Clear Conversation")
	@Story("Verify Clear Conversation Student End")
	public void testClearConversationStudentEnd() {
		logger.info("Starting of testClearConversationStudentEnd method");

		try {
			super.testClearConversation(studentChatsPage);

			// studentConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			logger.error("Error occured while testing Clear Conversation Student End", e);
		}

		logger.info("Ending of testClearConversationStudentEnd method");
	}
	
	@Test(priority = 13, description = "Verify Tutor can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By Tutor.")
	public void testAttachDocumentFileByTutor() {
		logger.info("Starting of testAttachDocumentFileByTutor method");

		try {
			tutorChatsPage.clickOnAttachment();
			tutorChatsPage.clickOnDocument();
			tutorChatsPage.clickOnEnablePermissionsAcceptButton();
			tutorChatsPage.clickOnWhileUsingThisAppButton();
			tutorChatsPage.clickOnStaggingClassplusAllowButton();
			tutorChatsPage.setDocument();

			Assert.assertEquals(this.tutorChatsPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Tutor", e);
		}

		logger.info("Ending of testAttachDocumentFileByTutor method");
	}

	@Test(priority = 14, description = "Verify Student can able to view Document in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify student can able to view Document in Chat Page.")
	@Story(" Verify Viewing the Document File By Student.")
	public void testViewDocumentFileByStudent() {
		logger.info("Starting of testViewDocumentFileByStudent method");

		try {
			Assert.assertTrue(studentChatsPage.isDisplayedDownloadButton());

			studentChatsPage.clickOnDownloadIcon();
			studentChatsPage.clickOnEnablePermissionsAcceptButton();
			studentChatsPage.clickOnStaggingClassplusAllowButton();
			studentChatsPage.clickOnDocumentFile();

			Assert.assertTrue(studentChatsPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutor: " + e.getMessage());
			logger.error("Error occured while testing View Document File By Student", e);
		}

		logger.info("Ending of testViewDocumentFileByStudent method");
	}

	@Test(priority = 15, description = "Verify Student can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By Student.")
	public void testAttachDocumentFileByStudent() {
		logger.info("Starting of testAttachDocumentFileByStudent method");

		try {
			studentChatsPage.clickOnAttachment();
			studentChatsPage.clickOnDocument();
			studentChatsPage.clickOnEnablePermissionsAcceptButton();
			studentChatsPage.clickOnWhileUsingThisAppButton();
			studentChatsPage.clickOnStaggingClassplusAllowButton();
			studentChatsPage.setDocument();

			Assert.assertEquals(this.studentChatsPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Student: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Student", e);
		}

		logger.info("Ending of testAttachDocumentFileByStudent method");
	}

	@Test(priority = 16, description = "Verify Tutor can able to view Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Document in Chat Page.")
	@Story(" Verify Viewing the  Document File By Tutor.")
	public void testViewDocumentFileByTutor() {
		logger.info("Starting of testViewDocumentFileByTutor method");

		try {
			Assert.assertTrue(tutorChatsPage.isDisplayedDownloadButton());

			tutorChatsPage.clickOnDownloadIcon();
			tutorChatsPage.clickOnEnablePermissionsAcceptButton();
			tutorChatsPage.clickOnStaggingClassplusAllowButton();
			tutorChatsPage.clickOnDocumentFile();
			
			Assert.assertTrue(tutorChatsPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutor: " + e.getMessage());
			logger.error("Error occured while testing View Document File By Tutor", e);
		}

		logger.info("Ending of testViewDocumentFileByTutor method");
	}


	@Test(priority = 45, description = "Verify Tutor can able to Navigate from BatchProfileChat for Student Conversation", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Navigate from BatchProfileChat for Student Conversation")
	@Story("Verify Tutor Batch Navigation Student Profile Chat.")
	public void testTutorBatchNavigationStudentProfileChat() {
		logger.info("Starting of testTutorBatchNavigationStudentProfileChat method");

		try {
			tutorConversationPage.clickOnBatchesIcon();
			tutorConversationPage.setBatchName(testDataProp.getProperty(SEARCH_FOR_BATCH));
			tutorConversationPage.clickOnSpecificBatch();
			tutorConversationPage.clickOnStudentsTab();
			tutorConversationPage.clickOnStudentProfile();
			tutorConversationPage.clickOnChatIconInProfile();

			assertTrue(this.tutorConversationPage.getTxtChatsTitle());

			tutorConversationPage.setWriteSomethingHere(testDataProp.getProperty(SEND_TEXT_MESSAGE));
			tutorConversationPage.backToHome();

		} catch (Exception e) {
			logger.error("Error occured while testing Tutor Batch Navigation Student Profile Chat", e);
		}

		logger.info("Ending of testTutorBatchNavigationStudentProfileChat method");
	}

	@Test(priority = 46, description = "Verify Student can able to Navigate from Assignment to Talk To Tutor", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to Navigate from Assignment to Talk To Tutor")
	@Story("Verify Student Batch Navigation Talk To Tutor Chat")
	public void testStudentBatchNavigationTalkToTutorChat() {
		logger.info("Starting of testStudentBatchNavigationTalkToTutorChat method");

		try {
			studentConversationPage.clickOnBatchesTab();
			studentConversationPage.setBatchName(testDataProp.getProperty(SEARCH_FOR_BATCH));
			studentConversationPage.clickOnSpecificBatch();
			studentConversationPage.clickOnAssignmentTab();
			studentConversationPage.clickOnAssignment();
			studentConversationPage.clickOnTalkToTutor();

			assertTrue(this.studentConversationPage.getTxtChatsTitle());

			studentConversationPage.setWriteSomethingHere(testDataProp.getProperty(SEND_TEXT_MESSAGE));
			studentConversationPage.backToHome();
			studentConversationPage.clickOnChatsTab();
			studentConversationPage.clickOnSpecificTutorMessageCard();

		} catch (Exception e) {
			logger.error("Error occured while testing Student Batch Navigation Talk To Tutor Chat", e);
		}

		logger.info("Ending of testStudentBatchNavigationTalkToTutorChat method");
	}

	@Test(priority = 47, description = "Verify Tutor can able to Delete Conversation", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Delete Conversation")
	@Story("Verify Delete Conversation.")
	public void testDeleteConversation() {
		logger.info("Starting of testDeleteConversation method");

		try {
			super.testDeleteConversation(tutorConversationPage,studentConversationPage);

		} catch (Exception e) {
			logger.error("Error occured while Delete conversation", e);
		}

		logger.info("Ending of testDeleteConversation method");
	}

	@AfterClass
	@Parameters({ "udid1", "udid2" })
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method in BiDirectionalTutorToStudentConversationTest");

		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);
		} catch (Exception e) {
			logger.error("Error occured while quitDriver", e);
		}

		logger.info("Ending of quitDriver method in BiDirectionalTutorToStudentConversationTest");
	}
}
