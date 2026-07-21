package messageControl

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class messageControl {
	
	
    //An escape function for exiting from the sales page to the home page after a potential fail  
	@Keyword		
	def saleEscape(boolean warningAvailable) {
           
		Mobile.tap(findTestObject('Object Repository/dynamic-button-object',[('button-name'):'Fiş İptal']), 0)	
		  if(Mobile.verifyElementExist(findTestObject('Object Reposity/dynamic-button-object-image',[('icon-id'):'levelIcon']), 0)) {
			  if(Mobile.verifyElementExist(findTestObject('Object Repository/dynamic-button-object',[('button-name'):'Kapat']),0)) {
				  Mobile.tap(findTestObject('Object Repository/dynamic-button-object',[('button-name'):'Kapat']),0)
			  }else {
				  Mobile.tap(findTestObject('Object Repository/dynamic-button-object',[('button-name'):'Evet']),0)
				  
			  }			  
		  }	else {
			  Mobile.tap(findTestObject('Object Repository/dynamic-button-object-image',[('icon-id'):'home']),0)
			  
		  }
		
	}
	
	
	
	
	def cashierAdminLogin() {
		
		    boolean adminLogin = Mobile.verifyElementExist(findTestObject('Object Repository/dynamic-label-object',[('text'):'Kasiyer Girişi']), 0)
			boolean cashierLogin = Mobile.verifyElementExist(findTestObject('Object Repository/dynamic-label-object',[('text'):'Yönetici Girişi']), 0)
			
			if(cashierLogin) {
				//Select the cashier
				//Open the cashier spinner menu
				Mobile.tap(findTestObject('Object Repository/dynamic-textbox-object',[('kutu_id'):'cashierSpinner']), 1)
				//Select cashier a
				Mobile.tap(findTestObject('Object Repository/dynamic-button-object',[('buton_adi'):'a']),1)
				//Click on the password textbox
				Mobile.tap(findTestObject('Object Repository/dynamic-textbox-object',[('kutu_id'):'cashierPasswordEditText']), 0)
				//Enter password
				Mobile.delay(0.5)
				Mobile.tapAtPosition(150, 800)
				Mobile.delay(0.25)
				Mobile.tapAtPosition(350, 800)
				Mobile.delay(0.25)
				Mobile.tapAtPosition(550, 800)
				Mobile.delay(0.25)
				Mobile.tapAtPosition(150, 900)
				//Confirm login
				Mobile.tap(findTestObject('Object Repository/dynamic-button-object',[('buton_adi'):'Giriş']),0)
			}else {
		
			//Click on the password textbox
			Mobile.tap(findTestObject('Object Repository/dynamic-textbox-object',[('kutu_id'):'cashierPasswordEditText']), 0)
			//Enter password
			Mobile.delay(0.5)
			Mobile.tapAtPosition(150, 800)
			Mobile.delay(0.25)
			Mobile.tapAtPosition(350, 800)
			Mobile.delay(0.25)
			Mobile.tapAtPosition(550, 800)
			Mobile.delay(0.25)
			Mobile.tapAtPosition(150, 900)
			//Confirm login
			Mobile.tap(findTestObject('Object Repository/dynamic-button-object',[('buton_adi'):'Giriş']),0)
			
		    }
	}
	
}































