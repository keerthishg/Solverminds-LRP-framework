package LRP_End_To_End_Script;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.ExtentTest;
import commonMethods.Keywords;
import commonMethods.TestNgXml;
import commonMethods.Testcases;
import commonMethods.Utils;
import locators.Bill_Of_Lading_Locators;
import locators.Booking_Locators;
import net.bytebuddy.asm.Advice.Enter;

public class TC_Booking_SC030 extends Keywords {
	public void Booking_SC030(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,
			Map<String, String> Excel_data, String url) throws InterruptedException {
		String test_Case_Name = "TC_Booking_SC030";


		String search_module = Excel_data.get("search_module_Booking");
		String agencyUser = Excel_data.get("Agency_user");
		String arg_party = Excel_data.get("New_System_Code");
		String origin = Excel_data.get("origin");
		String delivery = Excel_data.get("delivery");
		String rate_no = Excel_data.get("Srr_Number");
		String first_service_data = Excel_data.get("first_service_data");
		String Voyagenumber1 = Excel_data.get("Voyagenumber1");
		String Boundinput = Excel_data.get("Boundinput");
		String booking_draft_Color = Excel_data.get("booking_draft_Color");
		String booking_confirmed_Color = Excel_data.get("booking_confirmed_Color");
		String BL_saved_msg = Excel_data.get("BL_saved_msg");
		String BL_Updated_msg = Excel_data.get("BL_Updated_msg");
		String carrier_seal = Excel_data.get("carrier_seal");
		String shipper_seal = Excel_data.get("shipper_seal");
		String BL_available_msg = Excel_data.get("BL_available_msg");
		String Select_Options = Excel_data.get("Customer_type_copy_Select_Options");
		String equipment_Id = Excel_data.get("New_Equipment_ID");
		String Package_Input = Excel_data.get("Package_Input");
		String HS_Code_Input = Excel_data.get("HS_Code_Input");
		String cargo_Weight = Excel_data.get("cargo_Weight");
		String Quantity_value_input = Excel_data.get("Quantity_value_input");
		String Volume = Excel_data.get("Volume");
		String Marks_No = Excel_data.get("Marks_No");
		String No_Schedule_Popup = Excel_data.get("No_Schedule_Popup");
		String Select_Search_Type_Booking = Excel_data.get("Select_Search_Type_Booking");
		String Commodity_Select_Type = Excel_data.get("Commodity_Select_Type");
		String releaseDepTerminal = Excel_data.get("ReleaseDepTerminal");
		String condition_Filter = Excel_data.get("Condition");
		String terminalDetails_Filter = Excel_data.get("TerminalDetails_Filter");
		String globalSearchFilterOption2 = Excel_data.get("GlobalSearchFilterOption2");
		String globalSearchFilterOption3 = Excel_data.get("GlobalSearchFilterOption3");
		String searchValue2 = Excel_data.get("searchValue2");
		String searchValue3 = Excel_data.get("searchValue3");
		String GlobalSearchDropdownCondition = Excel_data.get("dropdown_Condition");
		String globalSearchFilterOption2_HS = Excel_data.get("GlobalSearchFilterOption2_HS");
		String globalSearchFilterOption3_HS = Excel_data.get("GlobalSearchFilterOption3_HS");
		String searchValue2_HS = Excel_data.get("searchValue2_HS");
		String searchValue3_HS = Excel_data.get("searchValue3_HS");
		String savedpopEXP = Excel_data.get("savedpopEXP");
		String Container_rows = Excel_data.get("Container_rows");
		String bookingUpdatedPopup = Excel_data.get("bookingUpdatedPopup");
		String commodity_desc_input = Excel_data.get("commodity_desc_input");
		String Select_Columns = Excel_data.get("Select_Columns");
		String EquipType_Input = Excel_data.get("EquipType_Input");
		String Commodity_Group_Booking = Excel_data.get("Commodity_Group_Booking");
		String charge_code_data = Excel_data.get("charge_code_data");
		String Charge_code_search = Excel_data.get("Charge_code_search");
		String base_rate_data = Excel_data.get("base_rate_data");
		String base_rate_unit_data = Excel_data.get("base_rate_unit_data");
		String Unit_code_search = Excel_data.get("Unit_code_search");
		String Currency_code_search = Excel_data.get("Currency_code_search");
		String currency_data = Excel_data.get("currency_data");
		String equipment_type_data = Excel_data.get("equipment_type_data");
		String Customer_Easy_Seach = Excel_data.get("Customer_Easy_Seach");
		String Customer_type__Select_Options = Excel_data.get("Customer_type__Select_Options");
		String Customer_Easy_Seach_Header = Excel_data.get("Customer_Easy_Seach_Header");


		Extent_Start(test_Case_Name, test, test1);
//		navigateUrl(driver, url);
//		LRP_Login(driver, Username, Password);
		Extent_call(test, test1, "********** Switch the Profile - Start **********");
		SwitchProfile(driver, agencyUser);
		Extent_call(test, test1, "********** Switch the Profile  - End **********");
		Extent_call(test, test1, "********** Enter Booking Module **********");
		moduleNavigate(driver, search_module);

		Step_Start(1, "Enter the Agreement Party", test, test1);
		waitForElement(driver, AgrPartyInput);
		sendKeys(driver, AgrPartyInput, arg_party);
		tab(driver);
		Step_End(1, "Enter the Agreement Party", test, test1);

		Step_Start(2, "Enter the POL and POD ", test, test1);
		waitForElement(driver, OrginInput);
		sendKeys(driver, OrginInput, origin);
		keyDown(driver);
		enter(driver);

		waitForElement(driver, DeliveryInput);
		sendKeys(driver, DeliveryInput, delivery);
		tab(driver);
		Step_End(2, "Enter the POL and POD ", test, test1);
		waitForDisplay(driver, Rate_Grid);
		bookingRatesSelect(driver, rate_no, No_Schedule_Popup, first_service_data, Voyagenumber1, Boundinput);
		Step_Start(6, "Save the booking in Draft", test, test1);
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		jsClick(driver, SaveButton_ToolBar);
		// Verification of saved popup of draft
		waitForPopup(driver, popup_Message, savedpopEXP);
		String savepopACT = getText(driver, popup_Message);
		System.out.println(savepopACT);
		Extent_cal(test, test1, "**********Verifting the saved popup**********");
		if (savepopACT.contains(savedpopEXP)) {
			System.out.println("Matched || The Expected Pop-up Value is : " + savedpopEXP
					+ " || The Actual Pop-up Value is : " + savepopACT);
			Extent_pass_New(driver, "Matched || The Expected Pop-up Value is : " + savedpopEXP
					+ " || The Actual Pop-up Value is : " + savepopACT, test, test1);
		} else {
			System.out.println("Not Matched || The Expected Pop-up Value is : " + savedpopEXP
					+ " || But The Actual Pop-up Value is : " + savepopACT);
			Extent_fail(driver, "Not Matched || The Expected Pop-up Value is : " + savedpopEXP
					+ " || But The Actual Pop-up Value is : " + savepopACT, test, test1);
		}
		waitForElement(driver, popup_Message_Ok_Button);
		safeclick(driver, popup_Message_Ok_Button);

		waitForElement(driver, booking_no);
		String draft_bookingColorCode = getTextBackgroundColor(driver, booking_no);
		String draft_bookingColor = getColorName(draft_bookingColorCode);
		if (draft_bookingColor.equals(booking_draft_Color)) {
			System.out.println(
					"Matched || [ Booking number input field Should be change to yellow colour ] Expected Report Activity is : "
							+ booking_draft_Color + " || The Actual Report Activity is : " + draft_bookingColor
							+ " [Booking number input field is changed to yellow colour] ");
			Extent_pass_New(driver,
					"Matched || [ Booking number input field Should be change to yellow colour ] Expected Report Activity is : "
							+ booking_draft_Color + " || The Actual Report Activity is : " + draft_bookingColor
							+ " [Booking number input field is changed to yellow colour] ",
					test, test1);
		} else {
			System.out.println(
					"Not Matched || [ Booking number input field Should be change to yellow colour ] Expected Report Activity is : "
							+ booking_draft_Color + " || The Actual Report Activity is : " + draft_bookingColor
							+ " [Booking number input field is Not changed to yellow colour] ");
			Extent_fail(driver,
					"Not Matched || [ Booking number input field Should be change to yellow colour ] Expected Report Activity is : "
							+ booking_draft_Color + " || The Actual Report Activity is : " + draft_bookingColor
							+ " [Booking number input field is Not changed to yellow colour] ",
					test, test1);
		}
		waitForElement(driver, master_tab);
		click(driver, master_tab);
		System.out.println("Pinting the Booking number");
		Extent_call(test, test1, " Pinting the Booking number ");
		waitForElement(driver, booking_no);
		String booknum = getAttribute(driver, booking_no, "value");
		System.out.println(booknum);
		Excel_data.put("New_Booking_Number", booknum);
		String testCaseName1 = Testcases.TestCaseName;
		String TC_File_Path = TestNgXml.getfilePath_FromExecution().get(testCaseName1);
		String TC_Sheet_Name = TestNgXml.getsheetName_FromExecution().get(testCaseName1);
		Utils.writeOrUpdateExcelValue(TC_File_Path,TC_Sheet_Name, testCaseName1, Testcases.dataSet, "New_Booking_Number", booknum);
		Utils.writeOrUpdateExcelValue("D:\\SVM_Frameworks_May\\LRP_Automation_Test_Scripts_V8.2\\data\\TestData_End_to_End.xlsx", "End_To_End_SC001", "TC_End_To_End_SC001", "Dataset1", "New_Booking_Number", booknum);
		if (!booknum.equals("")) {
			System.out.println(
					"Matched || Expected Result is : Booking Number Shoud be Generate || The Actual Result is : Booking Number Generated Successfully. The Newly Generated Booking number is : "
							+ booknum);
			Extent_pass_New(driver,
					"Matched || Expected Result is : Booking Number Shoud be Generate || The Actual Result is : Booking Number Generated Successfully. The Newly Generated Booking number is : "
							+ booknum,
					test, test1);
		} else {
			System.out.println(
					"Not Matched || Expected Result is : Booking Number Shoud be Generate || The Actual Result is : Booking Number is Not Generated");
			Extent_fail(driver,
					"Not Matched || Expected Result is : Booking Number Shoud be Generate || The Actual Result is : Booking Number is Not Generated",
					test, test1);
		}
		Step_End(5, "Save the booking in Draft", test, test1);
		Step_Start(6, "AutoRate the charges in Charge tab", test, test1);
		scrollTop(driver);
		scrollTop(driver);
		waitForElement(driver, Edit_Button_toolBar);
		click1(driver, Edit_Button_toolBar);
		waitForElement(driver, container_tab);
		click(driver, container_tab);


		waitForElement(driver, Container_Rates);
		safeclick(driver, Container_Rates);
		reArrangeAG_GridColumns(driver, Select_Columns);
		waitForElement(driver, rateref_toolbtn);
		safeclick(driver, rateref_toolbtn);
		waitForElement(driver, rateref_cond_filter);
		safeclick(driver, rateref_cond_filter);

		List<String> eqpTypes = splitAndExpand(EquipType_Input);
		for(int i=0;i<eqpTypes.size();i++) {
			String eqpType=eqpTypes.get(i);
 
	
		String EqpType_rate =String.format(Booking_Locators.eqpType_rate,eqpType);

		waitForElement(driver, Eqp_Type_Field);
		clear(driver, Eqp_Type_Field);
		waitForElement(driver, Eqp_Type_Field);
		sendKeys(driver, Eqp_Type_Field,eqpType);
		waitForElement(driver, EqpType_rate);
		safeclick(driver, EqpType_rate);
		}
		waitForElement(driver, ok_btn);
		safeclick(driver, ok_btn);
		
		
		waitForElement(driver, Container_Tab_Grid_Row);
		RightClick(driver, Container_Tab_Grid_Row);

		waitForElement(driver, Cont_Copy_Btn);
		click(driver, Cont_Copy_Btn);
		


		List<String> no_Of_Rows = splitAndExpand(Container_rows);
		int row_1=Integer.parseInt(no_Of_Rows.get(0))-1;
		String row_1_Count=String.valueOf(row_1);
		waitForElement(driver, Copy_Popup_Field);
		sendKeys(driver, Copy_Popup_Field,row_1_Count);
		waitForElement(driver, Copy_Ok_Btn);
		click(driver, Copy_Ok_Btn);
		int j=1;
		for(int i=0;i<eqpTypes.size();i++) {
			
			String eqpType=eqpTypes.get(i);			
			int row_2=Integer.parseInt(no_Of_Rows.get(j))-1;
			String row_2_Count=String.valueOf(row_2);
			
		String EqpType_row =String.format(Booking_Locators.Container_Eqp_ID_Rows,eqpType);
		waitForDisplay(driver, EqpType_row);
 
		RightClick(driver, EqpType_row);
 
		waitForElement(driver, Cont_Copy_Btn);
		click(driver, Cont_Copy_Btn);
		
		waitForElement(driver, Copy_Popup_Field);
		sendKeys(driver, Copy_Popup_Field,row_2_Count);
		waitForElement(driver, Copy_Ok_Btn);
		click(driver, Copy_Ok_Btn);
		j++;
		}
		
		
		
		waitForElement(driver, commoditytab);
		click(driver, commoditytab);
		waitForDisplay(driver, No_Records_Grid);
		if(!isdisplayed(driver, No_Records_Grid)) {
		List<WebElement> com_row = listOfElements(driver, Commodity_Tab_Grid_Row);
	int size = com_row.size();
		
//		int noOfComm=Integer.parseInt(size);
		for(int i=size; i>=1;i--) {

			String commodity_Select=String.format(commodity, i);
			scrollBottom(driver);
			waitForDisplay(driver, commodity_Select);
			if(isdisplayed(driver, commodity_Select)) {
			click(driver,commodity_Select);

			waitForElement(driver, commidityRemove_Button);
			click(driver, commidityRemove_Button);

		}}}
		
		
		
		
		List<WebElement> com_eqp = listOfElements(driver, Commodity_eqp_dp);
		List<String> comm = splitAndExpand(Commodity_Group_Booking);
		int loopCount = Math.min(comm.size(), com_eqp.size() - 1); // -1 because we skip index 0

		for (int i = 1; i <= loopCount; i++) {
		    String group = comm.get(i - 1); // Align comm[0] with com_eqp[1]

		    if (group.trim().isEmpty()) continue;
		    System.out.println("comm size: " + comm.size());
		    System.out.println("com_eqp size: " + com_eqp.size());
		    System.out.println("Looping " + loopCount + " times");
		    waitForDisplay(driver, Commodity_EqpId);
		    scrollElementToView(driver, Commodity_EqpId);
mouseOverToElement(driver, Commodity_EqpId);
		    waitForElement(driver, Commodity_EqpId);
		    click(driver, Commodity_EqpId);

		    List<WebElement> refreshedList = listOfElements(driver, Commodity_eqp_dp);
		    waitForElement(driver, refreshedList.get(i));
		    Click(driver, refreshedList.get(i));

		    waitForElement(driver, Commodity_Grp_input);
		    click(driver, Commodity_Grp_input);
		    clear(driver, Commodity_Grp_input);
		    sendKeys(driver, Commodity_Grp_input, group);
		    enter(driver);

		    waitForElement(driver, Commodity_Add_Btn);
		    click(driver, Commodity_Add_Btn);

		    Thread.sleep(1000);
		}
			
			
		waitForElement(driver, bookingLeg_Tab);
		click(driver, bookingLeg_Tab);
		
	
		
		
		
		
		waitForElement(driver, Charges_tab);
		click(driver, Charges_tab);
		waitForElement(driver, AutoRated);
		safeclick(driver, AutoRated);
		Step_End(6, "AutoRate the charges in Charge tab", test, test1);
		Step_Start(7, "Select confirm button and click Save button(Confirm the Booking)", test, test1);

		waitForElement(driver, master_tab);
		click(driver, master_tab);
		waitForElement(driver, Confirmed_Button);
		safeclick(driver, Confirmed_Button);
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		jsClick(driver, SaveButton_ToolBar);
		// verify the popup for booking saved
		waitForPopup(driver, popup_Message, bookingUpdatedPopup);
		String actualUpdatedPopup = getText(driver, popup_Message);
		if (actualUpdatedPopup.contains(bookingUpdatedPopup)) {
			Extent_pass_New(driver, "Matched || Expected Po-pup value is : " + bookingUpdatedPopup
					+ " || Actual Pop-up value is : " + actualUpdatedPopup, test, test1);
			System.out.println("Matched || Expected Po-pup value is : " + bookingUpdatedPopup
					+ " || Actual Pop-up value is : " + actualUpdatedPopup);
			safeclick(driver, popup_Message_Ok_Button);
		} else {
			System.out.println("Not Matched || Expected Po-pup value is : " + bookingUpdatedPopup
					+ " || But Actual Pop-up value is : " + actualUpdatedPopup);
			Extent_fail(driver, "Not Matched || Expected Po-pup value is : " + bookingUpdatedPopup
					+ " || But Actual Pop-up value is : " + actualUpdatedPopup, test, test1);
		}
		waitForElement(driver, booking_no);
		String actualConfirmedColorCode = getTextBackgroundColor(driver, Booking_No_Field);
		String submit_bookingColor = getColorName(actualConfirmedColorCode);
		if (submit_bookingColor.equals(booking_confirmed_Color)) {
			System.out.println(
					"Matched || [ Booking number input field should be change to green colour ] Expected Report Activity is : "
							+ booking_confirmed_Color + " || The Actual Report Activity is : " + submit_bookingColor
							+ " [ Booking number input field  changed to green colour ]");
			Extent_pass_New(driver,
					"Matched || [ Booking number input field should be change to green colour ] Expected Report Activity is : "
							+ booking_confirmed_Color + " || The Actual Report Activity is : " + submit_bookingColor
							+ " [ Booking number input field  changed to green colour ]",
					test, test1);
		} else {
			System.out.println(
					"Not Matched || [ Booking number input field should be change to green colour ] Expected Report Activity is : "
							+ booking_confirmed_Color + " || The Actual Report Activity is : " + submit_bookingColor
							+ " [ Booking number input field  Not changed to green colour ]");
			Extent_fail(driver,
					"Not Matched || [ Booking number input field should be change to green colour ] Expected Report Activity is : "
							+ booking_confirmed_Color + " || The Actual Report Activity is : " + submit_bookingColor
							+ " [ Booking number input field  Not changed to green colour ]",
					test, test1);
		}

		Step_End(7, "Select confirm button and click Save button(Confirm the Booking)", test, test1);

		waitForElement(driver, master_tab);
		safeclick(driver, master_tab);

		Step_Start(8, "Create CRO", test, test1);

		waitForElement(driver, CRO_btn);
		safeclick(driver, CRO_btn);
		scrollTop(driver);
		waitForElement(driver, Edit_Button_toolBar);
		safeclick(driver, Edit_Button_toolBar);

		waitForElement(driver, acc_terminal);
		String acc_term_value = getAttribute(driver, acc_terminal, "value");
		System.out.println(acc_term_value);

		waitForElement(driver, rel_terminal_searchicon);
		safeclick(driver, rel_terminal_searchicon);
		if (!releaseDepTerminal.equals("")) {
			twoColumnSearchWindow(driver, terminalDetails_Filter, condition_Filter, releaseDepTerminal);
		} else {
			twoColumnSearchWindow(driver, terminalDetails_Filter, condition_Filter, acc_term_value);
		}
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click1(driver, SaveButton_ToolBar);
		waitForElement(driver, Close_Current_tab);
		click1(driver, Close_Current_tab);
	
		
		waitForElement(driver, SearchButton_Toolbar);
		safeclick(driver, SearchButton_Toolbar);
		globalValueSearchWindow(driver, GlobalSearchDropdownCondition, Select_Search_Type_Booking, booknum,
				globalSearchFilterOption2, searchValue2, globalSearchFilterOption3, searchValue3);
		Step_End(8, "Create CRO", test, test1);
		Step_Start(9, "Create BL", test, test1);
		waitForElement(driver, BL_btn);
		safeclick(driver, BL_btn);
		waitForElement(driver, first_tab_inside_click);
		safeclick(driver, first_tab_inside_click);
		waitForElement(driver, Close_Current_tab);
		safeclick(driver, Close_Current_tab);
		waitForElement(driver, Customer_Tab);
		safeclick(driver, Customer_Tab);
		waitForElement(driver, Edit_Button_toolBar);
		safeclick(driver, Edit_Button_toolBar);
		waitForElement(driver, Customer_Tab);
		safeclick(driver, Customer_Tab);
		waitForElement(driver, customer_Grid);
		safeclick(driver, customer_Grid);
		waitForElement(driver, customer_Grid);
		RightClick(driver, customer_Grid);
		waitForElement(driver, customer_Grid_Copy);
		safeclick(driver, customer_Grid_Copy);
		Actions action = new Actions(driver);
		action.keyDown(Keys.CONTROL).build().perform();
		List<String> options = splitAndExpand(Select_Options);
		for (String option : options) {
			formatLocatorClick(driver, Booking_Locators.select_Paste_Option, option);
		}
		action.keyUp(Keys.CONTROL).build().perform();
		waitForElement(driver, customer_Paste);
		safeclick(driver, customer_Paste);
		
		
		
		List<String> Customer_type__Select_Options1 = splitAndExpand(Customer_type__Select_Options, ",");
		List<String> Customer_Easy_Seach1 = splitAndExpand(Customer_Easy_Seach, ",");
		for(int i=0;i<Customer_type__Select_Options1.size();i++) {
			waitForElement(driver, customer_type_dp);
			click(driver, customer_type_dp);
		String customer_type_selectt=String.format(Bill_Of_Lading_Locators.customer_type_select, Customer_type__Select_Options1.get(i));
		waitForElement(driver, customer_type_selectt);
		click(driver, customer_type_selectt);
		Step_End(5, "In customer tab, Select the customer type as \"Shipper\".." , test, test1);
		Step_Start(6, "By entering  % symbol in JDLC customer search system will list all the customers." , test, test1);
		waitForElement(driver, customer_search_btn);
		click(driver, customer_search_btn);
	
		globalValueSearchWindow(driver, GlobalSearchDropdownCondition, Customer_Easy_Seach_Header, Customer_Easy_Seach1.get(i), "", "", "", "");
	
		
		Step_End(6, "By entering  % symbol in JDLC customer search system will list all the customers." , test, test1);
		Step_Start(7, "Select the shipper customer details and click add button." , test, test1);
	
		
			waitForElement(driver, customer_Add_btn);
			click(driver, customer_Add_btn);
		
		}
		
		
		
		
		
		
		waitForElement(driver, BL_containertab);
		safeclick(driver, BL_containertab);
		waitForElement(driver, smart_Import);
		safeclick(driver, smart_Import);
		if (equipment_Id.contains(",")) {
			String values = formatEveryValues(equipment_Id);
			System.out.println(values);
			StringSelection stringSelection = new StringSelection(values);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
			waitForElement(driver, act_Equip_Id);
			mouseOverToElement(driver, act_Equip_Id);
			click(driver, act_Equip_Id);
			action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
			enter(driver);
		} else {
			waitForElement(driver, act_Equip_Id);
			doubleClick(driver, act_Equip_Id);
			waitForElement(driver, act_Equip_Id);
			Actionsendkeys(driver, act_Equip_Id, equipment_Id);
		}

		if (carrier_seal.contains(",")) {
			String values = formatEveryValues(carrier_seal);
			System.out.println(values);
			StringSelection stringSelection = new StringSelection(values);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
			waitForElement(driver, career_Seal);
			mouseOverToElement(driver, career_Seal);
			click(driver, career_Seal);
			action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
			enter(driver);
		} else {
			waitForElement(driver, career_Seal);
			doubleClick(driver, career_Seal);
			waitForElement(driver, career_Seal);
			Actionsendkeys(driver, career_Seal, carrier_seal);
		}
//		waitForElement(driver, career_Seal);
//		doubleClick(driver, career_Seal);
		
		if (shipper_seal.contains(",")) {
			String values = formatEveryValues(shipper_seal);
			System.out.println(values);
			StringSelection stringSelection = new StringSelection(values);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
			waitForElement(driver, BL_Shipper_Seal);
			mouseOverToElement(driver, BL_Shipper_Seal);
			click(driver, BL_Shipper_Seal);
			action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
			enter(driver);
		} else {
			waitForElement(driver, BL_Shipper_Seal);
			doubleClick(driver, BL_Shipper_Seal);
			waitForElement(driver, BL_Shipper_Seal);
			Actionsendkeys(driver, BL_Shipper_Seal, shipper_seal);
		}
		tab(driver);
		waitForElement(driver, import_Paste);
		safeclick(driver, import_Paste);
		waitForDisplay(driver, popup_Message_Ok_Button);
		if(isdisplayed(driver, popup_Message_Ok_Button)) {
			click(driver, popup_Message_Ok_Button);
		}
		
		
		
		
		
		waitForElement(driver, commodity_tab);
		safeclick(driver, commodity_tab);
		
		
		
		

		waitForDisplay(driver, No_Records_Grid);
		if(!isdisplayed(driver, No_Records_Grid)) {
		List<WebElement> com_row = listOfElements(driver, Bl_Commodity_Edit_Down);
	int size = com_row.size();
		
//		int noOfComm=Integer.parseInt(size);
		for(int i=size; i>=1;i--) {

			String commodity_Select=String.format(bl_specfic_commodity_row, i);
			scrollBottom(driver);
			waitForDisplay(driver, commodity_Select);
			if(isdisplayed(driver, commodity_Select)) {
			click(driver,commodity_Select);

			waitForElement(driver, Bol_Remove_Button);
			click(driver, Bol_Remove_Button);

		}}}
		
		
		
		List<WebElement> com_eqp1 = listOfElements(driver, Equipment_id_Total);
		System.out.println("Total Count Equipment id wad"+com_eqp1);
		List<String> comm1 = splitAndExpand(Quantity_value_input);
		int loopCount1 = Math.min(comm1.size(), com_eqp1.size() - 1); // -1 because we skip index 0
		
	
			
				for (int i = 1; i <= loopCount1; i++) {
		    String group = comm1.get(i - 1); // Align comm[0] with com_eqp[1]

		    if (group.trim().isEmpty()) continue;
		    System.out.println("comm size: " + comm1.size());
		    System.out.println("com_eqp size: " + com_eqp1.size());
		    System.out.println("Looping " + loopCount1 + " times");
		  

		 
		
				scrollBottom(driver);
			scrollTop(driver);
			  waitForDisplay(driver, bl_commodity_equipmnt_id);
			    scrollElementToView(driver, bl_commodity_equipmnt_id);
	mouseOverToElement(driver, bl_commodity_equipmnt_id);
			    waitForElement(driver, bl_commodity_equipmnt_id);
			    click(driver, bl_commodity_equipmnt_id);

			    List<WebElement> refreshedList = listOfElements(driver, Equipment_id_Total);
			    waitForElement(driver, refreshedList.get(i));
			    Click(driver, refreshedList.get(i));
			    
			    
			    List<String> Package_Inputs = splitAndExpand(Package_Input, ",");
				List<String> HS_Code_Inputs = splitAndExpand(HS_Code_Input, ",");
				List<String> cargo_Weights = splitAndExpand(cargo_Weight, ",");
				List<String> Volumes = splitAndExpand(Volume, ",");
				List<String> Marks_Nos = splitAndExpand(Marks_No, ",");
				List<String> Quantity_value_input1 = splitAndExpand(Quantity_value_input, ",");
				List<String> commodity_desc_input1 = splitAndExpand(commodity_desc_input, ",");
				
			    waitForElement(driver, quantity_input);
				clearAndType(driver, quantity_input, Quantity_value_input1.get(i-1));
				
			waitForElement(driver, bl_package_txtfld);
			safeclick(driver, bl_package_txtfld);
			sendKeys(driver, bl_package_txtfld, Package_Inputs.get(i-1));
			enter(driver);
			waitForElement(driver, hs_search);
			safeclick(driver, hs_search);
			globalValueSearchWindow(driver, GlobalSearchDropdownCondition, Commodity_Select_Type, HS_Code_Inputs.get(i-1),
					globalSearchFilterOption2_HS, searchValue2_HS, globalSearchFilterOption3_HS, searchValue3_HS);
			waitForElement(driver, MCN_CargoWeight);
			safeclick(driver, MCN_CargoWeight);
			clearAndType(driver, MCN_CargoWeight, cargo_Weights.get(i-1));
			waitForElement(driver, billoflading_volume);
			safeclick(driver, billoflading_volume);
			clearAndType(driver, billoflading_volume, Volumes.get(i-1));
			waitForElement(driver, mark_number);
			safeclick(driver, mark_number);
			sendKeys(driver, mark_number, Marks_Nos.get(i-1));
//			waitForElement(driver, commodity_Desc_Copy);
//			safeclick(driver, commodity_Desc_Copy);
			waitForElement(driver, commodity_dcse);
			clearAndType(driver, commodity_dcse, commodity_desc_input1.get(i-1));	
			waitForElement(driver, bl_commodity_add_button);
			safeclick(driver, bl_commodity_add_button);
			

		    Thread.sleep(1000);
		}
		
		
		
		
		
		
		
		scrollTop(driver);
		waitForElement(driver, Charges_tab);
		mouseOverToElement(driver, Charges_tab);
		safeclick(driver, Charges_tab);
		waitForElement(driver, AutoRated);
		safeclick(driver, AutoRated);
		waitForElement(driver, Charges_First);
		safeclick(driver, Charges_First);
		action.keyDown(Keys.SHIFT).build().perform();
		waitForElement(driver, charges_Last);
		safeclick(driver, charges_Last);
		action.keyUp(Keys.SHIFT).build().perform();
		waitForElement(driver, Charges_First);
		mouseOverToElement(driver, Charges_First);
		RightClick(driver, Charges_First);
		waitForElement(driver, payBy_Charges);
		mouseOverToElement(driver, payBy_Charges);
		waitForElement(driver, payBy_Agreement_Party);
		safeclick(driver, payBy_Agreement_Party);
		waitForDisplay(driver, OFR_Popup);
		if (isdisplayed(driver, OFR_Popup)) {
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);
		}
		
		

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		safeclick(driver, SaveButton_ToolBar);

		waitForElement(driver, popup_Message_Ok_Button);
		safeclick(driver, popup_Message_Ok_Button);
		
		waitForElement(driver, Edit_Button_toolBar);
		safeclick(driver, Edit_Button_toolBar);
		waitForElement(driver, body_Tab_BL);
		safeclick(driver, body_Tab_BL);

		waitForElement(driver, BL_body);
		RightClick(driver, BL_body);
		waitForElement(driver, refresh_all);
		safeclick(driver, refresh_all);
		waitForElement(driver, BL_Master);
		safeclick(driver, BL_Master);

		waitForElement(driver, BL_Confirmed);
		safeclick(driver, BL_Confirmed);
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click1(driver, SaveButton_ToolBar);
		waitForPopup(driver, popup_Message, BL_Updated_msg);
		String updated_popup = getText(driver, popup_Message);
		if (updated_popup.contains(BL_Updated_msg)) {
			safeclick(driver, popup_Message_Ok_Button);
			Extent_pass_New(driver, "Matched || The Excepted Pop-up  is : " + BL_Updated_msg
					+ " || The Actual Pop-up  is : :" + updated_popup, test, test1);
			System.out.println("Matched || The Excepted Pop-up  is : " + BL_Updated_msg
					+ " || The Actual Pop-up  is : :" + updated_popup);
		} else {
			System.out.println("Not Matched || The Excepted Pop-up  is : " + BL_Updated_msg
					+ " ||  The Actual Pop-up  is : :" + updated_popup);
			Extent_fail(driver, "Not Matched || The Excepted Pop-up  is : " + BL_Updated_msg
					+ " ||  The Actual Pop-up  is : :" + updated_popup, test, test1);

		}
		waitForElement(driver, BL_no);
		String blnum = getAttribute(driver, BL_no, "value");
		System.out.println(blnum);
		Excel_data.put("New_BL_Number", blnum);
		Utils.writeOrUpdateExcelValue(TC_File_Path,TC_Sheet_Name, testCaseName1, Testcases.dataSet, "New_BL_Number", blnum);
		
		waitForElement(driver, BL_no);
		String confirmBL_bookingColorCode = getTextBackgroundColor(driver, BL_no);
		String confirmBL_bookingColor = getColorName(confirmBL_bookingColorCode);
		if (confirmBL_bookingColor.equals(booking_confirmed_Color)) {
			System.out.println(
					"Matched || [ Bill Of Lading number input field Should be change Green colour] The Expected Report Activity is : "
							+ booking_confirmed_Color + " || Actual Report Activity is : " + confirmBL_bookingColor
							+ " [ Bill Of Lading number input field is changed to Green colour] ");
			Extent_pass_New(driver,
					"Matched || [ Bill Of Lading number input field Should be change Green colour] The Expected Report Activity is : "
							+ booking_confirmed_Color + " || Actual Report Activity is : " + confirmBL_bookingColor
							+ " [ Bill Of Lading number input field is changed to Green colour] ",
					test, test1);
		} else {
			System.out.println(
					"Not Matched || [ Bill Of Lading number input field Should be change Green colour] The Expected Report Activity is : "
							+ booking_confirmed_Color + " || Actual Report Activity is : " + confirmBL_bookingColor
							+ " [ Bill Of Lading number input field is not changed to Green colour] ");
			Extent_fail(driver,
					"Not Matched || [ Bill Of Lading number input field Should be change Green colour] The Expected Report Activity is : "
							+ booking_confirmed_Color + " || Actual Report Activity is : " + confirmBL_bookingColor
							+ " [ Bill Of Lading number input field is not changed to Green colour] ",
					test, test1);
		}

		Extent_completed(test_Case_Name, test, test1);
	}
}