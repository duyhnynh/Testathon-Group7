import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('http://localhost:5173/')

WebUI.click(findTestObject('Object Repository/TC01/Page_Eventify/button_Go to Feedback Page_ring-offset-back_b7d330'))

WebUI.click(findTestObject('Object Repository/TC01/Page_Eventify/button_Contact_inline-flex items-center jus_751527'))

WebUI.setText(findTestObject('Object Repository/TC01/Page_Eventify/input_Email_email'), 'duy@rmit.edu.vn')

WebUI.setEncryptedText(findTestObject('Object Repository/TC01/Page_Eventify/input_Password_password'), 'aeHFOx8jV/A=')

WebUI.click(findTestObject('Object Repository/TC01/Page_Eventify/button_Password_flex w-fit items-center jus_d1da87'))

WebUI.click(findTestObject('Object Repository/TC01/Page_Eventify/a_Events_relative mx-2 flex items-center px_d46460'))

WebUI.click(findTestObject('Object Repository/TC01/Page_Eventify/button_Overview_radix-rb-trigger-analytics'))

WebUI.click(findTestObject('Object Repository/TC01/Page_Eventify/button_Welcome,Group 7_radix-rb-trigger-overview'))

WebUI.click(findTestObject('Object Repository/TC01/Page_Eventify/p_Recent invitation activity_text-muted-foreground'))

WebUI.click(findTestObject('Object Repository/TC01/Page_Eventify/p_Distribution of RSVP responses_text-muted_246777'))

WebUI.closeBrowser()

