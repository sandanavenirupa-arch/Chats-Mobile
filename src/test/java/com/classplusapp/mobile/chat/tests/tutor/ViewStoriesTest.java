package com.classplusapp.mobile.chat.tests.tutor;

import static com.classplusapp.mobile.chat.util.Constants.*;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentConversationPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorConversationPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

public class ViewStoriesTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(ViewStoriesTest.class.getName());

	private TutorConversationPage tutorConversationPage = null;
	private StudentConversationPage studentConversationPage = null;
	private ChatLoginPage tutorLoginPage = null;
	private ChatLoginPage studentLoginPage = null;

	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2",
			"platformName2", "platformVersion2" })
	public void initViewStoriesClass(String otp, String deviceName1, String udid1, String platformName1,
			String platformVersion1, String deviceName2, String udid2, String platformName2, String platformVersion2)
			throws Exception {
		logger.info("Starting of initViewStoriesClass method in ViewStoriesTest ");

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

		this.tutorConversationPage = new TutorConversationPage(this.getMobileDriver(udid1));
		this.studentConversationPage = new StudentConversationPage(this.getMobileDriver(udid2));

		logger.info("Ending of initViewStoriesClass method in ViewStoriesTest");
	}

	@Test(priority = 1, description = "Verify Batches in Home Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Batches in Home Page")
	@Story("Verify Batches in Home Page")
	public void testSearchAndSelectBatchInBatches() {
		logger.info("Starting of testSearchAndSelectBatchInBatches method");

		try {
			tutorConversationPage.clickOnCloseButton();

			// Assertion for label Home Page Title
			Assert.assertEquals(tutorConversationPage.getLblHomeTitleText(),
					expectedAssertionsProp.getProperty(HOME_PAGE_TITLE_TXT));

			tutorConversationPage.clickOnBatchesIcon();
			tutorConversationPage.setBatchName(testDataProp.getProperty(SEARCH_FOR_BATCH));
			tutorConversationPage.clickOnSpecificBatch();

			// Assertion for label Chats in Home Page
			Assert.assertEquals(tutorConversationPage.getBatcheName(), expectedAssertionsProp.getProperty(BATCH_NAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search and Select Batch In Batches : " + e.getMessage());
			logger.error("Exception occured while testing Search and Select Batch In Batches : ", e);
		}

		logger.info("Ending of testSearchAndSelectBatchInBatches method");
	}

	@Test(priority = 2, description = "Verify Tutor can add Video in BatchChatGroup", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Tutor can add Video in BatchChatGroup")
	@Story("Verify Add Video")
	public void testAddVideoInBatchByTutor() {
		logger.info("Starting of testAddVideoInBatchByTutor method");

		try {
			tutorConversationPage.clickOnVideosTab();
			tutorConversationPage.clickOnNewVideo();
			tutorConversationPage.clickOnAddVideo();

			Assert.assertEquals(tutorConversationPage.getStoryTxt(),
					expectedAssertionsProp.getProperty(UPLOADED_STORY_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Tutor can add Video in BatchChatGroup : " + e.getMessage());
			logger.error("Error occured while testing Tutor can add Video in BatchChatGroup", e);
		}

		logger.info("Ending of testAddVideoInBatchByTutor method");
	}

	@Test(priority = 3, description = "Verify Student can able to see video in BatchChatGroup", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Student can able to see video in BatchChatGroup")
	@Story("Verify Student can able to view story(Video)")
	public void testViewStorieByStudent() {
		logger.info("Starting of testViewStorieByStudent method");

		try {
			studentConversationPage.clickOnChatsTab();

			Assert.assertEquals(studentConversationPage.getStoryTagTxt(),
					expectedAssertionsProp.getProperty(STORY_TAG));

			studentConversationPage.clickOnStory();

			Assert.assertTrue(studentConversationPage.getDisapperingInfoTxt());

			studentConversationPage.clickOnPlayVideo();
			studentConversationPage.clickOnPauseVideo();
			studentConversationPage.clickOnBtnBack();

			Assert.assertEquals(studentConversationPage.getHeaderNameTxt(),
					expectedAssertionsProp.getProperty(HOME_PAGE_TITLE_TXT));

			studentConversationPage.clickOnBtnBack();

			// Assertion for label Home Page Title
			Assert.assertTrue(studentConversationPage.getLblHomeTitleText().contains(UPLOADED_STORY_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Student can able to see video in BatchChatGroup: "
					+ e.getMessage());
			logger.error("Error occured while testing Student can able to see video in BatchChatGroup", e);
		}

		logger.info("Ending of testViewStorieByStudent method");
	}

	@Test(priority = 4, description = "Verify Tutor can able to Delete Video", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Delete Video")
	@Story("Verify Delete Video")
	public void testDeleteStoryByTutorInVideosTab() {
		logger.info("Starting of testDeleteStoryByTutorInVideosTab method");
		try {
			tutorConversationPage.clickOnMenuVerticalIconInVideosTab();
			tutorConversationPage.clickOnDeleteVideo();

			Assert.assertEquals(tutorConversationPage.getToastMessage(),
					expectedAssertionsProp.getProperty(DELETE_VIDEO_TXT));

			Assert.assertFalse(studentConversationPage.isDisplayedStoryInChats());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Story : " + e.getMessage());
			logger.error("Error occured while testing Delete Story", e);
		}

		logger.info("Ending of testDeleteStoryByTutorInVideosTab method");
	}

	@AfterClass(groups = "sanity")
	@Parameters({ "udid1", "udid2" })
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method in ViewStoriesTest");

		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);
		} catch (Exception e) {
			logger.error("Error occured while quitDriver", e);
		}

		logger.info("Ending of quitDriver method in ViewStoriesTest");
	}
}
