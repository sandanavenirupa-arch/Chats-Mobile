package com.classplusapp.mobile.chat.tests.login;

import org.apache.log4j.Logger;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import static com.classplusapp.mobile.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Date;

import javax.imageio.ImageIO;

import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

import com.classplusapp.mobile.chat.pages.faculty.Faculty1ToFaculty2ConversationPage;
import com.classplusapp.mobile.chat.pages.faculty.FacultyConversationPage;
import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.student.StudentConversationPage;
import com.classplusapp.mobile.chat.pages.student.StudentNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.tutor.StudentGroupsPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorConversationPage;
import com.classplusapp.mobile.chat.util.Constants;

public class CommonChatConversationTest extends BaseMobileAutomationTest {
	private static final Logger logger = Logger.getLogger(CommonChatConversationTest.class.getName());

	public void testChatsTab(ChatsPage chatsPage) {
		logger.info("Starting of testChatsTab method");

		this.checkActiveWithGreenDot(chatsPage);
		chatsPage.clickOnChatsTab();

		// Assertion for label Chats in Home Page
		Assert.assertEquals(chatsPage.getChatsTxt(), expectedAssertionsProp.getProperty(Constants.CHATS_LABEL_TXT));

		logger.info("Ending of testChatsTab method");
	}

	public void checkActiveWithGreenDot(ChatsPage chatsPage) {
		logger.info("Starting of checkActiveWithGreenDot method");

		if (chatsPage.getActiveStatusWithGreenColor().equals("Chats, New notification")) {
			Assert.assertEquals(chatsPage.getActiveStatusWithGreenColor(), "Chats, New notification");
		} else {
			Assert.assertEquals(chatsPage.getActiveStatusWithGreenColor(), "Chats");
		}

		logger.info("Ending  of checkActiveWithGreenDot method");
	}

	public void testSendMessage(ChatsPage chatsPage, String message) {
		logger.info("Starting of testSendMessage method");

		chatsPage.setWriteSomethingHere(message);

		logger.info("Ending of testSendMessage method");
	}

	public void testSendButton(ChatsPage chatsPage) {
		logger.info("Starting of testSendButton method");

		chatsPage.clickOnSendButton();
		chatsPage.clickOnNavigateBack();

		try {
			chatsPage.verticalScrollDown();
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Ending of testSendButton method");
	}

	public void testSelectAttachment(ChatsPage chatsPage) {
		logger.info("Starting of testSelectAttachment method");

		chatsPage.clickOnAttachment();
		chatsPage.clickOnImage();

		logger.info("Ending of testSelectAttachment method");

	}

	public void testSelectMultipleImages(ChatsPage chatsPage) {
		logger.info("Starting of testSelectMultipleImages method");

		try {
			testEnablePermission(chatsPage);
			chatsPage.clickOnMedia();
			chatsPage.selectMultipleImages();
		} catch (Exception e) {
			chatsPage.clickOnMedia();
			chatsPage.selectMultipleImages();
		}

		logger.info("Ending of testSelectMultipleImages method");
	}

	public void testSelectSingleImageForMultipleTimes(ChatsPage chatsPage, String expectedSelectedImageTxt) {
		logger.info("Starting of testSelectSingleImageForMultipleTimes method");

		for (int i = 0; i <= 5; i++) {
			testSelectAttachment(chatsPage);
			try {
				testEnablePermission(chatsPage);// use if condition
				testSelectImageFromMedia(chatsPage);
			} catch (Exception e) {
				testSelectImageFromMedia(chatsPage);
			}
			// Assertion for Selected Image
			testSelectedImageTextIsDisplayed(chatsPage, expectedSelectedImageTxt);
			testUploadImage(chatsPage);
			// Assert for Header name
			testHeaderNameIsDisplayed(chatsPage);
		}

		logger.info("Ending of testSelectSingleImageForMultipleTimes method");
	}

	public void testEnablePermission(ChatsPage chatsPage) {
		logger.info("Starting of testEnablePermission method");

		chatsPage.clickOnEnablePermissionsAcceptButton();
		chatsPage.clickOnWhileUsingThisAppButton();
		chatsPage.clickOnStaggingClassplusAllowButton();

		logger.info("Ending of testEnablePermission method");
	}
	
	public void testSelectImageFromMedia(ChatsPage chatsPage) {
		logger.info("Starting of testSelectImageFromMedia method");

		
		try {
			testEnablePermission(chatsPage);
			chatsPage.clickOnMedia();
			chatsPage.clickOnSelectImageFromMedia();

		} catch (Exception e) {
			chatsPage.clickOnMedia();
			chatsPage.clickOnSelectImageFromMedia();
		}

		logger.info("Ending of testSelectImageFromMedia method");

	}

	public void testSelectedImageTextIsDisplayed(ChatsPage chatsPage, String expectedSelectedText) {
		logger.info("Starting of testSelectedImageTextIsDisplayed method");

		logger.debug(chatsPage.getSelectedImageTxt());
		Assert.assertEquals(chatsPage.getSelectedImageTxt(), expectedSelectedText);

		logger.info("Ending of testSelectedImageTextIsDisplayed method");
	}

	public void testUploadImage(ChatsPage chatsPage) {
		logger.info("Starting of testUploadImage method");

		chatsPage.clickOnDoneButtonInUploadImage();
		chatsPage.clickOnFloatingActionButton();

		logger.info("Ending of testUploadImage method");
	}

	public void testHeaderNameIsDisplayed(ChatsPage chatsPage) {
		logger.info("Starting of testHeaderNameIsDisplayed method");

		Assert.assertTrue(chatsPage.isDisplayedHeaderName());

		logger.info("Starting of testHeaderNameIsDisplayed method");
	}

	public void testValidateSendMessage(ChatsPage chatsPage, String expectedValue) {
		logger.info("Starting of testValidateSendMessage method");

		String sentMessageTxt = chatsPage.getLastMessageSentTxt();
		Assert.assertEquals(sentMessageTxt, expectedValue);

		logger.info("Ending of testValidateSendMessage method");
	}

	@DataProvider(name = "testDataForChatBox")
	public Object[] getDataFromDataprovider() {

		return new Object[] { "😄", "Hai1234Everyone", "123456789", "HI", testDataProp.getProperty(LONG_TEXT),
				"https://webp-gcp.classplusapp.com/messages/details?convId=626f62e42cf76e001256a30f",
				"someone@gmail.com", "@$%$##&*", "Good  to  see     you", "வகுப்பிற்கு வரவேற்கிறோம்" };

	}

	public void testLabelClearConversation(ChatsPage chatsPage) {
		logger.info("Starting of testLabelClearConversation method");

		Assert.assertEquals(chatsPage.getClearConversationTxt(),
				expectedAssertionsProp.getProperty(LABEL_CLEAR_CONVERSATION));

		logger.info("Ending of testLabelClearConversation method");
	}

	public void testLabelReportConversation(ChatsPage chatsPage) {
		logger.info("Starting of testLabelReportConversation method");

		Assert.assertEquals(chatsPage.getReportConversationTxt(),
				expectedAssertionsProp.getProperty(LABEL_REPORT_CONVERSATION));

		logger.info("Ending of testLabelReportConversation method");
	}

	public void testLabelDeleteGroup(ChatsPage chatsPage) {
		logger.info("Starting of testLabelDeleteGroup method");

		Assert.assertEquals(chatsPage.getDeleteGroupTxt(), expectedAssertionsProp.getProperty(LABEL_DELETE_GROUP));

		logger.info("Ending of testLabelDeleteGroup method");
	}

	public void testLabelLeftGroup(StudentGroupsPage studentGroupsPage) {
		logger.info("Starting of testLabelLeftGroup method");

		Assert.assertEquals(studentGroupsPage.getLeaveGroupTxt(), expectedAssertionsProp.getProperty(LABEL_LEFT_GROUP));

		logger.info("Ending of testLabelLeftGroup method");
	}

	public void testLabelGroupInformation(ChatsPage chatsPage) {
		logger.info("Starting of testLabelGroupInformation method");

		Assert.assertEquals(chatsPage.getGroupInformationTxt(),
				expectedAssertionsProp.getProperty(LABEL_GROUP_INFORMATION));

		logger.info("Ending of testLabelGroupInformation method");
	}

	public void testLabelMuteAndUnmuteConversation(ChatsPage chatsPage) {

		if (chatsPage.getMuteOrUnmuteConversationTxt().equals("Mute conversation")) {
			String lblMuteConversation = chatsPage.getMuteOrUnmuteConversationTxt();
			Assert.assertEquals(lblMuteConversation, expectedAssertionsProp.getProperty(LABEL_MUTE_CONVERSATION));
		} else {
			String lblUnMuteConversation = chatsPage.getMuteOrUnmuteConversationTxt();
			Assert.assertEquals(lblUnMuteConversation, expectedAssertionsProp.getProperty(LABEL_UNMUTE_CONVERSATION));
		}
	}
	
	
	public void testReportConversation(ChatsPage chatsPage) {
		logger.info("Starting of testReportConversation method");
		
			chatsPage.clickOnMenuVerticalIcon();
			chatsPage.clickOnReportConversation();

			Assert.assertEquals(chatsPage.getToastMessage(),
					expectedAssertionsProp.getProperty(REPORT_CONVERSATION_TXT));

		logger.info("Ending of testReportConversation method");
	}
	
	public void testClearConversation(ChatsPage chatsPage) {
		logger.info("Starting of testClearConversation method");

		chatsPage.clickOnMenuVerticalIcon();
		chatsPage.clickOnClearConversation();

		Assert.assertEquals(chatsPage.getToastMessage(),
				expectedAssertionsProp.getProperty(CLEAR_CONVERSATION_TXT));

		assertTrue(chatsPage.isDisplayedNoMessagesYet());

		logger.info("Ending of testClearConversation method");
	}

	public void testCopyMessage(ChatsPage chatsPage) {
		logger.info("Starting of testCopyMessage method");
	
			testSendMessage(chatsPage, testDataProp.getProperty(TEST_DATA_FOR_COPY_TEXT));
			testSendButton(chatsPage);
			chatsPage.selectMessageToCopy(testDataProp.getProperty(TEST_DATA_FOR_COPY_TEXT));

			Assert.assertEquals(chatsPage.getToastMessage(), expectedAssertionsProp.getProperty(COPY_CONVERSATION_TXT));
			
		logger.info("Ending of testCopyMessage method");
	}

	public void testDeleteSingleMessage(ChatsPage chatsPage) {
		logger.info("Starting of testDeleteSingleMessage method");

		try {
			chatsPage.selectMessageToDelete();

			String deleteSingleMessage = chatsPage.getToastMessage();
			Assert.assertEquals(deleteSingleMessage,
					expectedAssertionsProp.getProperty(DELETE_MESSAGE_TXT));

		} catch (Exception e) {
			logger.error("Error occured while testing Delete Single Message", e);
		}

		logger.info("Ending of testDeleteSingleMessage method");
	}
	
	public void testMuteAndUnmuteConversation(ChatsPage chatsPage) {

		if (chatsPage.getMuteOrUnmuteConversationTxt().equals("Mute conversation")) {
			chatsPage.clickOnMuteOrUnMuteConversation();

			Assert.assertEquals(chatsPage.getToastMessage(),
					expectedAssertionsProp.getProperty(MUTE_CONVERSATION_TXT));

		//mute icon assertion need to update
		} else {	
			chatsPage.clickOnMuteOrUnMuteConversation();
			
			Assert.assertEquals(chatsPage.getToastMessage(),
					expectedAssertionsProp.getProperty(UNMUTE_CONVERSATION_TXT));
			}
	}
	
	public void testDeleteConversation(TutorConversationPage tutorConversationPage,StudentConversationPage studentConversationPage) {
		logger.info("Starting of testDeleteConversation method");

			tutorConversationPage.clickOnChatsTab();
			tutorConversationPage.clickOnSpecificStudentMessageCard();
			tutorConversationPage.clickOnMenuVerticalIcon();
			tutorConversationPage.clickOnDeleteConversation();

			String deleteConversation = tutorConversationPage.getToastMessage();
			Assert.assertEquals(deleteConversation,
					expectedAssertionsProp.getProperty("toast.message.delete.conversation"));

			studentConversationPage.clickOnDeleteConfirmation();

			String lblHomeTitle = studentConversationPage.getLblHomeTitleText();
			Assert.assertEquals(lblHomeTitle, expectedAssertionsProp.getProperty(HOME_PAGE_TITLE_TXT));

		logger.info("Ending of testDeleteConversation method");
	}
	
	public void testTurnOnOffReplies(ChatsPage tutChatsPage,ChatsPage stuChatsPage) {
		logger.info("Starting of testLabelTurnOnOffReplies method");

		if (tutChatsPage.getTurnOffRepliesTxt().equals("Turn off replies")) {
			tutChatsPage.clickOnTurnOffOnReplies();
			
			Assert.assertEquals(tutChatsPage.getToastMessage(),
			 expectedAssertionsProp.getProperty("toast.message.replies.turnedOn"));
			
			Assert.assertEquals(tutChatsPage.getLblInfoText(), expectedAssertionsProp.getProperty(TURN_OFF_REPLIES_TXT));

			 
		} else {
			tutChatsPage.clickOnTurnOffOnReplies();
			
			 Assert.assertEquals(tutChatsPage.getToastMessage(),
			expectedAssertionsProp.getProperty("toast.message.replies.turnedOff"));
			 
			//Student end
			Assert.assertEquals(stuChatsPage.getLblInfoText(), expectedAssertionsProp.getProperty(VALIDATE_TURN_OFF_REPLIES));
		}
		logger.info("Ending of testLabelTurnOnOffReplies method");
	}

	public void testLabelTurnOnOffReplies(ChatsPage chatsPage) {
		logger.info("Starting of testLabelTurnOnOffReplies method");

		if (chatsPage.getTurnOffRepliesTxt().equals("Turn off replies")) {
			Assert.assertEquals(chatsPage.getTurnOffRepliesTxt(),
					expectedAssertionsProp.getProperty(LABEL_TURN_OFF_REPLIES));
		} else {
			Assert.assertEquals(chatsPage.getTurnOffRepliesTxt(),
					expectedAssertionsProp.getProperty(LABEL_TURN_ON_REPLIES));
		}
		logger.info("Ending of testLabelTurnOnOffReplies method");
	}

	public String testHowlongChatSaved(ChatsPage chatsPage) throws InterruptedException {
		logger.info("Starting of testHowlongChatSaved method");

		String longChatDay = chatsPage.getLongChatDay();

		logger.info("Ending of testHowlongChatSaved method");
		return longChatDay;
	}

	public Long getConversationTimePeriod() {
		logger.info("Starting of getConversationTimePeriod method");

		Date date = new Date();
		// This method returns the time in millis
		long timeMilli = date.getTime();
		logger.debug("Time in milliseconds using Date class:" + timeMilli);

		logger.info("Ending of getConversationTimePeriod method");

		return timeMilli;
	}

	

	public void testWithNoFilters(ChatsPage chatsPage) {
		logger.info("Starting of testWithNoFilters method");

		if (chatsPage.getImgFilter() == true) {
			Assert.assertTrue(chatsPage.getImgFilter());
		} else {
			Assert.assertFalse(chatsPage.getImgFilter());
			logger.debug(chatsPage.getImgFilter());
		}

		logger.info("Ending of testWithNoFilters method");
	}

	public void testCreateNewGroupChatByStudent(StudentNewGroupChatPage studentNewGroupChatPage, String groupNames) {
			logger.info("Starting of testCreateNewGroupChatByStudent method");

		
			studentNewGroupChatPage.clickOnAddParticipantCheckBox(testDataProp.getProperty(Constants.ADD_STUDENT1_NEW_GROUP_CHAT));
			studentNewGroupChatPage.clickOnNextButton();

			Assert.assertEquals(studentNewGroupChatPage.getToastMessage(),
					expectedAssertionsProp.getProperty(Constants.WE_NEED_ATLEAST_TWO_PARTICIPANTS));
			
			studentNewGroupChatPage.clickOnAddParticipantCheckBox(testDataProp.getProperty(Constants.ADD_STUDENT1_NEW_GROUP_CHAT));
			studentNewGroupChatPage.clickOnAddParticipantCheckBox(testDataProp.getProperty(Constants.ADD_STUDENT1_NEW_GROUP_CHAT),
					testDataProp.getProperty(Constants.ADD_STUDENT2_NEW_GROUP_CHAT),testDataProp.getProperty(Constants.ADD_STUDENT3_NEW_GROUP_CHAT));
			studentNewGroupChatPage.clickOnNextButton();

			Assert.assertEquals(studentNewGroupChatPage.getLblNewGroupChatText(), expectedAssertionsProp.getProperty(Constants.NEW_GROUP_CHAT_TXT));
		
			studentNewGroupChatPage	.clickOnEnterGroupName(groupNames);
			studentNewGroupChatPage.clickOnCreateGroup();

			Assert.assertEquals(studentNewGroupChatPage.getToastMessage(),expectedAssertionsProp.getProperty("toast.message.group.created.successfully"));

	
		logger.info("Ending of testCreateNewGroupChatByStudent method");
	}
}

