package LRP_End_To_End_Script;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;
import locators.Arrival_Notice_Locators;

public class TC_Manifest_Closure_SC_001 extends Keywords {
	public void Manifest_Closure_SC_001(WebDriver driver, ExtentTest test, ExtentTest test1,String selected_dataset,Map<String, String> Excel_data,String url){

		String testcase_Name="Manifest_Closure_SC_001";
		String module_ManifestClosure=Excel_data.get("Module_ManifestClosure");
		String dropdown_Condition=Excel_data.get("dropdown_Condition");
		String New_BL_Number=Excel_data.get("New_BL_Number");
		String GlobalSearchFilterOption_Invoice=Excel_data.get("GlobalSearchFilterOption_Invoice");
		String want_To_Close_Manifest_Popup=Excel_data.get("Want_To_Close_Manifest_Popup");
		String closure_Status_Header=Excel_data.get("Closure_Status_Header");
		String closure_Status=Excel_data.get("Closure_Status");
		String bl_Closed_Popup=Excel_data.get("BL_Closed_Popup");
		String AgencyUser = Excel_data.get("Agency_user");

		Extent_cal(test, test1, module_ManifestClosure);
		Step_Start(2, "Retrieve the BL using BL No. or Service/Vessel/Voyage/Bound in manifest closure module.", test, test1);
		SwitchProfile(driver, AgencyUser);
		moduleNavigate(driver, module_ManifestClosure);
		waitForElement(driver, by_BL_RadioButton_MCN);
		click(driver, by_BL_RadioButton_MCN);
		waitForDisplay(driver, bl_SearchButon_MCN);
		click(driver, bl_SearchButon_MCN);
		Step_Start(3, "Select the BL No. in the grid", test, test1);
		globalValueSearchWindow(driver, dropdown_Condition, GlobalSearchFilterOption_Invoice, New_BL_Number, "", "", "", "");
		Step_End(3, "Select the BL No. in the grid", test, test1);
		Step_End(2, "Retrieve the BL using BL No. or Service/Vessel/Voyage/Bound in manifest closure module.", test, test1);
		Step_Start(4, "Click Manifest button to close  manifest.", test, test1);
		waitForElement(driver, MCN_Closure_Table_Row);
		List<Map<String, String>> mcn_Closure_TableData = getTableData(driver, MCN_Closure_Table_Column, MCN_Closure_Table_Row);
		List<String> closureStatus = getValuesByHeader(mcn_Closure_TableData, closure_Status_Header);
		if(!closureStatus.get(0).equals(closure_Status)) {
			waitForElement(driver, select_Checkbox_MCN);
			checkBox(driver, select_Checkbox_MCN, "Yes");
			waitForElement(driver, closeManifest_Button_MCN);
			click(driver, closeManifest_Button_MCN);
			waitForPopup(driver, popup_Message, want_To_Close_Manifest_Popup);
			String actual_wantToClose_Popup = getText(driver, popup_Message);
			if(actual_wantToClose_Popup.trim().equals(want_To_Close_Manifest_Popup.trim())) {
				System.out.println("Matched || Expected Pop-up Message is : "+want_To_Close_Manifest_Popup+" || Actual Pop-up Message is : "+actual_wantToClose_Popup);
				Extent_pass_New(driver, "Matched || Expected Pop-up Message is : "+want_To_Close_Manifest_Popup+" || Actual Pop-up Message is : "+actual_wantToClose_Popup, test, test1);
				click(driver, popup_Message_Yes_Button);
			}else {
				System.out.println("Not Matched || Expected Pop-up Message is : "+want_To_Close_Manifest_Popup+" || Actual Pop-up Message is : "+actual_wantToClose_Popup);
				Extent_fail(driver, "Not Matched || Expected Pop-up Message is : "+want_To_Close_Manifest_Popup+" || Actual Pop-up Message is : "+actual_wantToClose_Popup, test, test1);
			}
			waitForPopup(driver, popup_Message,bl_Closed_Popup);
			String actual_Closed_Popup = getText(driver, popup_Message);
			if(actual_Closed_Popup.trim().equals(bl_Closed_Popup.trim())) {
				System.out.println("Matched || Expected Pop-up Message is : "+bl_Closed_Popup+" || Actual Pop-up Message is : "+actual_Closed_Popup);
				Extent_pass_New(driver, "Matched || Expected Pop-up Message is : "+bl_Closed_Popup+" || Actual Pop-up Message is : "+actual_Closed_Popup, test, test1);
				click(driver, popup_Message_Ok_Button);
			}else {
				System.out.println("Not Matched || Expected Pop-up Message is : "+bl_Closed_Popup+" || Actual Pop-up Message is : "+actual_Closed_Popup);
				Extent_fail(driver, "Not Matched || Expected Pop-up Message is : "+bl_Closed_Popup+" || Actual Pop-up Message is : "+actual_Closed_Popup, test, test1);
			}
		}

}}
