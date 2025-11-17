package com.classplusapp.mobile.chat.tests.tutor;

import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.student.StudentConversationPage;
import com.classplusapp.mobile.chat.pages.student.StudentInNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.student.StudentNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.tutor.StudentGroupsPage;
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

@Epic("Chats Student Groups Test - Tutor End ")
@Feature("Student Groups")
public class StudentGroupsTest extends CommonChatConversationTest {
	public static final Logger logger = Logger.getLogger(StudentGroupsTest.class.getName());

	private ChatLoginPage tutorLoginPage, studentLoginPage = null;
	private StudentGroupsPage studentsGroupPage = null;
	private ChatsPage tutorChatsPage = null;
	private StudentGroupsPage studentInGroup = null;
	private StudentConversationPage studentToTutorConversationPage = null;
	private StudentNewGroupChatPage studentInNewGroupChatPage = null;

	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2",
			"platformName2", "platformVersion2" })
	public void initStudentGroupsClass(String otp, String deviceName1, String udid1, String platformName1,
			String platformVersion1, String deviceName2, String udid2, String platformName2, String platformVersion2)
			throws Exception {
		logger.info("Starting of initStudentGroupsClass method in StudentGroupsTest ");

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

		this.studentToTutorConversationPage = new StudentConversationPage(this.getMobileDriver(udid2));
		this.studentsGroupPage = new StudentGroupsPage(this.getMobileDriver(udid1));
		this.tutorChatsPage = new ChatsPage(this.getMobileDriver(udid1));

		this.studentInGroup = new StudentGroupsPage(this.getMobileDriver(udid2));
		this.studentInNewGroupChatPage = new StudentNewGroupChatPage(this.getMobileDriver(udid2));

		logger.info("Ending of initStudentGroupsClass method in StudentGroupsTest");
	}

	@Test(priority = 1, description = "Verify Chats in Home Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.")
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChatsForStudentAndTutor() {
		logger.info("Starting of testBottomNavigationChatsForStudentAndTutor method");

		try {
			studentLoginPage.clickOnChatsTab();

			Assert.assertEquals(studentLoginPage.getChatsTxt(),
					expectedAssertionsProp.getProperty(Constants.CHATS_LABEL_TXT));

			tutorLoginPage.clickOnCloseButton();
			tutorLoginPage.clickOnChatsTab();

			Assert.assertEquals(tutorLoginPage.getChatsTxt(),
					expectedAssertionsProp.getProperty(Constants.CHATS_LABEL_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats method", e);
		}

		logger.info("Ending of testBottomNavigationChatsForStudentAndTutor method");
	}

	@DataProvider(name = "groupNames")
	public Object[] getDataFromDataprovider() {

		return new Object[] { "OrangeGrp", "leaveGrp" };

	}

	// @Test(priority = 2, description = "Verify Student Created Group ",
	// dataProvider = "groupNames" ,groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student Created Group ")
	@Story("Verify Student Created Group ")
	public void testCreateGrsoupByStudent(String groupNames) {
		logger.info("Starting of testCreateGrsoupByStudent method");
		try {
			studentInGroup.clickOnMoreOptionsFAB();
			studentInGroup.clickOnNewGroupChat();

			super.testCreateNewGroupChatByStudent(studentInNewGroupChatPage, groupNames);

			studentInGroup.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Group : " + e.getMessage());
			logger.error("Error occured while testing Delete Group", e);
		}

		logger.info("Ending of testCreateGrsoupByStudent method");
	}

	@Test(priority = 3, description = "Verify Student Groups as a link in Chats Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student Groups as a link in Chats Page")
	@Story("Verify Student Groups")
	public void testStudentGroupsByTutor() {
		logger.info("Starting of testStudentGroupsByTutor method");

		try {
			studentsGroupPage.clickOnStudentGroups();

			// Assertion for label StudentGroups
			Assert.assertEquals(studentsGroupPage.getStudentGroupsTitleText(),
					expectedAssertionsProp.getProperty(Constants.STUDENT_GROUPS_TXT));

			studentsGroupPage
					.clickOnSearchForStudentGroup(testDataProp.getProperty(Constants.SEARCH_FOR_STUDENT_GROUP_NAME));

			studentsGroupPage.clickOnNavigateBack();
			studentsGroupPage.clickOnStudentGroup();

			// Assertion for label InfoLabel
			Assert.assertEquals(studentsGroupPage.getLblInfoText(),
					expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups.InfoLabel"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Student Groups: " + e.getMessage());
			logger.error("Error occured while testing Student Groups", e);
		}

		logger.info("Ending of testStudentGroupsByTutor method");
	}

	@Test(priority = 4, description = "Verify Three dots Vertical Menu Options")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Three dots Vertical Menu Options")
	@Story("Verify Three dots Vertical Menu Options")
	public void testVerticalThreedotedMenuByTutor() {
		logger.info("Starting of testVerticalThreedotedMenuByTutor method");

		try {
			// student initiate chat steps
			studentInGroup
					.clickOnSearchForStudentGroup(testDataProp.getProperty(Constants.SEARCH_FOR_STUDENT_GROUP_NAME));
			studentInGroup.clickOnStudentGroup();

			super.testSendMessage(studentLoginPage, testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			super.testSendButton(studentLoginPage);

			tutorLoginPage.clickOnMenuVerticalIcon();

			super.testLabelClearConversation(tutorLoginPage);
			super.testLabelReportConversation(tutorLoginPage);
			super.testLabelGroupInformation(tutorLoginPage);
			super.testLabelMuteAndUnmuteConversation(tutorLoginPage);
			super.testLabelDeleteGroup(tutorLoginPage);
			super.testLabelLeftGroup(studentsGroupPage);

			this.tutorLoginPage.clickOnOutSide();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing vertical three doted menu  : " + e.getMessage());
			logger.error("Error occured while testing vertical three doted menu ", e);
		}

		logger.info("Ending of testVerticalThreedotedMenuByTutor method");
	}

	/*
	 * @Test(priority = 3, description =
	 * "Verify Tutor can able to Mute a Student Created Group Conversation in Student Groups Page"
	 * ,groups="sanity")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Tutor can able to Mute a Student Created Group Conversation in Student Groups Page"
	 * )
	 * 
	 * @Story("Verify Mute Conversation") public void testMuteConversationByTutor()
	 * { logger.info("Starting of testMuteConversationByTutor method");
	 * 
	 * try { studentsGroupPage.clickOnMenuVerticalIcon();
	 * studentsGroupPage.clickOnMuteOrUnMuteConversation();
	 * 
	 * String muteConversation = studentsGroupPage.getToastMessage();
	 * Assert.assertEquals(muteConversation,
	 * expectedAssertionsProp.getProperty("toast.message.mute.conversation"));
	 * 
	 * studentsGroupPage.clickOnBackIcon();
	 * 
	 * // Assertion for label StudentsGroupPage String studentGroupsTitle =
	 * studentsGroupPage.getStudentGroupsTitleText();
	 * Assert.assertEquals(studentGroupsTitle,
	 * expectedAssertionsProp.getProperty(Constants.STUDENT_GROUPS_TXT));
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Mute Conversation : " +
	 * e.getMessage());
	 * logger.error("Error occured while testing Mute Conversation", e); }
	 * 
	 * logger.info("Ending of testMuteConversationByTutor method"); }
	 * 
	 * @Test(priority = 6, description =
	 * "Verify Sending Messages in a Student created Group")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Sending Messages in a Student created Group"
	 * )
	 * 
	 * @Story("Validating Mute Conversation") public void
	 * testValidatingMuteConversation() {
	 * logger.info("Starting of testValidatingMuteConversation method");
	 * 
	 * try { studentToTutorConversationPage.clickOnStudentGroup();
	 * studentToTutorConversationPage
	 * .setWriteSomethingHere(testDataProp.getProperty(Constants.
	 * TEST_DATA_FOR_MUTE_CONVERSATION));
	 * 
	 * studentToTutorConversationPage.clickOnBtnBack();
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing  Bottom Navigation Chats : " +
	 * e.getMessage());
	 * logger.error("Error occured while testing  Bottom Navigation Chats", e); }
	 * 
	 * logger.info("Ending of testValidatingMuteConversation method"); }
	 * 
	 * @Test(priority = 7, description =
	 * "Verify Tutor can able to UnMute a Student Created Group Conversation in Student Groups Page"
	 * )
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description:Verify Tutor can able to UnMute a Student Created Group Conversation in Student Groups Page"
	 * )
	 * 
	 * @Story("Verify UnMute Conversation") public void testUnMuteConversation() {
	 * logger.info("Starting of testUnMuteConversation method");
	 * 
	 * try { studentsGroupPage.clickOnStudentGroup();
	 * studentsGroupPage.clickOnMenuVerticalIcon();
	 * studentsGroupPage.clickOnMuteOrUnMuteConversation();
	 * 
	 * String unmuteConversation = studentsGroupPage.getToastMessage();
	 * Assert.assertEquals(unmuteConversation,
	 * expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));
	 * 
	 * studentsGroupPage.clickOnBackIcon();
	 * 
	 * // Assertion for label StudentsGroupPage String studentGroupsTitle =
	 * studentsGroupPage.getStudentGroupsTitleText();
	 * Assert.assertEquals(studentGroupsTitle,
	 * expectedAssertionsProp.getProperty(Constants.STUDENT_GROUPS_TXT));
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing UnMute Conversation : " +
	 * e.getMessage());
	 * logger.error("Error occured while testing UnMute Conversation ", e); }
	 * 
	 * logger.info("Ending of testUnMuteConversation method"); }
	 * 
	 * @Test(priority = 8, description =
	 * "Verify Sending Messages in a Student Created Group")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Sending Messages in a Student Created Group"
	 * )
	 * 
	 * @Story("Validating UnMute Conversation") public void
	 * testValidatingUnMuteConversation() {
	 * logger.info("Starting of testValidatingUnMuteConversation method");
	 * 
	 * try { studentToTutorConversationPage.clickOnStudentGroup();
	 * studentToTutorConversationPage
	 * .setWriteSomethingHere(testDataProp.getProperty(Constants.
	 * TEST_DATA_FOR_UNMUTE_CONVERSATION));
	 * 
	 * studentToTutorConversationPage.clickOnBtnBack();
	 * 
	 * } catch (Exception e) { Assert.
	 * fail("Exception occured while testing Validating UnMute Conversation : " +
	 * e.getMessage());
	 * logger.error("Error occured while testing Validating UnMute Conversation",
	 * e); }
	 * 
	 * logger.info("Ending of testValidatingUnMuteConversation method"); }
	 */
	@Test(priority = 5, description = "Verify Tutor can able to Clear Conversation in Student Created Group", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Clear Conversation in Student Created Group")
	@Story("Verify Clear Conversation")
	public void testClearConversationByTutor() {
		logger.info("Starting of testClearConversationByTutor method");

		try {
			// studentsGroupPage.clickOnStudentGroup();
			studentsGroupPage.clickOnMenuVerticalIcon();
			studentsGroupPage.clickOnClearConversation();

			String clearConversation = studentsGroupPage.getToastMessage();
			Assert.assertEquals(clearConversation,
					expectedAssertionsProp.getProperty("toast.message.clear.conversation"));

			// Assertion for label InfoLabel
			String lblInfo = studentsGroupPage.getLblInfoText();
			logger.debug(studentsGroupPage.getLblInfoText());
			Assert.assertTrue(lblInfo.contains(expectedAssertionsProp.getProperty(Constants.INFO_LABEL_TXT)));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing test Group Information : " + e.getMessage());
			logger.error("Error occured while testing  test Group Information", e);
		}

		logger.info("Ending of testClearConversationByTutor method");
	}

	@Test(priority = 6, description = "Verify Tutor can able to View Group Information in Student Created Group", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to View Group Information in Student Created Group")
	@Story("Verify Group Information")
	public void testViewGroupInformationByTutor() {
		logger.info("Starting of testViewGroupInformationByTutor method");

		try {
			studentsGroupPage.clickOnMenuVerticalIcon();
			studentsGroupPage.clickOnGroupInformation();
			studentsGroupPage.clickOnBtnBackInGroupInfo();

			// Assertion for label InfoLabel
			String lblInfo = studentsGroupPage.getLblInfoText();
			Assert.assertTrue(lblInfo.contains(expectedAssertionsProp.getProperty(Constants.INFO_LABEL_TXT)));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Group Information : " + e.getMessage());
			logger.error("Error occured while testing roup Information", e);
		}

		logger.info("Ending of testViewGroupInformationByTutor method");
	}

	@Test(priority = 7, description = "Verify Tutor can able to Report Conversation in Student Created Group", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Report Conversation in Student Created Group")
	@Story("Verify Report Conversation")
	public void testReportConversationByTutor() {
		logger.info("Starting of testReportConversationByTutor method");

		try {
			studentsGroupPage.clickOnMenuVerticalIcon();
			studentsGroupPage.clickOnReportConversation();

			String reportConversation = studentsGroupPage.getToastMessage();
			Assert.assertEquals(reportConversation,
					expectedAssertionsProp.getProperty("toast.message.report.conversation"));

			// Assertion for label InfoLabel
			String lblInfo = studentsGroupPage.getLblInfoText();
			Assert.assertEquals(lblInfo, expectedAssertionsProp.getProperty(Constants.INFO_LABEL_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation : " + e.getMessage());
			logger.error("Error occured while testing Report Conversation", e);
		}
		logger.info("Ending of testReportConversationByTutor method");
	}

	@Test(priority = 8, description = "Verify Tutor can able to Navigate Up from Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Navigate Up from Student Created Group")
	@Story("Verify Navigate Up")
	public void testNavigateUp() {
		logger.info("Starting of testNavigateUp method");

		try {
			studentsGroupPage.clickOnMenuVerticalIcon();
			studentsGroupPage.clickOnCancelButton();
			studentsGroupPage.clickOnBackIcon();

			// Assertion for label StudentGroups
			String studentGroupsTitle = studentsGroupPage.getStudentGroupsTitleText();
			Assert.assertEquals(studentGroupsTitle, expectedAssertionsProp.getProperty(Constants.STUDENT_GROUPS_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Navigate Up : " + e.getMessage());
			logger.error("Error occured while testing  Navigate Up", e);
		}

		logger.info("Ending of testNavigateUp method");
	}

	@Test(priority = 9, description = "Verify Tutor can able to Mute Conversation for a Student Created Group", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Mute Conversation for a Student Created Group")
	@Story("Verify Mute and Unmute Conversation for Student Created Group By Tutor")
	public void testMuteOrUnmuteConversationByTutor() {
		logger.info("Starting of testMuteOrUnmuteConversationByTutor method");

		try {
			studentsGroupPage.clickOnMenuVerticalIcon();

			super.testMuteAndUnmuteConversation(tutorChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By Tutor", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByTutor method");
	}

	@Test(priority = 10, description = "Verify Tutor can able to Leave Group from Student Created Group", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Leave Group from Student Created Group")
	@Story("Verify Leave Group")
	public void testLeaveGroupByTutor() {
		logger.info("Starting of testLeaveGroupByTutor method");

		try {
			studentsGroupPage.clickOnBtnBack();
			studentsGroupPage.clickOnCloseButton();
			studentsGroupPage
					.clickOnSearchForStudentGroup(testDataProp.getProperty(Constants.SEARCH_FOR_LEAVE_GROUP_NAME));
			studentsGroupPage.clickOnNavigateBack();
			studentsGroupPage.clickOnStudentGroupForLeaveGroup();
			studentsGroupPage.clickOnMenuVerticalIcon();
			studentsGroupPage.clickOnLeaveGroup();
			studentsGroupPage.clickOnConfirmationLeaveGroupButton();

			String leaveGroup = studentsGroupPage.getToastMessage();
			Assert.assertEquals(leaveGroup, expectedAssertionsProp.getProperty("toast.message.leave.group"));

			// Assertion for label StudentGroups
			String studentGroupsTitle = studentsGroupPage.getStudentGroupsTitleText();
			Assert.assertEquals(studentGroupsTitle, expectedAssertionsProp.getProperty(Constants.STUDENT_GROUPS_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Leave Group : " + e.getMessage());
			logger.error("Error occured while testing Leave Group", e);
		}

		logger.info("Ending of testLeaveGroupByTutor method");
	}

	@Test(priority = 11, description = "Verify Tutor can able to Delete Student Created Group ", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Delete Student Created Group")
	@Story("Verify Delete Group")
	public void testDeleteGroupByTutor() {
		logger.info("Starting of testDeleteGroupByTutor method");
		try {
			// studentsGroupPage.clickOnBtnBack();
			studentsGroupPage.clickOnCloseButton();
			studentsGroupPage
					.clickOnSearchForStudentGroup(testDataProp.getProperty(Constants.SEARCH_FOR_STUDENT_GROUP_NAME));
			studentsGroupPage.clickOnNavigateBack();
			studentsGroupPage.clickOnStudentGroup();
			studentsGroupPage.clickOnMenuVerticalIcon();
			studentsGroupPage.clickOnDeleteGroup();

			String deleteGroup = studentsGroupPage.getToastMessage();
			Assert.assertEquals(deleteGroup, expectedAssertionsProp.getProperty("toast.message.delete.group"));

			studentsGroupPage.clickOnCloseButton();

			// Assertion for label StudentGroups
			String studentGroupsTitle = studentsGroupPage.getStudentGroupsTitleText();
			Assert.assertEquals(studentGroupsTitle, expectedAssertionsProp.getProperty(Constants.STUDENT_GROUPS_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Group : " + e.getMessage());
			logger.error("Error occured while testing Delete Group", e);
		}

		logger.info("Ending of testDeleteGroupByTutor method");
	}

	@Parameters({ "udid1", "udid2" })
	@AfterClass(groups = "sanity")
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method in StudentGroupsTest");

		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);

		} catch (Exception e) {
			logger.error("Error occured while testing quitDriver", e);
		}
		logger.info("Starting of quitDriver method in StudentGroupsTest");
	}
}
