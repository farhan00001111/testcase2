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

WebUI.navigateToUrl('https://web.facebook.com/r.php?entry_point=login&_rdc=11&_rdr#')

WebUI.setText(findTestObject('Object Repository/Page_Sign up for Facebook/input_concat(We couldn, , t create your acc_322ded'), 
    'farhan')

WebUI.setText(findTestObject('Object Repository/Page_Sign up for Facebook/input_concat(We couldn, , t create your acc_7d3ea4'), 
    'noor')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Sign up for Facebook/select_Date of birth_day'), '8', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Sign up for Facebook/select_Date of birth_month'), '3', 
    true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Sign up for Facebook/select_Date of birth_year'), '2004', 
    true)

WebUI.click(findTestObject('Object Repository/Page_Sign up for Facebook/input_Male_sex'))

WebUI.setText(findTestObject('Object Repository/Page_Sign up for Facebook/input_Your pronoun is visible to everyone_u_0_h_k'), 
    'farhannoor446@gmail.com')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Sign up for Facebook/input_Your pronoun is visible to everyone_p_18d461'), 
    'g0UGC7x96WrTpjErhUuCTg==')

WebUI.click(findTestObject('Object Repository/Page_Sign up for Facebook/button_Cookies Policy_u_0_n_Sz'))

WebUI.closeBrowser()

