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

WebUI.click(findTestObject('1_Authentication/Manager_Login/btn_add_customer'))

WebUI.setText(findTestObject('2_Bank_Manager_Workflow/Add_Customer/input_first_name'), 'Agung')

WebUI.setText(findTestObject('2_Bank_Manager_Workflow/Add_Customer/input_last_name'), 'Priyadi')

WebUI.setText(findTestObject('2_Bank_Manager_Workflow/Add_Customer/input_post_code'), '15810')

WebUI.verifyElementVisible(findTestObject('2_Bank_Manager_Workflow/Add_Customer/btn_add_customer'))

WebUI.verifyElementPresent(findTestObject('2_Bank_Manager_Workflow/Add_Customer/btn_add_customer'), 0)

WebUI.click(findTestObject('2_Bank_Manager_Workflow/Add_Customer/btn_add_customer'))

WebUI.acceptAlert()

WebUI.takeFullPageScreenshot('C:\\Users\\User\\Katalon Studio\\XYZ Bank\\Screenshot\\Bank Manager\\Add Customer\\TC_Add Customer Valid.png')

