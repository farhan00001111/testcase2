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

WebUI.navigateToUrl('https://digiskills.pk/Register.aspx')

WebUI.setText(findTestObject('Object Repository/Page_Sign up - DigiSkills Training Program _f76a2f/input_First Name_ctl00_CPHBody_txtName'), 
    'farhan')

WebUI.setText(findTestObject('Object Repository/Page_Sign up - DigiSkills Training Program _f76a2f/input_Last Name_ctl00_CPHBody_txtLastName'), 
    'noor')

WebUI.setText(findTestObject('Object Repository/Page_Sign up - DigiSkills Training Program _f76a2f/input_Email Address_ctl00_CPHBody_txtEmail'), 
    'farhannoor446@gmail.com')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Sign up - DigiSkills Training Program _f76a2f/input_Password_ctl00_CPHBody_txtPassword'), 
    'g0UGC7x96WrTpjErhUuCTg==')

WebUI.click(findTestObject('Object Repository/Page_Sign up - DigiSkills Training Program _f76a2f/a_Please Enter Valid Password_ctl00_CPHBody_683754'))

WebUI.closeBrowser()

