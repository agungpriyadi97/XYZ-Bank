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

WebUI.callTestCase(findTestCase('1_Authentication/1.1_Login_Page/1.1.2_TC_LoginPage_Buttons'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('1_Authentication/1.2_Manager_Login/1.2.1_TC_Manager_Login_Success'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('2_Bank_Manager_Workflow/Open_Account/btn_open_account'))

WebUI.selectOptionByLabel(findTestObject('2_Bank_Manager_Workflow/Open_Account/input_customer'), 'Harry Potter', false)

// Select Currency
WebUI.selectOptionByLabel(findTestObject('2_Bank_Manager_Workflow/Open_Account/input_currency'), 'Dollar', false)

WebUI.verifyElementVisible(findTestObject('2_Bank_Manager_Workflow/Open_Account/btn_process'))

WebUI.verifyElementPresent(findTestObject('2_Bank_Manager_Workflow/Open_Account/btn_process'), 0)

WebUI.click(findTestObject('2_Bank_Manager_Workflow/Open_Account/btn_process'))

WebUI.acceptAlert()

WebUI.takeFullPageScreenshot('C:\\Users\\User\\Katalon Studio\\XYZ Bank\\Screenshot\\Bank Manager\\Open Account\\TC_Open Account Valid.png')
