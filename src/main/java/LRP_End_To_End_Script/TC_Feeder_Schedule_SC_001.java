package LRP_End_To_End_Script;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;
import locators.Arrival_Notice_Locators;

public class TC_Feeder_Schedule_SC_001 extends Keywords {
	
	public void Feeder_Schedule_SC_001(WebDriver driver, ExtentTest test, ExtentTest test1,String selected_dataset,Map<String, String> Excel_data,String url){

		String testcase_Name="TC_Feeder_Schedule_SC_001";

//		String username = Excel_data.get("Username");
//		String pass_word =Excel_data.get("Password");
	String Module_Feeder_Schedule = Excel_data.get("Module_Feeder_Schedule");
		String condition =Excel_data.get("Condition");
		String Vessel_Code_Search =Excel_data.get("Vessel_Code_Search");
		String Vessels_Code_Input =Excel_data.get("Vessels_Code_Input");
		String Service_Code_Header =Excel_data.get("Service_Code_Header");
		String Service_Code_new =Excel_data.get("Service_Code_new");
		String NoOfBound =Excel_data.get("bound");
		String Voyage_Number_Input =Excel_data.get("Voyage_Number_Input");
		String PortCodes = Excel_data.get("PortCodes");
		String TerminalCodes = Excel_data.get("TerminalCodes");
		String ColumnHeaders = Excel_data.get("ColumnHeaders_Feeder");
	String Operator_Header = Excel_data.get("Operator_Header");
	String Vendor_Code = Excel_data.get("Vendor_Code");
	String port_Search_Header = Excel_data.get("Port_Search_Header");
	String terminal_Search_Header = Excel_data.get("Terminal_Search_Header");
	String Operator_Code = Excel_data.get("Operator_Code");
	String Vendor_Code_Header = Excel_data.get("Vendor_Code_Header");
	String date_perform = Excel_data.get("date_perform");
	String Arrival_Date = Excel_data.get("Arrival_Date");
	String Departure_Date = Excel_data.get("Departure_Date");
	String date_Picker = Excel_data.get("DatePicker");	
	
	
	
		Extent_Start(testcase_Name, test, test1);


		
		Step_Start(2, " Search the module name Arrival Notice Freight Memo in module search", test, test1);

		moduleNavigate(driver, Module_Feeder_Schedule);
		Step_End(2, " Search the module name Arrival Notice Freight Memo in module search", test, test1);

		Step_Start(3, " Click the new button on tool bar", test, test1);
		newButton(driver);
		waitForElement(driver, FS_Vessel_Search);
		click(driver, FS_Vessel_Search);
		twoColumnSearchWindow(driver, Vessel_Code_Search, condition, Vessels_Code_Input);
		waitForElement(driver, FS_Serice_Code_Search);
		click(driver, FS_Serice_Code_Search);
		twoColumnSearchWindow(driver, Service_Code_Header, condition, Service_Code_new);
		
		waitForElement(driver, FS_Bound_Input);
		sendKeys(driver, FS_Bound_Input, NoOfBound);
		
		
		waitForElement(driver, FS_Voyage_Number_Input);
		sendKeys(driver, FS_Voyage_Number_Input, Voyage_Number_Input);
		
		waitForElement(driver, Vendor_Add_Button);
		click(driver, Vendor_Add_Button);
		twoColumnSearchWindow(driver, Vendor_Code_Header, condition, Vendor_Code);
		
		waitForElement(driver, operator_Search);
		click(driver, operator_Search);
		twoColumnSearchWindow(driver, Operator_Header, condition, Operator_Code);
		
		
		
		waitForElement(driver, FS_Show_button);
		click(driver, FS_Show_button);
		
		List<String> port_CodeValues = splitAndExpand(PortCodes, ",");
		List<String> terminalCode_Values = splitAndExpand(TerminalCodes, ",");
		for (int i = 1; i <= port_CodeValues.size(); i++) {
			
			String portSearchButtonIteration = String.format(Port_Search_Button, i);
			waitForDisplay(driver, portSearchButtonIteration);
			click(driver, portSearchButtonIteration);
			twoColumnSearchWindow(driver, port_Search_Header, condition, port_CodeValues.get(i-1));
			Extent_call(test, test1, "Select the port using port search icon");
			waitForDisplay(driver, marineDistance_Frame);
			if (isdisplayed(driver, marineDistance_Frame)) {
				waitForElement(driver, marineDistance_Ok_Button);
				click(driver, marineDistance_Ok_Button);
			}
			String terminalSearchButtonIteration = String.format(Terminal_Search_Button, i);
			waitForDisplay(driver, terminalSearchButtonIteration);
			click(driver, terminalSearchButtonIteration);
			Extent_call(test, test1, "Select the terminal Using the terminal Search Icon");
			twoColumnSearchWindow(driver, terminal_Search_Header, condition, terminalCode_Values.get(i-1));
			
			if (i != port_CodeValues.size()) {
				String agGrid_PlusIconIteration = String.format(Add_Grid_Port, i);
				waitForElement(driver, agGrid_PlusIconIteration);
				click(driver, agGrid_PlusIconIteration);
			}
		}
		
		
		
		
		
		
	
	
		if(date_perform.equals("YES")) {
			reArrangeAG_GridColumnsWithoutCheckbox(driver, ColumnHeaders);
			List<String> Arrival_Dates = splitAndExpand(Arrival_Date, ",");
			List<String> Departure_Dates = splitAndExpand(Departure_Date, ",");

			for (int i = 1; i <= port_CodeValues.size(); i++) {
				String arrivalField = String.format(Arrival_Date_l, i-1);
				waitForElement(driver, arrivalField);
				doubleClick(driver, arrivalField);
				String actualArrivalDate = Arrival_Dates.get(i-1);
				if(date_Picker.equalsIgnoreCase("Yes")) {
					
					selectDatePickerWithTime_Feeder(driver, arrivalField, actualArrivalDate);
				}else {
					if(actualArrivalDate.contains("-")) {
						String arr_DockDate1=actualArrivalDate.replace("-", "/");
						waitForElement(driver, arrivalField);
						click(driver,arrivalField);
						waitForElement(driver, arrivalField);
						clearAndType(driver, arrivalField, arr_DockDate1);
					}else {
						click(driver,arrivalField);
						waitForElement(driver, arrivalField);
						clearAndType(driver, arrivalField, actualArrivalDate);	
					}
					waitForElement(driver, calenderclosebutton_SPF);
					click(driver, calenderclosebutton_SPF);
				}

				String departureField = String.format(Departure_Date_l, i-1);
				waitForElement(driver, departureField);
				click(driver, departureField);
				waitForDisplay(driver, popup_Message_Ok_Button);
				if(isdisplayed(driver, popup_Message_Ok_Button)) {
					click(driver, popup_Message_Ok_Button);
				}
				waitForElement(driver, departureField);
				doubleClick(driver, departureField);
				String actualDepartureDate = Departure_Dates.get(i-1);
				if(date_Picker.equalsIgnoreCase("Yes")) {
					selectDatePickerWithTime_Feeder(driver, departureField, actualDepartureDate);
				}else {
					if(actualDepartureDate.contains("-")) {
						String arr_DockDate1=actualDepartureDate.replace("-", "/");
						waitForElement(driver, departureField);
						click(driver,departureField);
						waitForElement(driver, departureField);
						clearAndType(driver, departureField, arr_DockDate1);
					}else {
						click(driver,departureField);
						waitForElement(driver, departureField);
						clearAndType(driver, departureField, actualDepartureDate);	
					}
					waitForElement(driver, calenderclosebutton_SPF);
					click(driver, calenderclosebutton_SPF);
				}
				waitForElement(driver, arrivalField);
				click(driver, arrivalField);
				waitForDisplay(driver, popup_Message_Ok_Button);
				if(isdisplayed(driver, popup_Message_Ok_Button)) {
					click(driver, popup_Message_Ok_Button);
				}
			}}
			
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

}}
