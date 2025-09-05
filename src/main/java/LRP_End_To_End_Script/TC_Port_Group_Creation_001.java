package LRP_End_To_End_Script;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;
import commonMethods.TestNgXml;
import commonMethods.Testcases;
import commonMethods.Utils;

public class TC_Port_Group_Creation_001 extends Keywords {
	
	
	public void Port_Group_Creation_001(WebDriver driver, ExtentTest test, ExtentTest test1,
			String selected_dataset, Map<String, String> Excel_data, String url) {

		String test_Case_Name = "TC_Port_Group_Creation_001";

	
	
		


		String origin1 = Excel_data.get("origin");
		String delivery1 = Excel_data.get("delivery");
		String Condition_Value = Excel_data.get("dropdown_Condition");
		String Port_Group_Creation_Module =Excel_data.get("Port_Group_Creation_Module");
		String Load_Pord_Header =Excel_data.get("Load_Pord_Header");
		String Discharge_Port_Header =Excel_data.get("Discharge_Port_Header");
		String Port_Code_Header =Excel_data.get("Port_Code_Header");
		String CRO_search_condition =Excel_data.get("CRO_search_condition");
		String Load_Country_Search_Header =Excel_data.get("Load_Country_Search_Header");
		String Load_Country =Excel_data.get("Load_Country");
		String Discharge_Country =Excel_data.get("Discharge_Country");
		String Group_Description =Excel_data.get("Group_Description");
	
		


		Extent_Start(test_Case_Name, test, test1);

ResetProfile(driver);
			moduleNavigate(driver, Port_Group_Creation_Module);
			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);
			globalValueSearchWindow1(driver, Condition_Value, Load_Pord_Header, origin1, Discharge_Port_Header, delivery1,"", "");

if(isdisplayed(driver, retrivedGlobalValue)) {
	click(driver, retrivedGlobalValue);
	waitForElement(driver, SelectButton);
	click(driver, SelectButton);
	elementnotvisible1(driver, SelectButton);
	
	String Group_Code = getAttribute(driver, Group_Code_Input, "value");
	System.out.println("Group Code was already Saved As  :"+Group_Code );
	Extent_call(test, test1, "Group Code was already Saved As  :"+Group_Code);
	Excel_data.put("Group_Code_New", Group_Code);
	String testCaseName1 = Testcases.TestCaseName;
	String TC_File_Path = TestNgXml.getfilePath_FromExecution().get(testCaseName1);
	String TC_Sheet_Name = TestNgXml.getsheetName_FromExecution().get(testCaseName1);
	Utils.writeOrUpdateExcelValue(TC_File_Path,TC_Sheet_Name, testCaseName1, Testcases.dataSet, "Group_Code_New", Group_Code);
}else {
	
	
	waitForElement(driver, Global_Search_Close);
	click(driver, Global_Search_Close);
	newButton(driver);
	waitForElement(driver, Load_And_Discharge_Button);
	click(driver, Load_And_Discharge_Button);
	waitForElement(driver, First_Port_Search);
	click(driver, First_Port_Search);
	twoColumnMultipleSearchWindow(driver, Load_Country_Search_Header, CRO_search_condition, Load_Country);
	waitForElement(driver, First_Port_Add);
	click(driver, First_Port_Add);
	twoColumnMultipleSearchWindow(driver, Port_Code_Header, CRO_search_condition, origin1);
	
	
	waitForElement(driver, Second_Port_Search);
	click(driver, Second_Port_Search);
	twoColumnMultipleSearchWindow(driver, Load_Country_Search_Header, CRO_search_condition, Discharge_Country);
	waitForElement(driver, Second_Port_Add);
	click(driver, Second_Port_Add);
	twoColumnMultipleSearchWindow(driver, Port_Code_Header, CRO_search_condition, delivery1);
	
	
	waitForElement(driver, Group_Description_Input);
	sendKeys(driver, Group_Description_Input, Group_Description);
	
	waitForElement(driver, SaveButton_ToolBar);
	click(driver, SaveButton_ToolBar);
	
	String Group_Code_save = getText(driver, Popup_Message);
	System.out.println("Group Code was  Saved   :"+Group_Code_save );
	Extent_call(test, test1, "Group Code was  Saved   :"+Group_Code_save);
	
	String Group_Code = getAttribute(driver, Group_Code_Input, "value");
	System.out.println("Group Code was already Saved As  :"+Group_Code );
	Extent_call(test, test1, "Group Code was  Saved As  :"+Group_Code);
	Excel_data.put("Group_Code_New", Group_Code);
	String testCaseName1 = Testcases.TestCaseName;
	String TC_File_Path = TestNgXml.getfilePath_FromExecution().get(testCaseName1);
	String TC_Sheet_Name = TestNgXml.getsheetName_FromExecution().get(testCaseName1);
	Utils.writeOrUpdateExcelValue(TC_File_Path,TC_Sheet_Name, testCaseName1, Testcases.dataSet, "Group_Code_New", Group_Code);
}
	Extent_completed(test_Case_Name, test, test1);
	
	
}}
