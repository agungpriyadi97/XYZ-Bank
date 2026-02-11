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

WebUI.callTestCase(findTestCase('1_Authentication/1.1_Login_Page/1.1.1_TC_LoginPage_UI'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('1_Authentication/Login_Page/btn_BankManagerLogin'))

WebUI.verifyElementVisible(findTestObject('1_Authentication/Manager_Login/btn_add_customer'))

WebUI.verifyElementPresent(findTestObject('1_Authentication/Manager_Login/btn_add_customer'), 0)

WebUI.verifyElementVisible(findTestObject('1_Authentication/Manager_Login/btn_customers'))

WebUI.verifyElementPresent(findTestObject('1_Authentication/Manager_Login/btn_customers'), 0)

WebUI.verifyElementVisible(findTestObject('1_Authentication/Manager_Login/btn_open_account'))

WebUI.verifyElementPresent(findTestObject('1_Authentication/Manager_Login/btn_open_account'), 0)

WebUI.takeScreenshot('C:\\Users\\User\\Katalon Studio\\XYZ Bank\\Screenshot\\Authentication\\Manager Login\\TC_Manager_Login_Success.png')

