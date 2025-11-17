package com.classplusapp.mobile.chat.tests.tutor;

import static com.classplusapp.mobile.chat.util.Constants.*;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.login.ChatLogoutPage;
import com.classplusapp.mobile.chat.pages.parent.ParentConversationPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorConversationPage;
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
@Feature("Tutor to Parent Conversation")
public class BiDirectionalTutorToParentConversationTest extends CommonChatConversationTest {
	public static final Logger logger = Logger.getLogger(BiDirectionalTutorToParentConversationTest.class.getName());

	private TutorConversationPage tutorConversationPage = null;
	private ParentConversationPage parentConversationPage = null;
	private ChatLoginPage tutorLoginPage, parentLoginPage = null;
	private ChatLogoutPage chatLogoutPage = null;

	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2",
			"platformName2", "platformVersion2" })
	public void initTutorToParentConversationClass(String otp, String deviceName1, String udid1, String platformName1,
			String platformVersion1, String deviceName2, String udid2, String platformName2, String platformVersion2)
			throws Exception {
		logger.info(
				"Starting of initTutorToStudentConversationClass method in BiDirectionalTutorToParentConversationTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);

		this.tutorLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.tutorLoginPage.loginToClassplusUsingMobileNumber(TUTOR_MOBILE_NUMBER, otp);

		this.initMobileDriver(mobileConfigurationVO2);

		this.parentLoginPage = new ChatLoginPage(this.getMobileDriver(udid2));
		this.parentLoginPage.loginToClassplusUsingMobileNumber(PARENT_MOBILE_NUBMER, otp);
		this.chatLogoutPage = new ChatLogoutPage(this.getMobileDriver(udid2));

		this.tutorConversationPage = new TutorConversationPage(this.getMobileDriver(udid1));
		this.parentConversationPage = new ParentConversationPage(this.getMobileDriver(udid2));

		logger.info(
				"Ending of initTutorToStudentConversationClass method in BiDirectionalTutorToParentConversationTest");
	}

	@Test(priority = 1, description = "Verify Setting the Profile by Tutor")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Setting the Profile by Tutor")
	@Story("Verify Setting the Profile by Tutor")
	public void testSetProfileByParent() {
		logger.info("Starting of testSetProfileByParent method");

		try {
			chatLogoutPage.clickOnMenuBar();
			parentConversationPage.clickOnEditProfile();
			parentConversationPage.clickOnEditProfilePicture();
			parentConversationPage.clickOnUploadPhoto();
			parentConversationPage.clickOnEnablePermissionsAcceptButton();
			parentConversationPage.clickOnWhileUsingThisAppButton();
			parentConversationPage.clickOnStaggingClassplusAllowButton();
			parentConversationPage.clickOnMedia();
			parentConversationPage.selectPhoto();

			String uploadedSuccessfullyTxt = parentConversationPage.getToastMessage();
			Assert.assertEquals(uploadedSuccessfullyTxt,
					expectedAssertionsProp.getProperty(Constants.PROFILE_UPLOADED_SUCCESSFULL_TXT));

			parentConversationPage.clickOnNavigateUp();

		} catch (Exception e) {
			logger.error("Error occured while testing Set Profile By Parent", e);
		}

		logger.info("Ending of testSetProfileByParent method");
	}

	@Test(priority = 2, description = "Verify Chats in Home Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.")
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChatsForTutorAndParent() {
		logger.info("Starting of testBottomNavigationChatsForTutorAndParent method");

		try {
			tutorConversationPage.clickOnCloseButton();
			super.testChatsTab(tutorConversationPage);
			super.testChatsTab(parentConversationPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats method", e);
		}

		logger.info("Ending of testBottomNavigationChatsForTutorAndParent method");
	}

	@Test(priority = 3, description = "Verify that time/date for chats is in decending order on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that time/date for chats is in decending order on LHS")
	@Story("Verify that time/date for chats is in decending order on LHS")
	public void testDayStatusInDescendingOrderInMessagesListByParentEnd() {
		logger.info("Starting of testDayStatusInDescendingOrderInMessagesListByParentEnd method");

		try {
			Assert.assertTrue(parentConversationPage.getDescendingOrderDayStatusOfLHSTxt()
					.equals(parentConversationPage.getDescendingOrder()));

		} catch (Exception e) {
			// Assert.fail("Exception occured while testing that time/date for chats is in
			// decending order on LHS\" : "
			// + e.getMessage());
			logger.error("Error occured while testing that time/date for chats is in decending order on LHS", e);
		}

		logger.info("Ending of testDayStatusInDescendingOrderInMessagesListByParentEnd method");
	}

	@Test(priority = 4, description = "Verify Start a Conversation in More Options", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a Conversation in More Options")
	@Story("Verify Start a Conversation")
	public void testStartConversationt() {
		logger.info("Starting of testStartConversationt method");

		try {
			tutorConversationPage.clickOnMoreOptionsFAB();
			tutorConversationPage.clickOnStartConversation();

			// Assertion for label Chats in Home Page
			String lblSelectRecipient = tutorConversationPage.getLblSelectRecepientText();
			Assert.assertEquals(lblSelectRecipient,
					expectedAssertionsProp.getProperty(Constants.SELECT_RECEPIENT_IN_START_CONVERSATION_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Start Conversationt : " + e.getMessage());
			logger.error("Error occured while testing Start Conversationt", e);
		}

		logger.info("Ending of testStartConversationt method");
	}

	@Test(priority = 5, description = "Verify Tutor can able to apply filters for a Specific Parent", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to apply filters for a Specific Parent")
	@Story("Verify Tutor can able to apply filters for a Specific Parent")
	public void testFilters() {
		logger.info("Starting of testFilters method");

		try {
			tutorConversationPage.clickOnFiltersIcon();
			tutorConversationPage.chkSelectParentRecipient();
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

	@Test(priority = 6, description = "Verify Tutor can able to send message in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send message in Chat Page")
	@Story("Verify Send Message By Tutor")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			tutorConversationPage.setSearchForParent(testDataProp.getProperty(Constants.SEARCH_FOR_PARENT));
			super.testSendMessage(tutorConversationPage, testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			super.testSendButton(tutorConversationPage);

		} catch (Exception e) {
			// Assert.fail("Exception occured while testing Send Message By Tutor : " +
			// e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor ", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@Test(priority = 7, description = "Verify for Tutor Is With Active GreenColor Displayed in Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify for Tutor Is With Active Green Color Displayed in Chat Page")
	@Story("Verify for Tutor Is With Active Green Color Displayed in Chat page")
	public void testTutorWithActiveItemGreenDotByParent() {
		logger.info("Starting of testTutorWithActiveItemGreenDotByParent method");

		try {
			// super.testChatsTab(parentLoginPage);
			parentConversationPage.setUserNameInBatchsPage(testDataProp.getProperty(Constants.SEARCH_FOR_TUTOR));

			Assert.assertTrue(parentConversationPage.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Tutor With Active Item Greed Dot By Parent: " + e.getMessage());
			logger.error("Error occured while testing Tutor With Active Item Greed Dot By Parent", e);
		}

		logger.info("Ending of testTutorWithActiveItemGreenDotByParent method");
	}

	@Test(priority = 8, description = "Verify Parent can able to send message and timestamp in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Parent can able to send message and timestamp in Chat Page")
	@Story("Verify Send Message and Timestamp By Parent")
	public void testSendMessageAndTimeStampByParent() {
		logger.info("Starting of testSendMessageAndTimeStampByParent method");

		try {
			parentConversationPage.clickOnSpecificTutorMessageCard();
			super.testSendMessage(parentConversationPage, testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			super.testSendButton(parentConversationPage);

			Assert.assertEquals(parentConversationPage.getTxtSentMessage(),
					testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));

			Assert.assertEquals(parentConversationPage.getLastMessageSentTimeStampTxt(),
					parentConversationPage.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Parent : " + e.getMessage());
			logger.error("Error occured while testing Send Message By Parent", e);
		}

		logger.info("Ending of testSendMessageAndTimeStampByParent method");
	}

	@Test(priority = 9, description = "Verify that how much time is it taking to send a message from Tutor to Parent ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from Tutor to Parent")
	@Story("Verify that how much time is it taking to send a message from Tutor to Parent")
	public void testConversationTimePeriodForTutorToParent() {
		logger.info("Starting of testConversationTimePeriodForTutorToParent method");

		try {
			super.testSendMessage(tutorConversationPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(tutorConversationPage);
			Long SystemTimeAtTutorEnd = super.getConversationTimePeriod();
			// student end able to open tu
			// parentConversationPage.clickOnChatsTab();
			// parentConversationPage.clickOnSpecificTutorMessageCard();

			String[] lastMessageSentTime = tutorConversationPage.getLastMessageSentTimeStampTxt().split("\\s");
			String[] lastMessageRecievedTime = parentConversationPage.getLastMessageRecievedTimeStampTxt().split("\\s");

			Assert.assertEquals(lastMessageSentTime[0], lastMessageRecievedTime[0]);

			Long SystemTimeAtParentEnd = super.getConversationTimePeriod();
			Long TimeDifference = (SystemTimeAtTutorEnd - SystemTimeAtParentEnd);
			logger.debug(TimeDifference);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing how much time is it taking to send a message from Tutor to Parent : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message from Tutor to Parent",
					e);
		}

		logger.info("Ending of testConversationTimePeriodForTutorToParent method");
	}

	@Test(priority = 10, description = "Verify how long a chat can be saved at Parent end")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify how long a chat can be saved at Parent end")
	@Story("Verify how long a chat can be saved at Parent end")
	public void testHowLongChatSavedAtParentEnd() {
		logger.info("Starting of testHowLongChatSavedAtParentEnd method");

		try {
			super.testHowlongChatSaved(parentConversationPage);
			logger.debug("Last chat was on :" + testHowlongChatSaved(parentConversationPage) + "Done");

			Assert.assertTrue(parentConversationPage.isDisplayedLongChatDay());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing how long a chat saved\" : " + e.getMessage());
			logger.error("Error occured while testing how long a chat saved", e);
		}

		logger.info("Ending of testHowLongChatSavedAtParentEnd method");

	}

	@Test(priority = 11, description = "Verify Sent Message Timestamp with Message card Timestamp")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Sent Message Timestamp with Message card Timestamp")
	@Story("Verify Sent Message Timestamp with Message card Timestamp")
	public void testSentTimeStampWithMessageCardTimestampByParent() {
		logger.info("Starting of testSentTimeStampWithMessageCardTimestampByParent method");

		try {
			String lastMessageTimeStamp = parentConversationPage.getLastMessageSentTimeStampTxt();
			parentConversationPage.clickOnBtnBack();

			Assert.assertEquals(lastMessageTimeStamp, parentConversationPage.getLastMessageSentLHSTimeStampTxt());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Validate Sent Message Time Stamp With Message card Timestamp\" : "
							+ e.getMessage());
			logger.error("Error occured while testing Validate Sent Message Time Stamp With Message card Timestamp", e);
		}

		logger.info("Ending of testSentTimeStampWithMessageCardTimestampByParent method");
	}

	@Test(priority = 12, description = "Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Story("Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	public void testStatusOfChatWithDateInMessagesListAtParentEnd() {
		logger.info("Starting of testStatusOfChatWithDateInMessagesListAtParentEnd method");

		try {
			parentConversationPage.clickOnRecepientLHSDateTxt();

			Assert.assertEquals(parentConversationPage.getDateTxt(), parentConversationPage.getDayTxt());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS",
					e);
		}

		logger.info("Ending of testStatusOfChatWithDateInMessagesListAtParentEnd method");
	}

	@Test(priority = 13, description = "Verify clicking on profile name should not navigate to profile screen ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify clicking on  profile name should not navigate to profile screen ")
	@Story("Verify clicking on  profile name should not navigate to profile screen ")
	public void testProfileNameAtParentEnd() {
		logger.info("Starting of testProfileNameAtParentEnd method");

		try {
			parentConversationPage.clickOnSpecificTutorMessageCard();

			Assert.assertFalse(parentConversationPage.isSelectedHeaderName());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing clicking on  profile name should not navigate to profile screen  : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing clicking on  profile name should not navigate to profile screen  ", e);
		}

		logger.info("Ending of testProfileNameAtParentEnd method");
	}

	@Test(priority = 14, description = "Verify Delete message feature should not be available for Parents to delete a message")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Delete message feature should not be available for Parents to delete a message")
	@Story("Verify Delete message feature should not be available for Parents to delete a message")
	public void testNoDeleteSingleMessageByParent() {
		logger.info("Starting of testNoDeleteSingleMessageByParent method");

		try {
			super.testSendMessage(parentConversationPage, testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			super.testSendButton(parentConversationPage);
			parentConversationPage.selectMessageToDelete();
			parentConversationPage.clickOnMenuVerticalIcon();

			Assert.assertFalse(this.parentConversationPage.getDeleteMessageTxt());

			parentConversationPage.clickOnOutSide();
			parentConversationPage.unSelectMessage();

			Assert.assertTrue(parentConversationPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing verify Delete message feature should not be available for Parents to delete a message  : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing verify Delete message feature should not be available for Parents to delete a message ",
					e);
		}

		logger.info("Ending of testNoDeleteSingleMessageByParent method");
	}

	@Test(priority = 15, description = "Verify Three Dotted Vertical Menu Options")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Three Dotted Vertical Menu Options")
	@Story("Verify Three Dotted Vertical Menu Options")
	public void testVerticalThreeDottedMenuByParent() {
		logger.info("Starting of testVerticalThreeDottedMenuByParent method");

		try {
			parentConversationPage.clickOnMenuVerticalIcon();

			super.testLabelClearConversation(parentConversationPage);
			super.testLabelReportConversation(parentConversationPage);
			super.testLabelMuteAndUnmuteConversation(parentConversationPage);

			this.parentConversationPage.clickOnCancelButton();

			Assert.assertTrue(parentConversationPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing vertical three doted menu  : " + e.getMessage());
			logger.error("Error occured while testing vertical three doted menu ", e);
		}

		logger.info("Ending of testVerticalThreeDottedMenuByParent method");
	}

	@Test(priority = 16, description = "Verify Select With Single Image", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Single Image")
	@Story("Verify Select With Single Image")
	public void testSelectWithSingleImageByParent() {
		logger.info("Starting of testSelectWithSingleImageByParent method");

		try {
			super.testSelectAttachment(parentConversationPage);
			// super.testAllowPermission(tutorChatsPage);
			super.testSelectImageFromMedia(parentConversationPage);
			// 20/20 Selected
			// Assertion for Selected Image
			super.testSelectedImageTextIsDisplayed(parentConversationPage,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_SINGLE_IMAGE));

			super.testUploadImage(parentConversationPage);

			// Asserting for get back to normal chat
			super.testHeaderNameIsDisplayed(parentConversationPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Single Images : " + e.getMessage());
			logger.error("Error occured while testing Select With Single Images", e);
		}

		logger.info("Ending of testSelectWithSingleImageByParent method");
	}

	@Test(priority = 17, description = "Verify Parent can able to view Document in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Parent can able to view Document in Chat Page.")
	@Story(" Verify Viewing the Document File By Parent.")
	public void testViewDocumentFileByParent() {
		logger.info("Starting of testViewDocumentFileByParent method");

		try {
			tutorConversationPage.clickOnAttachment();
			tutorConversationPage.clickOnDocument();
			tutorConversationPage.setDocument();

			Assert.assertEquals(this.tutorConversationPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

			Assert.assertTrue(parentConversationPage.isDisplayedDownloadButton());

			parentConversationPage.clickOnDownloadIcon();
			parentConversationPage.clickOnDocumentFile();

			Assert.assertTrue(parentConversationPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View Document File By Parent: " + e.getMessage());
			logger.error("Error occured while testing View Document File By Parent", e);
		}

		logger.info("Ending of testViewDocumentFileByParent method");
	}

	@Test(priority = 18, description = "Verify Select With Single Image for Multiple Times")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Single Image for Multiple Times")
	@Story("Verify Select With Single Image for Multiple Times")
	public void testSelec13WithSingleImageMultipleTimesByParent() {
		logger.info("Starting of testSelectWithSingleImageMultipleTimesByParent method");

		try {
			super.testSelectSingleImageForMultipleTimes(parentConversationPage,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_SINGLE_IMAGE));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Select With Single Image for Multiple Times :" + e.getMessage());
			logger.error("Error occured while testing Select With Single Image for Multiple Times", e);
		}

		logger.info("Ending of testSelectWithSingleImageMultipleTimesByParent method");
	}

	@Test(priority = 19, description = "Verify Select With Twenty Different Images")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Twenty Different Images")
	@Story("Verify Select With Twenty Different Images")
	public void testSelectWithTwentyDifferentImagesByParent() {
		logger.info("Starting of testSelectWithTwentyDifferentImagesByParent method");

		try {
			super.testSelectAttachment(parentConversationPage);

			super.testSelectMultipleImages(parentConversationPage);

			// Assertion for Selected Image
			super.testSelectedImageTextIsDisplayed(parentConversationPage,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_MULTIPLE_IMAGES));

			super.testUploadImage(parentConversationPage);

			// Asserting for get back to normal chat
			super.testHeaderNameIsDisplayed(parentConversationPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Twenty Different Images : " + e.getMessage());
			logger.error("Error occured while testing Select With Twenty Different Images", e);
		}

		logger.info("Ending of testSelectWithTwentyDifferentImagesByParent method");
	}

	@Test(priority = 20, description = "Verify Parent can able to send Document in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By Parent.")
	public void testAttachDocumentFileByParent() {
		logger.info("Starting of testAttachDocumentFileByParent method");

		try {
			parentConversationPage.clickOnAttachment();
			parentConversationPage.clickOnDocument();
			parentConversationPage.setDocument();

			Assert.assertEquals(this.parentConversationPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Parent: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Parent", e);
		}

		logger.info("Ending of testAttachDocumentFileByParent method");
	}

	@Test(priority = 21, description = "Verify that how many number of words or characters can be send at a time.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify that how many number of words or characters can be send at a time.")
	@Story("Verify that how many number of words or characters can be send at a time.")
	public void testNumberOfCharactersWhileSendingMessageByParent() {
		logger.info("Starting of testNumberOfCharactersWhileSendingMessageByParent method");

		try {
			// Tutor sent message to Faculty
			super.testSendMessage(parentConversationPage, testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			// Assert for text
			Assert.assertEquals(parentConversationPage.getTxtSentMessage(),
					testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			// Assert for no of characters
			Assert.assertEquals(parentConversationPage.getTxtSentMessage().length(),
					parentConversationPage.getNoOfCharacters(testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE)));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that how many number of words or characters can be send at a time.: "
							+ e.getMessage());
			logger.error(
					"Error occured while testingVerify that how many number of words or characters can be send at a time.",
					e);
		}

		logger.info("Ending of testNumberOfCharactersWhileSendingMessageByParent method");
	}

	@Test(priority = 22, description = "Verify Student Can Send HyperLink URL Or Not", dataProvider = "testDataForChatBox")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Student Can Send HyperLink URL Or Not")
	@Story("Verify Student Can Send HyperLink URL Or Not,  ")
	public void testSendMessageWithDifferentDataInChatBoxByParent(String testDataForChatBox) {
		logger.info("Starting of testSendMessageWithDifferentDataInChatBoxByParent method");

		try {
			super.testSendMessage(parentConversationPage, testDataForChatBox);
			super.testSendButton(parentConversationPage);

			super.testValidateSendMessage(parentConversationPage, testDataForChatBox);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing with different data sent  By Student : " + e.getMessage());
			logger.error("Error occured while testing with different data sent By Student", e);
		}

		logger.info("Ending of testSendMessageWithDifferentDataInChatBoxByParent method");
	}

	@Test(priority = 23, description = "Verify Send Blank Space Message in Chat Box")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Send Blank Space Message in Chat Box")
	@Story("Verify Sending Blank Space Message")
	public void testSendBlankSpaceMessageByParent() {
		logger.info("Starting of testSendBlankSpaceMessageByParent method");

		try {
			super.testSendMessage(parentConversationPage,
					testDataProp.getProperty(Constants.SEARCH_QUERY_WITH_BLANK_SPACE));
			super.testSendButton(parentConversationPage);

			Assert.assertNotEquals(parentConversationPage.getLastMessageSentTimeStampTxt(),
					parentConversationPage.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Sending Blank Space as message : " + e.getMessage());
			logger.error("Error occured while testing Sending Blank Space as message", e);
		}

		logger.info("Ending of testSendBlankSpaceMessageByParent method");
	}

	@Test(priority = 24, description = "Verify Tutor can able to copy a message in a chat body", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to copy a message in a chat body")
	@Story("Verify Copy Message")
	public void testCopyMessageByParent() {
		logger.info("Starting of testCopyMessageByParent method");

		try {
			super.testCopyMessage(parentConversationPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Copy Message", e);
		}

		logger.info("Ending of testCopyMessageByParent method");
	}

	@Test(priority = 25, description = "Verify Student can able to Mute Conversation", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Mute Conversation")
	@Story("Verify Mute Conversation At Student End")
	public void testMuteConversationAtParentEnd() {
		logger.info("Starting of testMuteConversationAtParentEnd method");

		try {
			// studentConversationPage.clickOnSpecificTutorMessageCard();
			parentConversationPage.clickOnMenuVerticalIcon();
			super.testMuteAndUnmuteConversation(parentConversationPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Mute Conversation At Student End", e);
		}

		logger.info("Ending of testMuteConversationAtParentEnd method");
	}

	@Test(priority = 26, description = "Verify Student can able to Report Conversation", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Report Conversation")
	@Story("Verify Report Conversation Student End")
	public void testReportConversationParentEnd() {
		logger.info("Starting of testReportConversationParentEnd method");

		try {
			super.testReportConversation(parentConversationPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Report Conversation Student End", e);
		}

		logger.info("Ending of testReportConversationParentEnd method");
	}

	@Test(priority = 27, description = "Verify Student can able to Clear Conversation", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Clear Conversation")
	@Story("Verify Clear Conversation Student End")
	public void testClearConversationParentEnd() {
		logger.info("Starting of testClearConversationParentEnd method");

		try {
			super.testClearConversation(parentConversationPage);

			// studentConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			logger.error("Error occured while testing Clear Conversation Student End", e);
		}

		logger.info("Ending of testClearConversationParentEnd method");
	}

	@Test(priority = 28, description = "Verify Chat History When Application Is Closed By Tutor")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Chat History When Application Is Closed By Tutor")
	@Story("Verify Chat History When Application Is Closed By Tutor")
	public void testChatHistoryWhenApplicationIsClosedByTutor(String udid1, String otp) {
		logger.info("Starting of testChatHistoryWhenApplicationIsClosedByTutor method");

		try {
			Assert.assertTrue(parentConversationPage.isDisplayedLongChatDay());

			quitMobileDriver(udid1);
			this.parentLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
			this.parentLoginPage.loginToClassplusUsingMobileNumber(FACULTYONE_MOBILE_NUMBER, otp);

			parentConversationPage.clickOnChatsTab();

			super.testHowlongChatSaved(parentConversationPage);
			logger.debug("Last chat was on :" + testHowlongChatSaved(parentConversationPage) + "Done");

			Assert.assertTrue(parentConversationPage.isDisplayedLongChatDay());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Send Message With Time Stamp\" : " + e.getMessage());
			logger.error("Error occured while testing Validate Send Message With Time Stamp", e);
		}

		logger.info("Ending of testChatHistoryWhenApplicationIsClosedByTutor method");
	}

	@AfterClass
	@Parameters({ "udid1", "udid2" })
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method in BiDirectionalTutorToParentConversationTest");

		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);
		} catch (Exception e) {
			logger.error("Error occured while quitDriver", e);
		}

		logger.info("Ending of quitDriver method in BiDirectionalTutorToParentConversationTest");
	}
}
