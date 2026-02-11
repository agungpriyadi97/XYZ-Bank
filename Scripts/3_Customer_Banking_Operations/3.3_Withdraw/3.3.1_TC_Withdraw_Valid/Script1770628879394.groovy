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
import org.openqa.selenium.By as By
import org.openqa.selenium.support.ui.Select as Select
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory

WebUI.callTestCase(findTestCase('1_Authentication/1.1_Login_Page/1.1.1_TC_LoginPage_UI'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('1_Authentication/1.1_Login_Page/1.1.2_TC_LoginPage_Buttons'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('1_Authentication/1.3_Customer_Login/1.3.1_TC_Customer_Login_Success'), [:], FailureHandling.STOP_ON_FAILURE)

// Select customer
WebUI.selectOptionByIndex(findTestObject('1_Authentication/Customer_Login/opciton_select_user'), '1', FailureHandling.STOP_ON_FAILURE)

// Get selected customer TEXT
def driver = DriverFactory.getWebDriver()

def select = new Select(driver.findElement(By.xpath('//select[@id=\'userSelect\']')))

String selectedCustomer = select.getFirstSelectedOption().getText()

println('Selected Customer = ' + selectedCustomer)

// Login
WebUI.click(findTestObject('1_Authentication/Customer_Login/btn_login'))

// Get displayed customer
String displayedCustomer = WebUI.getText(findTestObject('3_Customer_Banking_Operations/Account/txt_customer_name'))

println('Displayed Customer = ' + displayedCustomer)

WebUI.verifyMatch(displayedCustomer, selectedCustomer, true)

// Validate displayed customer matches selected dropdown value
assert displayedCustomer.equalsIgnoreCase(selectedCustomer)

WebUI.verifyElementVisible(findTestObject('3_Customer_Banking_Operations/Withdraw/btn_withdrawl'))

WebUI.verifyElementPresent(findTestObject('3_Customer_Banking_Operations/Withdraw/btn_withdrawl'), 0)

WebUI.click(findTestObject('3_Customer_Banking_Operations/Withdraw/btn_withdrawl'))

WebUI.verifyElementVisible(findTestObject('3_Customer_Banking_Operations/Withdraw/input_amount_withdrawl'))

WebUI.verifyElementPresent(findTestObject('3_Customer_Banking_Operations/Withdraw/input_amount_withdrawl'), 0)

WebUI.setText(findTestObject('3_Customer_Banking_Operations/Withdraw/input_amount_withdrawl'), '15000000')

WebUI.verifyElementVisible(findTestObject('3_Customer_Banking_Operations/Withdraw/btn_save_withdrawl'))

WebUI.verifyElementPresent(findTestObject('3_Customer_Banking_Operations/Withdraw/btn_save_withdrawl'), 0)

WebUI.click(findTestObject('3_Customer_Banking_Operations/Withdraw/btn_save_withdrawl'))

WebUI.verifyElementVisible(findTestObject('3_Customer_Banking_Operations/Deposit/verifikasi_succes'), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementText(findTestObject('3_Customer_Banking_Operations/Deposit/verifikasi_succes'), 'Transaction Failed. You can not withdraw amount more than the balance.')

WebUI.takeFullPageScreenshot('C:\\Users\\User\\Katalon Studio\\XYZ Bank\\Screenshot\\Customer Banking Operations\\Withdraw\\TC_Withdraw_valid.png')
