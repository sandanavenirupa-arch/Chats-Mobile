package com.classplusapp.mobile.chat.tests.faculty;

import static com.classplusapp.mobile.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.faculty.FacultyConversationPage;
import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.tutor.StudentGroupsPage;
import com.classplusapp.mobile.chat.tests.login.CommonChatConversationTest;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Faculty In Batch Chat Group")
@Feature("Batch-Chat-Group")
public class FacultyInBatchChatGroupTest extends CommonChatConversationTest {
	public static final Logger logger = Logger.getLogger(FacultyInBatchChatGroupTest.class.getName());

	private ChatLoginPage facultyOneLoginPage = null;
	private ChatsPage facultyChatsPage = null;
	private FacultyConversationPage facultyConversationPage = null;
	private StudentGroupsPage studentGroupsPage = null;

	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2",
			"platformName2", "platformVersion2" })
	public void initFacultyInBatchChatGroupTestClass(String otp, String deviceName1, String udid1, String platformName1,
			String platformVersion1, String deviceName2, String udid2, String platformName2, String platformVersion2)
			throws Exception {
		logger.info("Starting of initFacultyInBatchChatGroupTestClass method in FacultyInBatchChatGroupTest");

		// Initializing Mobile Drivers and Login to ClassplusApp
		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		this.initMobileDriver(mobileConfigurationVO1);

		this.facultyOneLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.facultyOneLoginPage.loginToClassplusUsingMobileNumber(FACULTYONE_MOBILE_NUMBER, otp);
		this.facultyConversationPage = new FacultyConversationPage(this.getMobileDriver(udid1));
		this.facultyChatsPage = new ChatsPage(this.getMobileDriver(udid1));
		this.studentGroupsPage = new StudentGroupsPage(this.getMobileDriver(udid1));

		logger.info("Ending of initFacultyInBatchChatGroupTestClass method in FacultyInBatchChatGroupTest");
	}

	@Test(priority = 1, description = "Verify UI of the already created batches groups and the groups in which added when land on chat screen.", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify UI of the already created batches groups and the groups in which added when land on chat screen.")
	@Story("Verify UI of the already created batches groups and the groups in which added when land on chat screen.")
	public void testUIOfAlreadyCreatedBatchGroupByFaculty() {
		logger.info("Starting of testUIOfAlreadyCreatedBatchGroupByFaculty method");

		try {
			facultyConversationPage.clickOnChatsTab();

			assertTrue(facultyChatsPage.isDisplayedSearchBar());
			assertTrue(facultyChatsPage.isDisplayedMessagesTxt());
			assertTrue(studentGroupsPage.isDisplayedStudentGroupsIcon());
			assertTrue(facultyChatsPage.isDisplayedMoreOptionsInChatsPage());

			facultyConversationPage.setUserNameInBatchsPage(testDataProp.getProperty(SEARCH_FOR_BATCH));
			facultyConversationPage.clickOnSpecificBatchChatGroup();

			Assert.assertEquals(facultyConversationPage.getHeaderNameTxt(),
					expectedAssertionsProp.getProperty(BATCH_NAME));
			Assert.assertTrue(facultyChatsPage.isDisplayedMenuVerticalIcon());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing UI of the already created batches groups and the groups in which added when land on chat screen. : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing UI of the already created batches groups and the groups in which added when land on chat screen.",
					e);
		}

		logger.info("Ending of testUIOfAlreadyCreatedBatchGroupByFaculty method");
	}

	@Test(priority = 2, description = "Verify Faculty can able to send message in Batch Group Chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty can able to send message in Batch Group Chat Page")
	@Story("Verify Send Message By Faculty in Batch Group")
	public void testSendMessageAndTimestampByFacultyInBatchGroup() {
		logger.info("Starting of testSendMessageAndTimestampByFacultyInBatchGroup method");

		try {
			super.testSendMessage(facultyChatsPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(facultyChatsPage);

			Assert.assertEquals(facultyChatsPage.getTxtSentMessage(), testDataProp.getProperty(SEND_TEXT_MESSAGE));
			Assert.assertEquals(facultyChatsPage.getLastMessageSentTimeStampTxt(),
					facultyChatsPage.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message and Timestamp in Batch Group By Faculty : "
					+ e.getMessage());
			logger.error("Error occured while testing Send Message and Timestamp in Batch Group By Faculty", e);
		}

		logger.info("Ending of testSendMessageAndTimestampByFacultyInBatchGroup method");
	}

	@Test(priority = 3, description = "Verify Faculty can able to report conversation in Batch Chat Group", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty can able to report conversation in Batch Chat Group")
	@Story("Verify Report Conversation By Faculty in Batch Group")
	public void testReportConversationByFaculty() {
		logger.info("Starting of testReportConversationByFaculty method");

		try {
			super.testReportConversation(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation By Faculty: " + e.getMessage());
			logger.error("Error occured while testing Report Conversation By Faculty", e);
		}

		logger.info("Ending of testReportConversationByFaculty method");
	}

	@Test(priority = 4, description = "Verify Send Blank Space Message in Chat Box")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Send Blank Space Message in Chat Box")
	@Story("Verify Sending Blank Space Message")
	public void testSendBlankSpaceMessageByFaculty() {
		logger.info("Starting of testSendBlankSpaceMessageByFaculty method");

		try {
			super.testSendMessage(facultyChatsPage, testDataProp.getProperty(SEARCH_QUERY_WITH_BLANK_SPACE));
			super.testSendButton(facultyChatsPage);

			Assert.assertNotEquals(facultyChatsPage.getLastMessageSentTimeStampTxt(),
					facultyChatsPage.currentSystemTime());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Sending Blank Space as message : " + e.getMessage());
			logger.error("Error occured while testing Sending Blank Space as message", e);
		}

		logger.info("Ending of testSendBlankSpaceMessageByFaculty method");
	}

	@Test(priority = 5, description = "Verify Clear Conversation By Faculty in Batch Group", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Clear Conversation By Faculty in Batch Group")
	@Story("Verify Clear Conversation By Faculty in Batch Group")
	public void testClearConversationByFacultyInBatchGroup() {
		logger.info("Starting of testClearConversationByFacultyInBatchGroup method");

		try {
			super.testClearConversation(facultyChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation By Faculty : " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation By Faculty", e);
		}

		logger.info("Ending of testClearConversationByFacultyInBatchGroup method");
	}

	@Test(priority = 6, description = "Verify Tutor can able to Mute Conversation for a Student Conversation", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation for a Student Conversation")
	@Story("Verify Mute Conversation At Tutor End")
	public void testMuteConversationByFacultyInBatchGroup() {
		logger.info("Starting of testMuteConversationByFacultyInBatchGroup method");

		try {
			facultyChatsPage.clickOnMenuVerticalIcon();
			super.testMuteAndUnmuteConversation(facultyChatsPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Mute Conversation By Faculty InBatch Group", e);
		}

		logger.info("Ending of testMuteConversationByFacultyInBatchGroup method");
	}

	@Parameters({ "udid1" })
	@AfterClass(groups = "sanity")
	public void quitDriver(String udid1) {
		logger.info("Starting of quitDriver method in FacultyInBatchChatGroupTest");
		try {
			quitMobileDriver(udid1);
		} catch (Exception e) {
			logger.error("Error occured while testing quitDriver in FacultyInBatchChatGroupTest", e);
		}
		logger.info("Ending of quitDriver method in FacultyInBatchChatGroupTest");
	}
}
