package locators;

import java.util.Map;

import commonMethods.Testcases;
import commonMethods.Utils;

public interface Feeder_Schedule_Locators {
	Map<String, String> ExcelData = Utils.getDataAsMap(Testcases.conection_vale, "Feeder_Schedule_Locators", "Reference_Name", Testcases.environmentName);

	public static String FS_Vessel_Search = ExcelData.get("FS_Vessel_Search");
	public static String FS_Serice_Code_Search = ExcelData.get("FS_Serice_Code_Search");
	public static String FS_Voyage_Number_Input = ExcelData.get("FS_Voyage_Number_Input");
	public static String FS_Bound_Input = ExcelData.get("FS_Bound_Input");

	public static String FS_Show_button = ExcelData.get("FS_Show_button");
	public static String Port_Search_Button = ExcelData.get("Port_Search_Button");
	public static String Terminal_Search_Button = ExcelData.get("Terminal_Search_Button");
	public static String Add_Grid_Port = ExcelData.get("Add_Grid_Port");
	public static String operator_Search = ExcelData.get("operator_Search");
	public static String Vendor_Add_Button = ExcelData.get("Vendor_Add_Button");
	public static String Departure_Date_l = ExcelData.get("Departure_Date_l");
	public static String Arrival_Date_l = ExcelData.get("Arrival_Date_l");





}
