package LRP_End_To_End_Script;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;

public class TC_Port_Group_Mapping_001 extends Keywords{
	public void Port_Group_Mapping_001(WebDriver driver, ExtentTest test, ExtentTest test1,
			String selected_dataset, Map<String, String> Excel_data, String url) {

		String test_Case_Name = "TC_Port_Group_Creation_001";

	
	
		

		String username = Excel_data.get("Username");
		String CRO_search_condition =Excel_data.get("CRO_search_condition");
		String Port_Group_Mapping_Module =Excel_data.get("Port_Group_Mapping_Module");
		String Group_Code_Header =Excel_data.get("Group_Code_Header");
		String User_Name_Header =Excel_data.get("User_Name_Header");
		String Group_Code_New =Excel_data.get("Group_Code_New");
		
		
		


		Extent_Start(test_Case_Name, test, test1);

ResetProfile(driver);
	
	moduleNavigate(driver, Port_Group_Mapping_Module);
	newButton(driver);
	waitForElement(driver, User_Name_Search);
	click(driver, User_Name_Search);
	
	twoColumnMultipleSearchWindow(driver, User_Name_Header, CRO_search_condition, username);
	waitForElement(driver, Edit_Button_toolBar);
	click(driver, Edit_Button_toolBar);
	
	waitForElement(driver, Group_Code_Search);
	click(driver, Group_Code_Search);
	
	twoColumnMultipleSearchWindow(driver, Group_Code_Header, CRO_search_condition, Group_Code_New);
	
	waitForDisplay(driver, Close_Validation);
	if(isdisplayed(driver, Close_Validation)) {
		click(driver, Close_Validation);
	}
	
	
	
	
	String Normal_Status = getAttribute(driver, Normal_Button, "class");
	if(!Normal_Status.contains("active")) {
		click(driver, Normal_Button);
	}
	String Reefer_Status = getAttribute(driver, Reefer_Button, "class");
	if(!Reefer_Status.contains("active")) {
		click(driver, Normal_Button);
	}
	String special_Status = getAttribute(driver, Special_Button, "class");
	if(!special_Status.contains("active")) {
		click(driver, Normal_Button);
	}
	waitForElement(driver, Decision_Making_Checkbox);
	click(driver, Decision_Making_Checkbox);
	waitForElement(driver, Group_Mapping_Add);
	click(driver, Group_Mapping_Add);
	
	waitForElement(driver, Group_Mapping_Add);
	click(driver, Group_Mapping_Add);
	waitForElement(driver, SaveButton_ToolBar);
	click(driver, SaveButton_ToolBar);
	
	String Group_Mapping_save = getText(driver, Popup_Message);
	System.out.println("Group Mapping  was  Saved   :"+Group_Mapping_save );
	Extent_call(test, test1, "Group Mapping  was  Saved   :"+Group_Mapping_save );
	

		Extent_completed(test_Case_Name, test, test1);
		

	
	
	
	
	

}}

