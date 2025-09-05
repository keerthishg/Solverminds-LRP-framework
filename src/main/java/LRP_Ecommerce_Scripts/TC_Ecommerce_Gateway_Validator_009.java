package LRP_Ecommerce_Scripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Ecommerce_Gateway_Validator_009 extends Keywords {

	public void Ecommerce_Gateway_Validator_009(WebDriver driver, ExtentTest test, ExtentTest test1,
			String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Ecommerce_Gateway_Validator_009";

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Module_Name = Excel_data.get("Module_Name");
		String Transaction_Type = Excel_data.get("Transaction_Type");
		String Booking_Number = Excel_data.get("Booking_Number");
		String Reference_Number = Excel_data.get("Reference_Number");
		String bl_NumberInput = Excel_data.get("BL_Number");
		String Booking_Number_2 = Excel_data.get("Booking_Number_2");
		String Reference_Number_2 = Excel_data.get("Reference_Number_2");
		String bl_NumberInput_2 = Excel_data.get("bl_NumberInput_2");
		String Booking_Number_3 = Excel_data.get("Booking_Number_3");
		String Reference_Number_3 = Excel_data.get("Reference_Number_3");
		String bl_NumberInput_3 = Excel_data.get("bl_NumberInput_3");
		String Booking_Number_4 = Excel_data.get("Booking_Number_4");
		String Reference_Number_4 = Excel_data.get("Reference_Number_4");
		String bl_NumberInput_4 = Excel_data.get("bl_NumberInput_4");
		String Booking_Number_5 = Excel_data.get("Booking_Number_5");
		String Reference_Number_5 = Excel_data.get("Reference_Number_5");
		String bl_NumberInput_5 = Excel_data.get("bl_NumberInput_5");
		String ScheduleNotAvailable_Popup = Excel_data.get("ScheduleNotAvailable_Popup");
		String CannotEdit_Popup = Excel_data.get("CannotEdit_Popup");
		String dropdownCondition = Excel_data.get("DropdownCondition");
		String DummyContainer_Popup = Excel_data.get("DummyContainer_Popup");
		String EquipmentID_Popup = Excel_data.get("EquipmentID_Popup");
		String Dummy_Equipment_ID = Excel_data.get("Dummy_Equipment_ID");
		String ContainerNotFound_Popup = Excel_data.get("ContainerNotFound_Popup");
		String Actual_Container_Number = Excel_data.get("Actual_Container_Number");

		String CarrierSeal_Popup = Excel_data.get("CarrierSeal_Popup");
		String DateCheckbox_Status = Excel_data.get("DateCheckbox_Status");
		String Given_From_Date = Excel_data.get("Given_From_Date");

		String Given_To_Date = Excel_data.get("Given_To_Date");
		String DatePicker = Excel_data.get("DatePicker");
		String Archive_Condition = Excel_data.get("Archive_Condition");
		String NonProcessed_yes = Excel_data.get("NonProcessed_yes");
		String CarrierSeal = Excel_data.get("CarrierSeal");
		String SI_Saved_Popup = Excel_data.get("SI_Saved_Popup");
		String SH_CN_CustomerType = Excel_data.get("SH_CN_CustomerType");
		String Consignee_Popup = Excel_data.get("Consignee_Popup");
		String Shipper_Popup = Excel_data.get("Shipper_Popup");
		String CustomerTypes_Add = Excel_data.get("CustomerTypes_Add");
		String SearchBy_CustomerCode = Excel_data.get("SearchBy_CustomerCode");
		String Customer_Code = Excel_data.get("Customer_Code");

		String Customer_Name = Excel_data.get("Customer_Name");
		String Address_1 = Excel_data.get("Address_1");
		String Address_2 = Excel_data.get("Address_2");
		String PO_Box_No = Excel_data.get("PO_Box_No");
		String City = Excel_data.get("City");
		String Country = Excel_data.get("Country");
		String Zip = Excel_data.get("Zip");
		String Telephone = Excel_data.get("Telephone");
		String Fax = Excel_data.get("Fax");
		String Email = Excel_data.get("Email");
		String SI_Updated_Popup = Excel_data.get("SI_Updated_Popup");
		String Cargo_Weight_Commodity_Greater = Excel_data.get("Cargo_Weight_Commodity_Greater");
		String Cargo_Weight_Commodity = Excel_data.get("Cargo_Weight_Commodity");
		String Exceeding_Popup = Excel_data.get("Exceeding_Popup");
		String Booking_Updated_Popup = Excel_data.get("Booking_Updated_Popup");
		String Booking_Number_6 = Excel_data.get("Booking_Number_6");
		String Reference_Number_6 = Excel_data.get("Reference_Number_6");
		String bl_NumberInput_6 = Excel_data.get("bl_NumberInput_6");
		String Invalid_Commodity_Popup = Excel_data.get("Invalid_Commodity_Popup");
		String Package_Code = Excel_data.get("Package_Code");
		String Commodity_Code = Excel_data.get("Commodity_Code");
		String Commodity_Desc = Excel_data.get("Commodity_Desc");
		String Booking_Created_Popup = Excel_data.get("Booking_Created_Popup");

		
		
		Extent_Start(testcase_Name, test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);

		verifyMainMenu(driver);

		Step_Start(1, "select the agency", test, test1);

		SwitchProfile(driver, AgencyName);

		moduleNavigate(driver, Module_Name);

		Step_End(1, "select the agency", test, test1);
		Step_Start(2, "Click the refresh button on the e-commerce gateway.", test, test1);

		waitForElement(driver, EG_Transaction_type);
		click(driver, EG_Transaction_type);

		waitForDownload(driver, EG_Transaction_type);
		formatLocatorClick(driver, EG_Select_Transaction_type, Transaction_Type);

		if (DateCheckbox_Status.equals("Yes")) {

			checkBox(driver, EG_byDate_Checkbox, DateCheckbox_Status);

			if (DatePicker.equals("Yes")) {

				waitForElement(driver, EG_FromDate_Input);
				selectDatePicker(driver, EG_FromDate_Input, Given_From_Date);

			} else {

				waitForElement(driver, EG_FromDate_Input);
				clear(driver, EG_FromDate_Input);
				sendKeys(driver, EG_FromDate_Input, Given_From_Date);

			}

			if (DatePicker.equals("Yes")) {

				waitForElement(driver, EG_ToDate_Input);
				selectDatePicker(driver, EG_ToDate_Input, Given_To_Date);

			} else {

				waitForElement(driver, EG_ToDate_Input);
				clear(driver, EG_ToDate_Input);
				sendKeys(driver, EG_ToDate_Input, Given_To_Date);

			}

		} else {

			waitForElement(driver, EG_FromDate_Input);

			Given_From_Date = getAttribute(driver, EG_FromDate_Input, "value");
			Given_To_Date = getAttribute(driver, EG_ToDate_Input, "value");

		}

		waitForElement(driver, EG_NonProcessed_Checkbox);
		checkBox(driver, EG_NonProcessed_Checkbox, NonProcessed_yes);

		if (Archive_Condition.equals("Yes")) {

			waitForElement(driver, EG_Archive_Checkbox);
			checkBox(driver, EG_Archive_Checkbox, Archive_Condition);

		}

		if (!Booking_Number.equals("")) {
			waitForElement(driver, EG_BookingNo_input);
			sendKeys(driver, EG_BookingNo_input, Booking_Number);
		}

		if (!Reference_Number.equals("")) {
			waitForElement(driver, EG_ReferenceNo_Input);
			sendKeys(driver, EG_ReferenceNo_Input, Reference_Number);
		}

		if (!bl_NumberInput.equals("")) {
			waitForElement(driver, EG_BLNo_input);
			sendKeys(driver, EG_BLNo_input, bl_NumberInput);
		}

		waitForElement(driver, EG_Refresh);
		click(driver, EG_Refresh);
		
		Step_End(2, "Click the refresh button on the e-commerce gateway.", test, test1);
		Step_Start(3, "Booking and SI records show a grid.", test, test1);

		waitForDisplay(driver, EG_Retrieved_Record_AG_Gridcell);
		if (isdisplayed(driver, EG_Retrieved_Record_AG_Gridcell)) {

			System.out.println(
					"Pass || Expected result is : Booking or SI values should show in the grid || Actual result is : Booking or SI values is showing in the grid");
			Extent_pass_New(driver,
					"Pass || Expected result is : Booking or SI values should show in the grid || Actual result is : Booking or SI values is showing in the grid",
					test, test1);
		} else {

			System.out.println(
					"Fail || Expected result is : Booking or SI values should show in the grid || Actual result is : Booking or SI values is not showing in the grid");
			Extent_fail(driver,
					"Fail || Expected result is : Booking or SI values should show in the grid || Actual result is : Booking or SI values is not showing in the grid",
					test, test1);

		}

		Step_End(3, "Booking and SI records show a grid.", test, test1);

		Step_Start(4, "Select booking and SI row and double-click the e-commerce validator corrector module", test, test1);

		waitForElement(driver, EG_Retrieved_Record_AG_Gridcell);
		doubleClick(driver, EG_Retrieved_Record_AG_Gridcell);

		Step_End(4, "Select booking and SI row and double-click the e-commerce validator corrector module", test, test1);
		Step_Start(5, "Click the Edit button", test, test1);

		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		
		Step_End(5, "Click the Edit button", test, test1);
		Step_Start(6, "Select Routing and Schedule.  Schedule is not available as per Routing. Unable to create Booking Leg", test, test1);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForPopup(driver, popup_Message,ScheduleNotAvailable_Popup);
		String actPopup=getText(driver, popup_Message);
		if(actPopup.equals(ScheduleNotAvailable_Popup)) {
			System.out.println("Matched || Expected Popup : "+ScheduleNotAvailable_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+ScheduleNotAvailable_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+ScheduleNotAvailable_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+ScheduleNotAvailable_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);

		scrollTop(driver);
		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);
		
		Step_Start(7, "Commodity Details  Container in Edit Mode , cannot edit the Commodity", test, test1);

		if (!Booking_Number.equals("")) {
			waitForElement(driver, EG_BookingNo_input);
			clearAndType(driver, EG_BookingNo_input, Booking_Number_2);
		}

		if (!Reference_Number.equals("")) {
			waitForElement(driver, EG_ReferenceNo_Input);
			clearAndType(driver, EG_ReferenceNo_Input, Reference_Number_2);
		}

		if (!bl_NumberInput.equals("")) {
			waitForElement(driver, EG_BLNo_input);
			clearAndType(driver, EG_BLNo_input, bl_NumberInput_2);
		}

		waitForElement(driver, EG_Refresh);
		click(driver, EG_Refresh);
		
		waitForElement(driver, EG_Retrieved_Record_AG_Gridcell);
		doubleClick(driver, EG_Retrieved_Record_AG_Gridcell);
		
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		
		waitForElement(driver, ContainerTab_EcomVal);
		click(driver, ContainerTab_EcomVal);
		
		scrollElementToView(driver, ContainerTab_Edit_Buton_EBK);
		waitForElement(driver, ContainerTab_Edit_Buton_EBK);
		click(driver, ContainerTab_Edit_Buton_EBK);
		
		scrollTop(driver);
		waitForElement(driver, CommodityTab_EBK);
		click(driver, CommodityTab_EBK);
		
		
		scrollElementToView(driver, CommodityTab_Edit_Buton_EBK);
		waitForElement(driver, CommodityTab_Edit_Buton_EBK);
		waitForElement(driver, CommodityTab_Edit_Buton_EBK);
		click(driver, CommodityTab_Edit_Buton_EBK);
		
		waitForPopup(driver, popup_Message,CannotEdit_Popup);
		actPopup=getText(driver, popup_Message);
		if(actPopup.equals(CannotEdit_Popup)) {
			System.out.println("Matched || Expected Popup : "+CannotEdit_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+CannotEdit_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+CannotEdit_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+CannotEdit_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);

		scrollTop(driver);
		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);
		
		
		Step_End(7, "Commodity Details  Container in Edit Mode , cannot edit the Commodity", test, test1);
		Step_Start(8, "(only for SI )This container does not exist in the inventory. Do you want to add it as a dummy container?,  8.A. Now system should validate for carrier Seal. ", test, test1);
		
		if (!Booking_Number.equals("")) {
			waitForElement(driver, EG_BookingNo_input);
			clearAndType(driver, EG_BookingNo_input, Booking_Number_3);
		}

		if (!Reference_Number.equals("")) {
			waitForElement(driver, EG_ReferenceNo_Input);
			clearAndType(driver, EG_ReferenceNo_Input, Reference_Number_3);
		}

		if (!bl_NumberInput.equals("")) {
			waitForElement(driver, EG_BLNo_input);
			clearAndType(driver, EG_BLNo_input, bl_NumberInput_3);
		}

		waitForElement(driver, EG_Refresh);
		click(driver, EG_Refresh);
		
		waitForElement(driver, EG_Retrieved_Record_AG_Gridcell);
		doubleClick(driver, EG_Retrieved_Record_AG_Gridcell);
		
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		
		waitForElement(driver, ContainerTab_EcomVal);
		click(driver, ContainerTab_EcomVal);
		
		scrollElementToView(driver, ContainerTab_Edit_Buton_EBK);
		waitForElement(driver, ContainerTab_Edit_Buton_EBK);
		click(driver, ContainerTab_Edit_Buton_EBK);
		
		Step_Start(10, "System will validate for Equipment id empty", test, test1);

		scrollElementToView(driver, Equipment_ID_Textfield_EBK);
		waitForElement(driver, Equipment_ID_Textfield_EBK);
		clear(driver, Equipment_ID_Textfield_EBK);
		
		
		waitForElement(driver, Edit_Button_ContainerTab_EBK);
		click(driver, Edit_Button_ContainerTab_EBK);
		
		waitForPopup(driver, popup_Message,EquipmentID_Popup);
		actPopup=getText(driver, popup_Message);
		if(actPopup.equals(EquipmentID_Popup)) {
			System.out.println("Matched || Expected Popup : "+EquipmentID_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+EquipmentID_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+EquipmentID_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+EquipmentID_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);
		
		Step_End(10, "System will validate for Equipment id empty", test, test1);

		scrollElementToView(driver, ContainerTab_Edit_Buton_EBK);
		waitForElement(driver, ContainerTab_Edit_Buton_EBK);
		click(driver, ContainerTab_Edit_Buton_EBK);
		
		waitForElement(driver, Equipment_ID_Textfield_EBK);
		clear(driver, Equipment_ID_Textfield_EBK);
		sendKeys(driver, Equipment_ID_Textfield_EBK, Dummy_Equipment_ID);
		
		waitForElement(driver, Edit_Button_ContainerTab_EBK);
		click(driver, Edit_Button_ContainerTab_EBK);
		
		waitForPopup(driver, popup_Message,DummyContainer_Popup);
		actPopup=getText(driver, popup_Message);
		if(actPopup.equals(DummyContainer_Popup)) {
			System.out.println("Matched || Expected Popup : "+DummyContainer_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+DummyContainer_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+DummyContainer_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+DummyContainer_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Yes_Button);
		
		scrollTop(driver);
		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);
		
		if (!Booking_Number.equals("")) {
			waitForElement(driver, EG_BookingNo_input);
			clearAndType(driver, EG_BookingNo_input, Booking_Number_4);
		}

		if (!Reference_Number.equals("")) {
			waitForElement(driver, EG_ReferenceNo_Input);
			clearAndType(driver, EG_ReferenceNo_Input, Reference_Number_4);
		}

		if (!bl_NumberInput.equals("")) {
			waitForElement(driver, EG_BLNo_input);
			clearAndType(driver, EG_BLNo_input, bl_NumberInput_4);
		}

		waitForElement(driver, EG_Refresh);
		click(driver, EG_Refresh);
		
		waitForElement(driver, EG_Retrieved_Record_AG_Gridcell);
		doubleClick(driver, EG_Retrieved_Record_AG_Gridcell);
		
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		
		waitForElement(driver, ContainerTab_EcomVal);
		click(driver, ContainerTab_EcomVal);
		
		scrollElementToView(driver, ContainerTab_Edit_Buton_EBK);
		waitForElement(driver, ContainerTab_Edit_Buton_EBK);
		waitForElement(driver, ContainerTab_Edit_Buton_EBK);
		click(driver, ContainerTab_Edit_Buton_EBK);
		
		scrollElementToView(driver, CarrierSeal_Textfield);
		waitForElement(driver, CarrierSeal_Textfield);
		clear(driver, CarrierSeal_Textfield);
		
		waitForElement(driver, Edit_Button_ContainerTab_EBK);
		click(driver, Edit_Button_ContainerTab_EBK);
		
		waitForPopup(driver, popup_Message,CarrierSeal_Popup);
		 actPopup=getText(driver, popup_Message);
		if(actPopup.equals(CarrierSeal_Popup)) {
			System.out.println("Matched || Expected Popup : "+CarrierSeal_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+CarrierSeal_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+CarrierSeal_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+CarrierSeal_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);
		
		Step_End(8, "(only for SI )This container does not exist in the inventory. Do you want to add it as a dummy container?,  8.A. Now system should validate for carrier Seal. ", test, test1);
		Step_Start(9, "(only for SI )Container not found in Container Profile. Kindly check the container number and type. ", test, test1);

		waitForElement(driver, CarrierSeal_Textfield);
		clear(driver, CarrierSeal_Textfield);
		sendKeys(driver, CarrierSeal_Textfield, CarrierSeal);
		
		waitForElement(driver, Edit_Button_ContainerTab_EBK);
		click(driver, Edit_Button_ContainerTab_EBK);
		
		scrollElementToView(driver, ContainerTab_Edit_Buton_EBK);
		waitForElement(driver, ContainerTab_Edit_Buton_EBK);
		click(driver, ContainerTab_Edit_Buton_EBK);
		
		scrollElementToView(driver, Equipment_ID_Textfield_EBK);
		waitForElement(driver, Equipment_ID_Textfield_EBK);
		clear(driver, Equipment_ID_Textfield_EBK);
		sendKeys(driver, Equipment_ID_Textfield_EBK, Dummy_Equipment_ID);
		
		waitForElement(driver, Edit_Button_ContainerTab_EBK);
		click(driver, Edit_Button_ContainerTab_EBK);
		
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		
		waitForPopup(driver, popup_Message,ContainerNotFound_Popup);
		actPopup=getText(driver, popup_Message);
		if(actPopup.contains(ContainerNotFound_Popup)) {
			System.out.println("Matched || Expected Popup : "+ContainerNotFound_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+ContainerNotFound_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+ContainerNotFound_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+ContainerNotFound_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);
		
		Step_End(9, "(only for SI )Container not found in Container Profile. Kindly check the container number and type. ", test, test1);
		Step_Start(11, "Entered the actual container in equipment id field and click edit button.", test, test1);

		scrollElementToView(driver, ContainerTab_Edit_Buton_EBK);
		waitForElement(driver, ContainerTab_Edit_Buton_EBK);
		click(driver, ContainerTab_Edit_Buton_EBK);
		
		scrollElementToView(driver, Equipment_ID_Textfield_EBK);
		waitForElement(driver, Equipment_ID_Textfield_EBK);
		clear(driver, Equipment_ID_Textfield_EBK);
		sendKeys(driver, Equipment_ID_Textfield_EBK, Actual_Container_Number);
		
		waitForElement(driver, Edit_Button_ContainerTab_EBK);
		click(driver, Edit_Button_ContainerTab_EBK);
		
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		
		waitForPopup(driver, popup_Message,SI_Saved_Popup);
		actPopup=getText(driver, popup_Message);
		if(actPopup.equals(SI_Saved_Popup) ) {
			System.out.println("Matched || Expected Popup : "+SI_Saved_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+SI_Saved_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else if(actPopup.equals(SI_Updated_Popup)) {
			System.out.println("Matched || Expected Popup : "+SI_Updated_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+SI_Updated_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		else {
			System.out.println("Not Matched || Expected Popup : "+SI_Saved_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+SI_Saved_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);
		
		
		Step_End(11, "Entered the actual container in equipment id field and click edit button.", test, test1);
		Step_Start(12, "now system validate to enter the consignee. and shipper", test, test1);

		// customer tab
		
				List<String> SH_CN_Customer = splitAndExpand(SH_CN_CustomerType);
				int j=0;
				for (int i = 0; i < SH_CN_Customer.size(); i++) {
					waitForElement(driver, Edit_Button_toolBar);
					click(driver, Edit_Button_toolBar);
					
							waitForElement(driver, EBK_Customer_Tab);
							click(driver, EBK_Customer_Tab);
							
					String customerType = String.format(EBK_Customer_Table_CustomerType, SH_CN_Customer.get(i));
					waitForElement(driver, customerType);
					if (isdisplayed(driver, customerType)) {
						scrollElementToView(driver, customerType);
						waitForDisplay(driver, customerType);

						click(driver, customerType);

						waitForElement(driver, EBK_Customer_Remove_Button);
						click(driver, EBK_Customer_Remove_Button);
					}
				
				
				scrollTop(driver);
				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);
				
				waitForPopup(driver, popup_Message,Shipper_Popup+"/"+Consignee_Popup);
				 actPopup=getText(driver, popup_Message);

				if(actPopup.equals(Shipper_Popup)) {
					System.out.println("Matched || Expected Popup : "+Shipper_Popup+" || Actual Popup : "+actPopup);
					Extent_pass_New(driver, "Matched || Expected Popup : "+Shipper_Popup+" || Actual Popup : "+actPopup, test, test1);
				
					click(driver, popup_Message_Ok_Button);

				}else if(actPopup.equals(Consignee_Popup)) {
					System.out.println("Matched || Expected Popup : "+Consignee_Popup+" || Actual Popup : "+actPopup);
					Extent_pass_New(driver, "Matched || Expected Popup : "+Consignee_Popup+" || Actual Popup : "+actPopup, test, test1);
					jsClick(driver, popup_Message_Ok_Button);
				}
				else {
					System.out.println("Not Matched || Expected Popup : "+Shipper_Popup+" / "+Consignee_Popup+" || Actual Popup : "+actPopup);
					Extent_fail(driver, "Not Matched || Expected Popup : "+Shipper_Popup+" / "+Consignee_Popup+" || Actual Popup : "+actPopup, test, test1);
				}
				
		Step_End(12, "now system validate to enter the consignee. and shipper", test, test1);
		Step_Start(13, "Enter Consignee and shipper customer details and click save button", test, test1);

		List<String> customer_Types = splitAndExpand(CustomerTypes_Add);
		String customer_Type=customer_Types.get(j);
			
		waitForElement(driver, Customer_Type_Dropdown_EBK);
		click(driver, Customer_Type_Dropdown_EBK);
		
		formatLocatorClick(driver, DropDown_Select, customer_Type);
		
		waitForElement(driver, customer_Search_Button_EBK);
		click(driver, customer_Search_Button_EBK);
		
		globalValueSearchWindow(driver, dropdownCondition, SearchBy_CustomerCode, Customer_Code, "", "", "", "");
		
		waitForElement(driver, CustomerName_Textfield_EBK);
		sendKeys(driver, CustomerName_Textfield_EBK, Customer_Name);
		
		waitForElement(driver, Address_1_Textfield_EBK);
		sendKeys(driver, Address_1_Textfield_EBK, Address_1);
		
		waitForElement(driver, Address_2_Textfield_EBK);
		sendKeys(driver, Address_2_Textfield_EBK, Address_2);
		
		waitForElement(driver, PO_Box_Textfield_EBK);
		sendKeys(driver, PO_Box_Textfield_EBK, PO_Box_No);
		
		waitForElement(driver, City_Textfield_EBK);
		sendKeys(driver, City_Textfield_EBK, City);
		
		waitForElement(driver, Country_Textfield_EBK);
		sendKeys(driver, Country_Textfield_EBK, Country);
		
		waitForElement(driver, country_Autocomplete_Value_EBK);
		click(driver, country_Autocomplete_Value_EBK);
		
		waitForElement(driver, Zip_Textfield_EBK);
		sendKeys(driver, Zip_Textfield_EBK, Zip);
		
		waitForElement(driver, Telephone_Textfield_EBK);
		sendKeys(driver, Telephone_Textfield_EBK, Telephone);
		
		waitForElement(driver, Fax_Textfield_EBK);
		sendKeys(driver, Fax_Textfield_EBK, Fax);
		
		waitForElement(driver, Email_Textfield_EBK);
		sendKeys(driver, Email_Textfield_EBK, Email);
		
		//Add
				waitForElement(driver, Customer_Tab_Add_EBK);
				click(driver, Customer_Tab_Add_EBK);
//		}
		
		
		
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		
		waitForPopup(driver, popup_Message,SI_Saved_Popup);
		 actPopup=getText(driver, popup_Message);
		if(actPopup.equals(SI_Saved_Popup) ) {
			System.out.println("Matched || Expected Popup : "+SI_Saved_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+SI_Saved_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else if(actPopup.equals(SI_Updated_Popup)) {
			System.out.println("Matched || Expected Popup : "+SI_Updated_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+SI_Updated_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		else {
			System.out.println("Not Matched || Expected Popup : "+SI_Saved_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+SI_Saved_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);
		
		j++;
	}	
		Step_End(13, "Enter Consignee and shipper customer details and click save button", test, test1);
		Step_Start(14, "Now system validate to enter cargo weight.", test, test1);

		scrollTop(driver);
		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);
		
		if (!Booking_Number.equals("")) {
			waitForElement(driver, EG_BookingNo_input);
			clearAndType(driver, EG_BookingNo_input, Booking_Number_5);
		}

		if (!Reference_Number.equals("")) {
			waitForElement(driver, EG_ReferenceNo_Input);
			clearAndType(driver, EG_ReferenceNo_Input, Reference_Number_5);
		}

		if (!bl_NumberInput.equals("")) {
			waitForElement(driver, EG_BLNo_input);
			clearAndType(driver, EG_BLNo_input, bl_NumberInput_5);
		}

		waitForElement(driver, EG_Refresh);
		click(driver, EG_Refresh);
		
		waitForElement(driver, EG_Retrieved_Record_AG_Gridcell);
		doubleClick(driver, EG_Retrieved_Record_AG_Gridcell);
		
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		
		waitForElement(driver, CommodityTab_EBK);
		click(driver, CommodityTab_EBK);
		waitForElement(driver, CommodityTab_EBK);

		
		scrollElementToView(driver, CommodityTab_Edit_Buton_EBK);
		waitForElement(driver, CommodityTab_Edit_Buton_EBK);
		waitForElement(driver, CommodityTab_Edit_Buton_EBK);
		click(driver, CommodityTab_Edit_Buton_EBK);
		
		waitForElement(driver, ECV_Cargo_Weight_Field);
		Newclear(driver, ECV_Cargo_Weight_Field);
		waitForElement(driver, ECV_Cargo_Weight_Field);
		sendKeys(driver, ECV_Cargo_Weight_Field, Cargo_Weight_Commodity_Greater);
		
		waitForElement(driver, Edit_btn_Commodity_EComm_Validator);
		click(driver, Edit_btn_Commodity_EComm_Validator);
		
		
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		
		
		waitForPopup(driver, popup_Message,Exceeding_Popup);
		 actPopup=getText(driver, popup_Message);
		if(actPopup.contains(Exceeding_Popup)) {
			System.out.println("Matched || Expected Popup : "+Exceeding_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+Exceeding_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+Exceeding_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+Exceeding_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);
		
		Step_End(14, "Now system validate to enter cargo weight.", test, test1);
		Step_Start(15, "Edit commodity and enter cargo weight below container max gros weight then click on edit button.", test, test1);

		waitForElement(driver, CommodityTab_EBK);
		click(driver, CommodityTab_EBK);
		
		
		scrollElementToView(driver, CommodityTab_Edit_Buton_EBK);
		waitForElement(driver, CommodityTab_Edit_Buton_EBK);
		waitForElement(driver, CommodityTab_Edit_Buton_EBK);
		click(driver, CommodityTab_Edit_Buton_EBK);
		
		waitForElement(driver, ECV_Cargo_Weight_Field);
		Newclear(driver, ECV_Cargo_Weight_Field);
		waitForElement(driver, ECV_Cargo_Weight_Field);
		sendKeys(driver, ECV_Cargo_Weight_Field, Cargo_Weight_Commodity);
		
		waitForElement(driver, Edit_btn_Commodity_EComm_Validator);
		click(driver, Edit_btn_Commodity_EComm_Validator);
		
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		
		waitForPopup(driver, popup_Message,Booking_Updated_Popup);
		actPopup=getText(driver, popup_Message);
		if(actPopup.contains(Booking_Updated_Popup)) {
			System.out.println("Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);
		
		Step_End(15, "Edit commodity and enter cargo weight below container max gros weight then click on edit button.", test, test1);
		Step_Start(16, "Now system validate to enter all mandatory details in commodity tab (  Invalid Commodity Group(s) Found in Commodity Tab)", test, test1);

		scrollTop(driver);
		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);
		
		if (!Booking_Number.equals("")) {
			waitForElement(driver, EG_BookingNo_input);
			clearAndType(driver, EG_BookingNo_input, Booking_Number_6);
		}

		if (!Reference_Number.equals("")) {
			waitForElement(driver, EG_ReferenceNo_Input);
			clearAndType(driver, EG_ReferenceNo_Input, Reference_Number_6);
		}

		if (!bl_NumberInput.equals("")) {
			waitForElement(driver, EG_BLNo_input);
			clearAndType(driver, EG_BLNo_input, bl_NumberInput_6);
		}

		waitForElement(driver, EG_Refresh);
		click(driver, EG_Refresh);
		
		waitForElement(driver, EG_Retrieved_Record_AG_Gridcell);
		doubleClick(driver, EG_Retrieved_Record_AG_Gridcell);
		
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		
		waitForElement(driver, CommodityTab_EBK);
		click(driver, CommodityTab_EBK);
		
		
		scrollElementToView(driver, CommodityTab_Edit_Buton_EBK);
		waitForElement(driver, CommodityTab_Edit_Buton_EBK);
		waitForElement(driver, CommodityTab_Edit_Buton_EBK);
		click(driver, CommodityTab_Edit_Buton_EBK);
		
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		
		waitForPopup(driver, popup_Message,Booking_Updated_Popup);
		 actPopup=getText(driver, popup_Message);
		if(actPopup.contains(Booking_Updated_Popup)) {
			System.out.println("Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);
		
		waitForElement(driver, Accept_Btn_EComm_Validator);
		click(driver, Accept_Btn_EComm_Validator);
		
		String invalidMessage=String.format(Invalid_Commodity_Message, Invalid_Commodity_Popup);
		waitForPopup(driver, invalidMessage,Invalid_Commodity_Popup);
		String actMessage=getText(driver, invalidMessage);

		if(actMessage.equals(Invalid_Commodity_Popup)) {

			System.out.println("Matched || Expected Popup : "+Invalid_Commodity_Popup+" || Actual Popup : "+actMessage);
			Extent_pass_New(driver, "Matched || Expected Popup : "+Invalid_Commodity_Popup+" || Actual Popup : "+actMessage, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+Invalid_Commodity_Popup+" || Actual Popup : "+actMessage);
			Extent_fail(driver, "Not Matched || Expected Popup : "+Invalid_Commodity_Popup+" || Actual Popup : "+actMessage, test, test1);
		}
		
		waitForElement(driver, Cancel_Button_Ecomm_Validator);
		click(driver, Cancel_Button_Ecomm_Validator);
		
		
		Step_End(16, "Now system validate to enter all mandatory details in commodity tab (  Invalid Commodity Group(s) Found in Commodity Tab)", test, test1);
		Step_Start(17, "Enter,package,commodity group,and commodity desc the click edit button.", test, test1);

		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		
		waitForElement(driver, CommodityTab_EBK);
		click(driver, CommodityTab_EBK);
		
		
		scrollElementToView(driver, CommodityTab_Edit_Buton_EBK);
		waitForElement(driver, CommodityTab_Edit_Buton_EBK);
		waitForElement(driver, CommodityTab_Edit_Buton_EBK);
		click(driver, CommodityTab_Edit_Buton_EBK);
		
		waitForElement(driver, Package_Textfield_EBK);
		Newclear(driver, Package_Textfield_EBK);
		waitForElement(driver, Package_Textfield_EBK);
		sendKeys(driver, Package_Textfield_EBK, Package_Code);
		
		formatLocatorClick(driver, Auto_Complete_Value_EBK, Package_Code);
		
		waitForElement(driver, ECV_Commodity_Group_Field);
		Newclear(driver, ECV_Commodity_Group_Field);
		waitForElement(driver, ECV_Commodity_Group_Field);
		sendKeys(driver, ECV_Commodity_Group_Field, Commodity_Code);
		
		formatLocatorClick(driver, Auto_Complete_Value_EBK, Commodity_Code);
		
		waitForElement(driver, ECV_Commodity_Description);
		Newclear(driver, ECV_Commodity_Description);
		waitForElement(driver, ECV_Commodity_Description);
		sendKeys(driver, ECV_Commodity_Description, Commodity_Desc);
		
		waitForElement(driver, Edit_btn_Commodity_EComm_Validator);
		click(driver, Edit_btn_Commodity_EComm_Validator);
		
		
		Step_End(17, "Enter,package,commodity group,and commodity desc the click edit button.", test, test1);
		Step_Start(18, "Now click save button and accept and submit.", test, test1);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		
		waitForPopup(driver, popup_Message,Booking_Updated_Popup);
		actPopup=getText(driver, popup_Message);
		if(actPopup.contains(Booking_Updated_Popup)) {
			System.out.println("Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+Booking_Updated_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);
		
		waitForElement(driver, Accept_Btn_EComm_Validator);
		click(driver, Accept_Btn_EComm_Validator);
		
		waitForElement(driver, Submit_Btn_EComm_Validator);
		click(driver, Submit_Btn_EComm_Validator);
		
		waitForPopup(driver, popup_Message,Booking_Created_Popup);
		actPopup=getText(driver, popup_Message);
		if(actPopup.contains(Booking_Created_Popup)) {
			System.out.println("Matched || Expected Popup : "+Booking_Created_Popup+" || Actual Popup : "+actPopup);
			Extent_pass_New(driver, "Matched || Expected Popup : "+Booking_Created_Popup+" || Actual Popup : "+actPopup, test, test1);
		}else {
			System.out.println("Not Matched || Expected Popup : "+Booking_Created_Popup+" || Actual Popup : "+actPopup);
			Extent_fail(driver, "Not Matched || Expected Popup : "+Booking_Created_Popup+" || Actual Popup : "+actPopup, test, test1);
		}
		click(driver, popup_Message_Ok_Button);
		
		Step_End(18, "Now click save button and accept and submit.", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}

}
