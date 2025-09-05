package LRP_End_To_End_Script;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;
import commonMethods.Utils;

public class TC_Discharge_Reconciliation_MD11 extends Keywords{
	public void Discharge_Reconciliation_MD11(WebDriver driver, ExtentTest test, ExtentTest test1,
			String selected_dataset, Map<String, String> Excel_data, String url) {

		String test_Case_Name = "TC_Discharge_Planning";

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String Discharge_planning_DP = Excel_data.get("Discharge_Recon_Module");
		String Service_Input = Excel_data.get("Service_Input");
		String Vessel_Input = Excel_data.get("Vessel_Input");
		String Voyage_Input = Excel_data.get("Voyage_Input");
		String Voyagenumber1 = Excel_data.get("Voyagenumber1");
		String Port_Input = Excel_data.get("Port_Input");
		String Plan_Options= Excel_data.get("Plan_Type");
		String Boundinput = Excel_data.get("Boundinput");
		String Service = Excel_data.get("Service_Code_new");
		String New_BL_Number = Excel_data.get("New_BL_Number");
		String Operation_Detail_Tracking = Excel_data.get("Operation_Detail_Tracking");
		String AgencyUser = Excel_data.get("Export_Agency_Code");
		String Discharge_Planning_Module = Excel_data.get("Discharge_Planning_Module");
		String New_Booking_Number = Excel_data.get("New_Booking_Number");
		String Expected_Reconciliation_Selected = Excel_data.get("Expected_Reconciliation_Selected");
		String Operation_Detail_Tracking_Module = Excel_data.get("Operation_Detail_Tracking_Module");


		Extent_Start(test_Case_Name, test, test1);
	
// operation detial tracking
		
		moduleNavigate(driver, Operation_Detail_Tracking);	
		
		waitForElement(driver, Bl_Number_Search);
		sendKeys(driver, Bl_Number_Search, New_BL_Number);
		waitForElement(driver, Bl_Number_Search_Show);
		click(driver, Bl_Number_Search_Show);
		waitForDisplay(driver, Scroll_Discharge_Detial);
		scrollUsingElement(driver, Scroll_Discharge_Detial);
		waitForDisplay(driver, Scroll_Discharge_Detial_1);
		scrollUsingElement(driver, Scroll_Discharge_Detial_1);
		horizontalscroll(driver, Scroll_Discharge_Detial_1, 3000);
		scrollUsingElement(driver, Discharge_Service_Text);

		 String Service_text=getText(driver, Discharge_Service_Text);
		 String Vessels_text=getText(driver, Discharge_Vessels_Text);
		 String Voyage_text=getText(driver, Discharge_Voyage_Text);
		 String Bound_text=getText(driver, Discharge_Bound_Text);
		 
		 
		 Excel_data.put("New_Service_code", Service_text);
			Utils.writeOrUpdateExcelValue("TestData_End_to_End", "End_To_End_SC001", "TC_End_To_End_SC001", "Dataset1", "New_Service_code",Service_text);
		
			 
			 Excel_data.put("New_Vessels_code", Vessels_text);
				Utils.writeOrUpdateExcelValue("TestData_End_to_End", "End_To_End_SC001", "TC_End_To_End_SC001", "Dataset1", "New_Vessels_code",Vessels_text);
			
				 
				 Excel_data.put("New_Voyage_code", Voyage_text);
					Utils.writeOrUpdateExcelValue("TestData_End_to_End", "End_To_End_SC001", "TC_End_To_End_SC001", "Dataset1", "New_Voyage_code",Voyage_text);
				
					 
					 Excel_data.put("New_Bound_code", Bound_text);
						Utils.writeOrUpdateExcelValue("TestData_End_to_End", "End_To_End_SC001", "TC_End_To_End_SC001", "Dataset1", "New_Bound_code",Bound_text);
					
						
		Step_Start(2, "Open Discharge Reconciliation Module", test, test1);
		
		SwitchProfile(driver, AgencyUser);
		moduleNavigate(driver, Discharge_planning_DP);
		Step_End(2, "Open Discharge Reconciliation Module", test, test1);
		
		Step_Start(3, " Enter the service,Vessel, Voyage, Bound, Port and Terminal.", test, test1);
		waitForElement(driver, Service_input_field_DP);
		sendKeys(driver, Service_input_field_DP, Service_text);
	    waitForElement(driver, Vessel_input_field_DP);
	    sendKeys(driver, Vessel_input_field_DP, Vessels_text);
	    waitForElement(driver, Voyage_input_field_DP);
        sendKeys(driver, Voyage_input_field_DP, Voyage_text);
        waitForElement(driver, Bound_input_field_DP);
        sendKeys(driver, Bound_input_field_DP, Bound_text);
//		if (!Port_Input.equals("")) {
//		waitForElement(driver, Grid_scroll_DP);
//	    scrollUsingElement(driver, Grid_scroll_DP);
//	    horizontalscroll(driver, Grid_scroll_DP, 300);
//	    click1(driver, Grid_scroll_port_DP);
//		sendKeys(driver, Grid_scroll_port_DP, Port_Input);
//		waitForElement(driver,Grid_terminal_DP);
//		sendKeys(driver,Grid_terminal_DP,Terminal_Input );
//		
//		}
 	  waitForElement(driver, Grid_selectbutton_DP);
	  click(driver, Grid_selectbutton_DP);
     	Step_End(3, " Enter the service,Vessel, Voyage, Bound, Port and Terminal.", test, test1);

     	Step_Start(4, "Select the Plan as ALL/Local/Transhipment.,", test, test1);
	   waitForElement(driver,Plan_option_DP);
 	   click(driver, Plan_option_DP);
       formatLocatorClick(driver,Plan_optionSelect_DP ,Plan_Options );
	   Step_End(4, " Select the Plan as ALL/Local/Transhipment.,", test, test1);
	   
	   waitForElement(driver,Filter_Plan);
 	   click(driver, Filter_Plan);
 	   waitForElement(driver,Filter_Book_Num_Input);
 	   sendKeys(driver, Filter_Book_Num_Input, New_Booking_Number);
 	   
	   
 	   waitForDisplay(driver,Select_All_Check_Box);
 	   click(driver, Select_All_Check_Box);
	   
	   
	   
	   
	   Step_Start(5, "Click on Reconciliation Command Button,", test, test1);
	   
	   waitForElement(driver,Dis_Plan_Button);
 	   click(driver, Dis_Plan_Button);
	   
		
	   
	   
Extent_completed(test_Case_Name, test, test1);
	
		}
	}


