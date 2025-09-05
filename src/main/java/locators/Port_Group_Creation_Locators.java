package locators;

import java.util.Map;

import commonMethods.Testcases;
import commonMethods.Utils;

public interface Port_Group_Creation_Locators {
	Map<String, String> ExcelData = Utils.getDataAsMap(Testcases.conection_vale, "Port_Group_Creation", "Reference_Name",
			Testcases.environmentName);
	
	
	
	
	public static String Group_Description_Input = ExcelData.get("Group_Description_Input");
	public static String Load_And_Discharge_Button = ExcelData.get("Load_And_Discharge_Button");
	public static String First_Port_Search = ExcelData.get("First_Port_Search");
	public static String Second_Port_Search = ExcelData.get("Second_Port_Search");
	public static String First_Port_Add = ExcelData.get("First_Port_Add");
	public static String Second_Port_Add = ExcelData.get("Second_Port_Add");
	public static String Group_Code_Input = ExcelData.get("Group_Code_Input");
	public static String Global_Search_Close = ExcelData.get("Global_Search_Close");
	public static String User_Name_Search = ExcelData.get("User_Name_Search");
	public static String Group_Code_Search = ExcelData.get("Group_Code_Search");
	public static String Special_Button = ExcelData.get("Special_Button");
	public static String Reefer_Button = ExcelData.get("Reefer_Button");
	public static String Normal_Button = ExcelData.get("Normal_Button");
	public static String Group_Mapping_Add = ExcelData.get("Group_Mapping_Add");
	public static String Decision_Making_Checkbox = ExcelData.get("Decision_Making_Checkbox");
	public static String Close_Validation = ExcelData.get("Close_Validation");
	
	
	

}
