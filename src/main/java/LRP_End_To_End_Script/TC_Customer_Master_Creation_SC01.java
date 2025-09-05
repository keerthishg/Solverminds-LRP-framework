package LRP_End_To_End_Script;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;
import commonMethods.TestNgXml;
import commonMethods.Testcases;
import commonMethods.Utils;

public class TC_Customer_Master_Creation_SC01 extends Keywords {

	public void Customer_Master_Creation_SC01(WebDriver driver, ExtentTest test, ExtentTest test1,
			String Selected_dataset, Map<String, String> Excel_data, String url) throws Exception {

		String testcaseName = "TC_Customer_Master_Creation_SC01";

		String Condition = Excel_data.get("Condition");
		String Country_Header_CM = Excel_data.get("Country_Header_CM");
		String CustomerMaster = Excel_data.get("CustomerMaster_Input");
		String CountryName = Excel_data.get("CountryName");
		String CustomerName1 = Excel_data.get("CustomerName_Input");
		String CustomerAddress1 = Excel_data.get("CustomerAddress_Input");
		String statecode = Excel_data.get("StateCode_Input");
		String cityName = Excel_data.get("City_Input");
		String emailText = Excel_data.get("EmailText_Input");
		String phoneNo = Excel_data.get("PhNo_Input");
		String taxs1 = Excel_data.get("Tax_1");
		String search_dis1 = Excel_data.get("search_dis1");
		String City_Name_Header = Excel_data.get("City_Name_Header");
		String expected_popup = Excel_data.get("Expected_popup");
		String loc_select = Excel_data.get("loc_select");
		String freeSezNo = Excel_data.get("freeSezNo");
		String bondNo = Excel_data.get("bondNo");
		String zipCod = Excel_data.get("zipCod");
		String Description_Header_CM = Excel_data.get("Description_Header_CM");
		String StartDate = Excel_data.get("StartDate");
		String Customer_Status_CM = Excel_data.get("Customer_Status_CM");
		String Location_Header_CM = Excel_data.get("Location_Header_CM");
		String Sales_rep_Pop = Excel_data.get("Sales_rep_Pop");
		String Sales_Rep_Code_Header = Excel_data.get("Sales_Rep_Code_Header");
		String Sales_Rep_Code = Excel_data.get("Sales_Rep_Code");
		String State_Code_Header = Excel_data.get("State_Code_Header");

		Extent_Start(testcaseName, test, test1);
		moduleNavigate(driver, CustomerMaster);
		newButton(driver);
		waitForElement(driver, searchButton);
		click(driver, searchButton);
		twoColumnSearchWindow(driver, Country_Header_CM, Condition, CountryName);
		
		String Customername = generateChecksumForService(CustomerName1);
		String testCaseName1 = Testcases.TestCaseName;
		String TC_File_Path = TestNgXml.getfilePath_FromExecution().get(testCaseName1);
		String TC_Sheet_Name = TestNgXml.getsheetName_FromExecution().get(testCaseName1);
		Utils.writeOrUpdateExcelValue(TC_File_Path,TC_Sheet_Name, testCaseName1, Testcases.dataSet, "CustomerName_Input", Customername);
		
		
		
		waitForElement(driver, userName1);
		sendKeys(driver, userName1, CustomerName1);
		
		
		String CustomerAdd = generateChecksumForService(CustomerAddress1);
		String testCaseName11 = Testcases.TestCaseName;
		String TC_File_Path1 = TestNgXml.getfilePath_FromExecution().get(testCaseName11);
		String TC_Sheet_Name1 = TestNgXml.getsheetName_FromExecution().get(testCaseName11);
		Utils.writeOrUpdateExcelValue(TC_File_Path1,TC_Sheet_Name1, testCaseName11, Testcases.dataSet, "CustomerAddress_Input", CustomerAdd);
		
		
		
		waitForElement(driver, customerAddress);
		sendKeys(driver, customerAddress, CustomerAddress1);
//		waitForElement(driver, searchButton1);
//		click(driver, searchButton1);
//		
//		twoColumnSearchWindow(driver, State_Code_Header, Condition, statecode);
	
		waitForElement(driver, CitySearch);
		click(driver, CitySearch);
		twoColumnSearchWindow(driver, City_Name_Header, Condition, cityName);
		waitForElement(driver, LocSearch);
		click(driver, LocSearch);
		twoColumnSearchWindow(driver, Location_Header_CM, Condition, loc_select);
	
		waitForElement(driver, Customer_Status_DD);
		click(driver, Customer_Status_DD);
		formatLocatorClick(driver, DropDown_Select, Customer_Status_CM);

		waitForElement(driver, ZipCheckbox1);
		click(driver, ZipCheckbox1);

		waitForElement(driver, Zipcode);
		sendKeys(driver, Zipcode, zipCod);

		waitForElement(driver, FreeCheckbox1);
		click(driver, FreeCheckbox1);

		waitForElement(driver, SezNo);
		sendKeys(driver, SezNo, freeSezNo);

		waitForElement(driver, BondNo);
		sendKeys(driver, BondNo, bondNo);

		waitForElement(driver, BondDate);
		click(driver, BondDate);

		waitForElement(driver, BondDate);
		selectDatePicker(driver, StartDate);
		
		
		

		waitForElement(driver, EmailText);
		sendKeys(driver, EmailText, emailText);

		waitForElement(driver, PhNo);
		sendKeys(driver, PhNo, phoneNo);

		waitForElement(driver, Email1);
		sendKeys(driver, Email1, emailText);

		mouseOverToElement(driver, CustomerType);
		waitForElement(driver, CustomerType);
		click(driver, CustomerType);

		
		
		String taxx = generateChecksumForService(taxs1);
		String testCaseName1111 = Testcases.TestCaseName;
		String TC_File_Path111 = TestNgXml.getfilePath_FromExecution().get(testCaseName1111);
		String TC_Sheet_Name111 = TestNgXml.getsheetName_FromExecution().get(testCaseName1111);
		Utils.writeOrUpdateExcelValue(TC_File_Path111,TC_Sheet_Name111, testCaseName1111, Testcases.dataSet, "Tax_1", taxx);
		
		
		twoColumnSearchWindowMultipleValue(driver, Description_Header_CM, Condition, search_dis1);
		waitForElement(driver, tax1);
		sendKeys(driver, tax1, taxs1);

		waitForElement(driver, Billing);
		click(driver, Billing);
		scrollBottom(driver);
		waitForElement(driver, checkbox1);
		click(driver, checkbox1);


		scrollTop(driver);
	waitForElement(driver, SaveButton);
	click(driver, SaveButton);
	waitForDisplay(driver, already_Exist_Yes);
	if (isdisplayed(driver, already_Exist_Yes)) {
		click(driver, already_Exist_Yes);
	}
	
	
	waitForPopup(driver, popup_Message, Sales_rep_Pop);
	String text1 = getText(driver, popup_Message);
	if(text1.equals(Sales_rep_Pop)) {

		click(driver, popup_Message_Ok_Button);
		scrollBottom(driver);
		waitForElement(driver, searchB);
		click(driver, searchB);
		twoColumnSearchWindow(driver, Sales_Rep_Code_Header, Condition, Sales_Rep_Code);
		waitForElement(driver, Add1);
		click(driver, Add1);
		scrollTop(driver);
		waitForElement(driver, SaveButton);
		click(driver, SaveButton);
		waitForDisplay(driver, already_Exist_Yes);
		if (isdisplayed(driver, already_Exist_Yes)) {
			click(driver, already_Exist_Yes);
		}
		
	}
	
	
	
	
	
	
	
	
	waitForPopup(driver, popup_CM, expected_popup);
	String text = getText(driver, popup_CM);

	if (text.equals(expected_popup)) {
		System.out.println("Expected popup : " + expected_popup + " || The Actual Popup : " + text);
		Extent_pass_New(driver, "Expected popup : " + expected_popup + " || The Actual Popup : " + text, test, test1);
	} else {
		System.out.println("Expected popup : " + expected_popup + " || The Actual Popup : " + text);
		Extent_fail(driver, "Expected popup : " + expected_popup + " || The Actual Popup : " + text, test, test1);
	}

	waitForElement(driver, Ok_Button);
	click(driver, Ok_Button);

	
	waitForElement(driver, Customer_Code_Field);
	String actual_Customer_Code_Value = getAttribute(driver, ColorV, "value");
	System.out.println("actual_system_Code_Value : "+actual_Customer_Code_Value);
	Excel_data.put("New_System_Code", actual_Customer_Code_Value);
	Utils.writeOrUpdateExcelValue("TestData_End_to_End", "End_To_End_SC001", "TC_End_To_End_SC001", "Dataset1", "New_System_Code",actual_Customer_Code_Value);

	Extent_completed(testcaseName, test, test1);

}
}
