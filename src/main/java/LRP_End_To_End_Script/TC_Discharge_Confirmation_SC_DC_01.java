package LRP_End_To_End_Script;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;
import commonMethods.Utils;



public class TC_Discharge_Confirmation_SC_DC_01 extends Keywords{
	
	public void Discharge_Confirmation_SC_DC_01(WebDriver driver, ExtentTest test,ExtentTest test1,String selected_dataset,Map<String, String> Excel_data,String url) {
		
		

		String testcase_Name="TC_Discharge_Confirmation_SC_DC_01";
		
		



		
//		String Username = Excel_data.get("Username");
//		String Password = Excel_data.get("Password");
		String search_module = Excel_data.get("Module_Search_DC");
		String agencyUser = Excel_data.get("Export_Agency_Code");
		String Servicecode = Excel_data.get("New_Service_code");
		String Add_Vessels = Excel_data.get("New_Vessels_code");
		String Boundinput = Excel_data.get("New_Bound_code");
		String portCode = Excel_data.get("delivery");
		String terminalCode = Excel_data.get("POD_Terminal_Input_Routing");
		String Bookingnumber = Excel_data.get("New_Booking_Number");
		String discharge_popup=Excel_data.get("discharge_popup");
		String date_Picker = Excel_data.get("DatePicker");
		String Activity_Date=Excel_data.get("StartDate");
		String Voyagenumber1=Excel_data.get("Voyagenumber1");
		
		String New_BL_Number = Excel_data.get("New_BL_Number");
		String Operation_Detail_Tracking = Excel_data.get("Operation_Detail_Tracking");
		Add_Vessels="";

		
		
		Extent_Start(testcase_Name, test, test1);
//		navigateUrl(driver, url);
		// Login
//		LRP_Login(driver, Username, Password);
      // Switch the Profile

//				Switch the Profile
		SwitchProfile(driver, agencyUser);
				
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
							
								
		// Module search
				
		moduleNavigate(driver, search_module);
				
				
				
        //	Select service
				
				Step_Start(1,"select the service, vessel, voyage, bound, port code, and terminal using easy search.", test, test1);
				List<String> vesselCodes = splitAndExpand(Vessels_text, ",");
				selectservice_Discharge(driver, Service_text, vesselCodes.get(0),Voyage_text, Bound_text, "", "");
				
					Step_End(1,"select the service, vessel, voyage, bound, port code, and terminal using easy search.", test, test1);

					
					Step_Start(2,"click show button.", test, test1);

					
					waitForElement(driver, Ddischargeshow_Button);
					click(driver, Ddischargeshow_Button);
		
					
					Step_End(2,"click show button.", test, test1);

					if(date_Picker.equalsIgnoreCase("Yes")) {
						
						selectDatePickerWithTime_DC(driver, Ddischarge_activity_date, Activity_Date);
						
						}
					Step_Start(3,"paste the captured book number in the book.no column to filter your booking.", test, test1);

					
					waitForElement(driver, Ddischarge_bookingnumber);

					click(driver, Ddischarge_bookingnumber);
					sendKeys(driver, Ddischarge_bookingnumber, Bookingnumber);
					
					Step_End(3,"paste the captured book number in the book.no column to filter your booking.", test, test1);

					
					Step_Start(4,"click select all button and make sure all the check box of the booking is selected.", test, test1);

					
					waitForElement(driver, Ddischargeselectall);
					click(driver, Ddischargeselectall);
					
					Step_End(4,"click select all button and make sure all the check box of the booking is selected.", test, test1);

					Step_Start(5,"click discharge confirmation button.", test, test1);

					waitForElement(driver, Ddischargeconfirmation_btn);
					click(driver, Ddischargeconfirmation_btn);
					
					Step_End(5,"click discharge confirmation button.", test, test1);

					Step_Start(6,"system will display the message as 'discharge is confirmed'.", test, test1);

					waitForPopup(driver, Popup_Message, discharge_popup);    
					String dischargeconfimationpopupmessage = getText(driver, Popup_Message);
					System.out.println(dischargeconfimationpopupmessage);
					
					if(discharge_popup.contains(dischargeconfimationpopupmessage)) {                                                                                                                  
						System.out.println("Matched || " + " Expected Report Activity POPUP is : " + dischargeconfimationpopupmessage + " || Actual Report Activity POPUP is : " + discharge_popup);   
						Extent_pass_New(driver, "Matched || " + " Expected Report Activity POPUP is : " + dischargeconfimationpopupmessage + " || Actual Report Activity POPUP is : " + discharge_popup, test, test1);
					}                                                                                                                                                                        
					else {                                                                                                                                                                   
						System.out.println("Not Matched || " + " Expected Report Activity POPUP is : " + dischargeconfimationpopupmessage + " || Actual Report Activity POPUP is : " + discharge_popup);        
						Extent_fail(driver, "Not Matched || " + " Expected Report Activity POPUP is : " + dischargeconfimationpopupmessage + " || Actual Report Activity POPUP is : " + discharge_popup, test,test1); 
					} 
						
					Step_End(6,"system will display the message as 'discharge is confirmed'.", test, test1);

					Extent_completed(testcase_Name, test, test1);
	}

}
