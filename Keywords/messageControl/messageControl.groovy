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
	def static saleEscape(boolean warningAvailable) {
           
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
	
	
	
	@Keyword
	def static cashierAdminLogin() {
		
		    boolean cashierLogin = Mobile.verifyElementExist(findTestObject('Object Repository/dynamic-label-object',[('text'):'Kasiyer Girişi']), 1, FailureHandling.OPTIONAL)
						
			if(cashierLogin) {
				//Select the cashier
				//Open the cashier spinner menu
				Mobile.tap(findTestObject('Object Repository/dynamic-textbox-object',[('txtbox-id'):'cashierSpinner']), 1)
				//Select cashier a
				Mobile.tap(findTestObject('Object Repository/dynamic-button-object',[('button-name'):'a']),1)
				//Click on the password textbox
				Mobile.tap(findTestObject('Object Repository/dynamic-textbox-object',[('txtbox-id'):'cashierPasswordEditText']), 0)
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
				Mobile.tap(findTestObject('Object Repository/dynamic-button-object',[('button-name'):'Giriş']),0)
				return
			}else {
		
			//Click on the password textbox
			Mobile.tap(findTestObject('Object Repository/dynamic-textbox-object',[('txtbox-id'):'cashierPasswordEditText']), 0)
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
			Mobile.tap(findTestObject('Object Repository/dynamic-button-object',[('button-name'):'Giriş']),0)
			return
			
		    }
	}
	
	
	
	
	@Keyword
	
	def static paymentError() {
		if(Mobile.verifyElementExist(findTestObject('Object Repository/dynamic-label-object',[('text'):'Ödeme Türü']), 0)) {
			return
		}else {
			Mobile.tap(findTestObject('Object Repository/dynamic-button-object-image',[('icon-id'):'home']),0)			
			Mobile.tap(findTestObject('Object Repository/dynamic-button-object',[('button-name'):'Fiş İptal']), 0.5)		
			Mobile.tap(findTestObject('Object Repository/dynamic-button-object',[('button-name'):'Evet']),0.5)			
			Mobile.tap(findTestObject('Object Repository/dynamic-button-object-image',[('icon-id'):'home']),5)				
		}
	} 

	
	
	
	//Tap a button referring the text on it
	@Keyword
	def static btnClick(String btnName) {
		
		Mobile.tap(findTestObject('Object Repository/dynamic-button-object', [('button-name') : btnName]), 5)
	}

	
	//Click on a button referring the sibling label under the same parent widget
	@Keyword
	def static indexBtnClick(String btnName,String id) {
		
		Mobile.tap(findTestObject('Object Repository/dynamic-index-button-object', [('ref-name') : btnName,('btn-id'):id]), 5)
	}
	
	//Tap a button that does not contain text on
	@Keyword
	def static imageBtnClick(String btnIcon) {
		
		Mobile.tap(findTestObject('Object Repository/dynamic-button-object-image', [('icon-id') : btnIcon]), 5)
	}
	
	//Click on a text box for editing the text
	@Keyword
	def static txtboxClick(String btnName) {
		
		Mobile.tap(findTestObject('Object Repository/dynamic-textbox-object', [('txtbox-id') : btnName]), 5)
	}
	
	//Detect a message thrown 
	@Keyword
    def static String detectMessage() {
        
        boolean messageDetect = Mobile.verifyElementExist(findTestObject('Object Repository/dynamic-message-object'), 5, FailureHandling.OPTIONAL)
        
        if (messageDetect) {
            String messageText = Mobile.getText(findTestObject('Object Repository/dynamic-message-object'), 5)
            return messageText
            
        } else {
            
            return "" 
        }
    }
	
	//Detect a text to validate position or else
	@Keyword
	def static labelDetect(String text) {
		
		Mobile.tap(findTestObject('Object Repository/dynamic-label-object', [('text') : text]), 5)
	}
	
	
}


































