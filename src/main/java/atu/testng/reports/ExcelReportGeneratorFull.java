package atu.testng.reports;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.model.Log;

import atu.testng.reports.excel.ExcelReports.ExcelChart1;
import atu.testng.reports.excel.ExcelStyler;
import atu.testng.reports.utils.Directory;
import commonMethods.TestNgXml;
import commonMethods.Testcases;
import commonMethods.Utils;

public class ExcelReportGeneratorFull {
	
	static String testNG_xml_With_Split_option = Utils.getDataFromTestConfig("testNG_xml_With_Split");

	static class TestStep {
		String S_No, description, status, time;

		public TestStep(String S_No, String description, String status, String time) {
			this.S_No = S_No;
			this.description = description;
			this.status = status;
			this.time = time;
		}
	}

	static class TestCase {
		String S_No, name, status, Description, Duration;
		List<TestStep> steps = new ArrayList<>();

		public TestCase(String S_No, String name, String status, String Description, String Duration) {
			this.S_No = S_No;
			this.name = name;
			this.status = status;
			this.Description = Description;
			this.Duration = Duration;
		}
	}

	public static void generateExcelReportFull(List<ExtentTest> extentTests, String filePath,
			Map<String, String> testDataValues, Map<String, String> UrlValues) throws Exception {

		XSSFWorkbook workbook = new XSSFWorkbook();
		List<TestCase> testCases = getMockData(extentTests);

		// Test Summary Sheet
		XSSFSheet summarySheet = workbook.createSheet("Test Summary");
		createSummarySheet(summarySheet, testCases, workbook);

		// Test Case List Sheet
		XSSFSheet caseListSheet = workbook.createSheet("Test Case List");
		createTestCaseList(workbook, caseListSheet, testCases, testDataValues, UrlValues);

//        // Individual Test Case Sheets
//        int k=1;
//        for (TestCase tc : testCases) {
//            XSSFSheet sheet = workbook.createSheet("SheetName_"+k);
//            createStepDescriptionSheet(workbook,sheet, tc);
//            k++;
//        }

		// Write to file
		FileOutputStream out = new FileOutputStream(filePath);
		workbook.write(out);
		out.close();
		workbook.close();
		System.out.println("Excel report generated successfully.");

	}

	public static List<Map<String, String>> parseExtentReport(String htmlFilePath) throws Exception {
		List<Map<String, String>> resultList = new ArrayList<>();
		Document doc = Jsoup.parse(new File(htmlFilePath), "UTF-8");

		Elements testItems = doc.select("li.test-item");

		for (Element item : testItems) {
			String scriptId = item.select("p.name").text().trim();
			String status = item.attr("status").trim();

			// 🔥 Skip blocks without status or with blank scriptId (like author headings)
			if (status.isEmpty() || scriptId.isEmpty()) {
				continue;
			}

			Map<String, String> resultMap = new HashMap<>();
			resultMap.put("CR_NO", "LRPP-XXXX");
			resultMap.put("SCRIPT_ID", scriptId);
			resultMap.put("SCENARIO", "Parsed from HTML");
			resultMap.put("STATUS", status.toUpperCase());

			// Add failure reason if failed
			if (status.equalsIgnoreCase("fail")) {
				Elements failDetails = item
						.select("div.test-contents div.detail-body div.event-row span.badge.log.fail-bg + td + td div");
				if (!failDetails.isEmpty()) {
					String failureReason = failDetails.text().trim();
					resultMap.put("FAIL_REASON", failureReason);
				}
			}

			resultList.add(resultMap);
		}

		return resultList;
	}

	public static List<String> getDistinctModuleNames(List<String> moduleNames) {
		// Using LinkedHashSet to maintain insertion order and remove duplicates
		return new ArrayList<>(new LinkedHashSet<>(moduleNames));
	}

	public static int getModuleCount(List<String> moduleNames, String targetModule) {
		int count = 0;
		for (String module : moduleNames) {
			if (module.equalsIgnoreCase(targetModule)) {
				count++;
			}
		}
		return count;
	}

//	public static void copyRowStyle(Row templateRow, Row targetRow) {
//	    for (int i = 0; i < templateRow.getLastCellNum(); i++) {
//	        Cell templateCell = templateRow.getCell(i, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
//	        Cell newCell = targetRow.createCell(i);
//	        if (templateCell != null) {
//	            CellStyle newStyle = templateRow.getSheet().getWorkbook().createCellStyle();
//	            newStyle.cloneStyleFrom(templateCell.getCellStyle());
//	            newCell.setCellStyle(newStyle);
//	        }
//	    }
//	}
	public static void generateExcelReport() throws Exception {
		String projectName = Utils.getDataFromTestConfig("Project_Name");
		String authorName = Utils.getDataFromTestConfig("Author_Name");
		String DOC_No = Utils.getDataFromTestConfig("DOC_No");
		String currentDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss.SSS"));
		String refNo = Utils.getDataFromTestConfig("Ref_No");
		String revisionNo = Utils.getDataFromTestConfig("Revision_No");
		String versionName = Utils.getDataFromTestConfig("Version_Name");
		String changeSummary = Utils.getDataFromTestConfig("Change_Summary");
		String preparedBy = Utils.getDataFromTestConfig("Prepared_By");
		String approvedBy = Utils.getDataFromTestConfig("Approved_By");
		String reviewedBy = Utils.getDataFromTestConfig("Reviewed_By");
		String Test_Execution_History_Details_Start_Row = Utils
				.getDataFromTestConfig("Test_Execution_History_Details_Start_Row");
		String typeOfTesting = Utils.getDataFromTestConfig("Type_of_Testing");
		String testingCycleNo = Utils.getDataFromTestConfig("Testing_Cycle_No");
		String Test_Scenarios_Details_Start_Row = Utils.getDataFromTestConfig("Test_Scenarios_Details_Start_Row");
		String crNo = Utils.getDataFromTestConfig("CR_No");
		String cannotExecute = Utils.getDataFromTestConfig("Cannot_Execute");
		String CommentForExcelReport = Utils.getDataFromTestConfig("CommentForExcelReport");
		String Failure_Reason_Option_For_Excel_Report = Utils
				.getDataFromTestConfig("Failure_Reason_Option_For_Excel_Report");
		String Excel_Report_Template_File_Path = Utils.getDataFromTestConfig("Excel_Report_Template_File_Path");
		// 1. Load Excel Template
		String templatePath = System.getProperty("user.dir") + Excel_Report_Template_File_Path + ".xlsx";
		List<String> actualModulenames = getDistinctModuleNames(Testcases.ExecutedModuleNames);
		String moduleresult = String.join(", ", actualModulenames);
		FileInputStream fis = new FileInputStream(templatePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheetAt(0);

		// ================================
		// 🔹 SECTION 1: DESIGN REVISION HISTORY
		// ================================

		int revisionRowIndex = 2; // Row 3
		Row revisionRow = sheet.getRow(revisionRowIndex);
		if (revisionRow != null) {
			revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(projectName);
			revisionRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(refNo);
		}
		revisionRowIndex = 3; // Row 4
		revisionRow = sheet.getRow(revisionRowIndex);
		if (revisionRow != null) {
			revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(moduleresult);
			revisionRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(versionName);
		}
		revisionRowIndex = 4; // Row 5
		revisionRow = sheet.getRow(revisionRowIndex);
		if (revisionRow != null) {
			revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(authorName);
		}
		revisionRowIndex = 5; // Row 6
		revisionRow = sheet.getRow(revisionRowIndex);
		if (revisionRow != null) {
			revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(DOC_No);
		}
		revisionRowIndex = 9; // Row 10
		revisionRow = sheet.getRow(revisionRowIndex);
		if (revisionRow != null) {
			revisionRow.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(revisionNo);
			revisionRow.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(currentDate);
			revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(changeSummary);
			revisionRow.getCell(4, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(preparedBy);
			revisionRow.getCell(5, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(approvedBy);
			revisionRow.getCell(6, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(reviewedBy);
		}

		// ================================
		// 🔹 SECTION 2: EXECUTION HISTORY
		// ================================
		XSSFSheet sheet1 = workbook.getSheetAt(1);

		int executionRowIndex = 2; // Row 3
		Row execRow = sheet1.getRow(executionRowIndex);
		if (execRow != null) {
			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(projectName);
			execRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(refNo);
		}
		executionRowIndex = 3; // Row 4
		execRow = sheet1.getRow(executionRowIndex);
		if (execRow != null) {
			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(moduleresult);
			execRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(versionName);
		}
		executionRowIndex = 4; // Row 5
		execRow = sheet1.getRow(executionRowIndex);
		if (execRow != null) {
			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(authorName);
		}
		executionRowIndex = 5; // Row 6
		execRow = sheet1.getRow(executionRowIndex);
		if (execRow != null) {
			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(DOC_No);
		}

		executionRowIndex = Integer.parseInt(Test_Execution_History_Details_Start_Row) - 1; // Row 10
		int nextrow = 0;
		// if (execRow != null) {
		for (String names : actualModulenames) {
			execRow = sheet1.getRow(executionRowIndex + nextrow);
			execRow.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(typeOfTesting);
			execRow.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(names);
			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(currentDate);
			execRow.getCell(4, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(testingCycleNo);
			execRow.getCell(5, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(crNo);
			int totalModuleCount = getModuleCount(TestNgXml.Module_Name, names);
			int executedModuleCount = getModuleCount(Testcases.ExecutedModuleNames, names);
			int passcount = 0;
			int failcount = 0;
			try {
				passcount = Testcases.PassedmoduleCountMap.get(names);
			} catch (Exception e) {
			}
			try {
				failcount = Testcases.failedmoduleCountMap.get(names);
			} catch (Exception e) {
			}
			execRow.getCell(6, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(" TS - " + executedModuleCount
					+ "/" + totalModuleCount + " \r\n TC - " + passcount + "/" + executedModuleCount);
			execRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(passcount);
			execRow.getCell(8, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(failcount);
			execRow.getCell(9, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(cannotExecute);
			execRow.getCell(10, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(CommentForExcelReport);
			nextrow++;
		}
//		}

		// ================================
		// 🔹 SECTION 3: TEST SCENARIOS
		// ================================
		XSSFSheet sheet2 = workbook.getSheetAt(2);

		int testScenariosIndex = 2; // Row 3
		Row scenarioRow = sheet2.getRow(testScenariosIndex);
		if (scenarioRow != null) {
			scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(projectName);
			scenarioRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(refNo);
		}
		testScenariosIndex = 3; // Row 4
		scenarioRow = sheet2.getRow(testScenariosIndex);
		if (scenarioRow != null) {
			scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(moduleresult);
			scenarioRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(versionName);
		}
		testScenariosIndex = 4; // Row 5
		scenarioRow = sheet2.getRow(testScenariosIndex);
		if (scenarioRow != null) {
			scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(authorName);
		}
		testScenariosIndex = 5; // Row 6
		scenarioRow = sheet2.getRow(testScenariosIndex);
		if (scenarioRow != null) {
			scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(DOC_No);
		}
		executionRowIndex = Integer.parseInt(Test_Scenarios_Details_Start_Row) - 1; // Row 11
		nextrow = 0;
		// if (execRow != null) {
		for (int i = 0; i < Testcases.passedDatasets.size(); i++) {
			execRow = sheet2.getRow(executionRowIndex + nextrow);
			execRow.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(crNo);
			execRow.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
					.setCellValue(Testcases.passedDatasets.get(i));
			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
					.setCellValue(Testcases.Passed_Mail_Description.get(i));
			execRow.getCell(6, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue("Pass");
			execRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(" ");
			nextrow++;
		}
		for (int i = 0; i < Testcases.failedDatasets.size(); i++) {
			execRow = sheet2.getRow(executionRowIndex + nextrow);
			execRow.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(crNo);
			execRow.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
					.setCellValue(Testcases.failedDatasets.get(i));
			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
					.setCellValue(Testcases.failed_Mail_Description.get(i));
			execRow.getCell(6, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue("Fail");
			if (Failure_Reason_Option_For_Excel_Report.equalsIgnoreCase("Yes")) {
				execRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
						.setCellValue(Testcases.excelfailedreasons.get(i));
			}
			nextrow++;
		}

		// ================================
		// 🔚 Save File
		// ================================
		String timestamp = new SimpleDateFormat("yyyy-MM-dd_HHmmss").format(new Date());
		String outputPath = System.getProperty("user.dir") + "/Excel_Report1/";
		Directory.mkDirs(outputPath);
		String Excel_Report_Name = "LRP_Test_Report_" + timestamp + ".xlsx";
		System.out.println("Excel_Report_Name : "+Excel_Report_Name);
		FileOutputStream fos = new FileOutputStream(outputPath + Excel_Report_Name);
		workbook.write(fos);
		workbook.close();
		fis.close();
		fos.close();
		
		
		String option = testNG_xml_With_Split_option.trim();

		if (option.equalsIgnoreCase("Yes")) {
			String summaryDirPath = outputPath + "MasterExcel/";
			new File(summaryDirPath).mkdirs();

			String summaryPath = summaryDirPath + "Report_Metadata.xlsx";
			File summaryFile = new File(summaryPath);
			Workbook summaryWorkbook;
			Sheet summarySheet;

			if (summaryFile.exists()) {
				FileInputStream summaryFis = new FileInputStream(summaryFile);
				summaryWorkbook = new XSSFWorkbook(summaryFis);
				summarySheet = summaryWorkbook.getSheetAt(0);
				summaryFis.close();
			} else {
				summaryWorkbook = new XSSFWorkbook();
				summarySheet = summaryWorkbook.createSheet("Report Log");
				Row header = summarySheet.createRow(0);
				header.createCell(0).setCellValue("Report Name");
			}

			int lastRow = summarySheet.getLastRowNum() + 1;
			Row newRow = summarySheet.createRow(lastRow);
			newRow.createCell(0).setCellValue(Excel_Report_Name);
			summarySheet.autoSizeColumn(0);

			FileOutputStream summaryFos = new FileOutputStream(summaryPath);
			summaryWorkbook.write(summaryFos);
			summaryWorkbook.close();
			summaryFos.close();
		}
		
	}

//	public static void generateExcelReport() throws Exception {
//	    String projectName = Utils.getDataFromTestConfig("Project_Name");
//	    String authorName = Utils.getDataFromTestConfig("Author_Name");
//	    String DOC_No = Utils.getDataFromTestConfig("DOC_No");
//	    String currentDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss.SSS"));
//	    String refNo = Utils.getDataFromTestConfig("Ref_No");
//	    String revisionNo = Utils.getDataFromTestConfig("Revision_No");
//	    String versionName = Utils.getDataFromTestConfig("Version_Name");
//	    String changeSummary = Utils.getDataFromTestConfig("Change_Summary");
//	    String preparedBy = Utils.getDataFromTestConfig("Prepared_By");
//	    String approvedBy = Utils.getDataFromTestConfig("Approved_By");
//	    String reviewedBy = Utils.getDataFromTestConfig("Reviewed_By");
//	    String typeOfTesting = Utils.getDataFromTestConfig("Type_of_Testing");
//	    String testingCycleNo = Utils.getDataFromTestConfig("Testing_Cycle_No");
//	    String crNo = Utils.getDataFromTestConfig("CR_No");
//	    String cannotExecute = Utils.getDataFromTestConfig("Cannot_Execute");
//	    String CommentForExcelReport = Utils.getDataFromTestConfig("CommentForExcelReport");
//		// 1. Load Excel Template
//		String templatePath = System.getProperty("user.dir")
//				+ "/uploads/Excel_For_Test_Report/LRP_Automation_Report_Template.xlsx";
//		List<String> actualModulenames = getDistinctModuleNames(Testcases.ExecutedModuleNames);
//		String moduleresult = String.join(", ", actualModulenames);
//		FileInputStream fis = new FileInputStream(templatePath);
//		XSSFWorkbook workbook = new XSSFWorkbook(fis);
//		XSSFSheet sheet = workbook.getSheetAt(0);
//
//		// ================================
//		// 🔹 SECTION 1: DESIGN REVISION HISTORY
//		// ================================
//
//		int revisionRowIndex = 2; // Row 3
//		Row revisionRow = sheet.getRow(revisionRowIndex);
//		if (revisionRow != null) {
//			revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
//					.setCellValue(projectName);
//			revisionRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(refNo);
//		}
//		revisionRowIndex = 3; // Row 4
//		revisionRow = sheet.getRow(revisionRowIndex);
//		if (revisionRow != null) {
//			revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(moduleresult);
//			revisionRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(versionName);
//		}
//		revisionRowIndex = 4; // Row 5
//		revisionRow = sheet.getRow(revisionRowIndex);
//		if (revisionRow != null) {
//			revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(authorName);
//		}
//		revisionRowIndex = 5; // Row 6
//		revisionRow = sheet.getRow(revisionRowIndex);
//		if (revisionRow != null) {
//			revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(DOC_No);
//		}
//		revisionRowIndex = 9; // Row 10
//		revisionRow = sheet.getRow(revisionRowIndex);
//		if (revisionRow != null) {
//			revisionRow.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(revisionNo);
//			revisionRow.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(currentDate);
//			revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
//					.setCellValue(changeSummary);
//			revisionRow.getCell(4, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(preparedBy);
//			revisionRow.getCell(5, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(approvedBy);
//			revisionRow.getCell(6, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(reviewedBy);
//		}
//
//		// ================================
//		// 🔹 SECTION 2: EXECUTION HISTORY
//		// ================================
//		XSSFSheet sheet1 = workbook.getSheetAt(1);
//		
//		int executionRowIndex = 2; // Row 3
//		Row execRow = sheet1.getRow(executionRowIndex);
//		if (execRow != null) {
//			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
//					.setCellValue(projectName);
//			execRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(refNo);
//		}
//		executionRowIndex = 3; // Row 4
//		execRow = sheet1.getRow(executionRowIndex);
//		if (execRow != null) {
//			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(moduleresult);
//			execRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(versionName);
//		}
//		executionRowIndex = 4; // Row 5
//		execRow = sheet1.getRow(executionRowIndex);
//		if (execRow != null) {
//			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(authorName);
//		}
//		executionRowIndex = 5; // Row 6
//		execRow = sheet1.getRow(executionRowIndex);
//		if (execRow != null) {
//			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(DOC_No);
//		}
//		 
//		 executionRowIndex = 10; // Starting row
//		Row templateExecRow = sheet1.getRow(executionRowIndex); // Template row
//
//		int nextrow = 0;
//		for (String names : actualModulenames) {
//		    Row row = sheet1.getRow(executionRowIndex + nextrow);
//		    if (row == null) {
//		        row = sheet1.createRow(executionRowIndex + nextrow);
//		        copyRowStyle(templateExecRow, row); // ✅ inject template style
//		    }
//
//		    row.getCell(1).setCellValue(typeOfTesting);
//		    row.getCell(2).setCellValue(names);
//		    row.getCell(3).setCellValue(currentDate);
//		    row.getCell(4).setCellValue(testingCycleNo);
//		    row.getCell(5).setCellValue(crNo);
//		    int totalModuleCount = getModuleCount(TestNgXml.Module_Name, names);
//		    int executedModuleCount = getModuleCount(Testcases.ExecutedModuleNames, names);
//		    int passcount = Testcases.PassedmoduleCountMap.getOrDefault(names, 0);
//		    int failcount = Testcases.failedmoduleCountMap.getOrDefault(names, 0);
//		    row.getCell(5).setCellValue(" TS - " + executedModuleCount + "/" + totalModuleCount +
//		                                " \n TC - " + failcount + "/" + executedModuleCount);
//		    row.getCell(6).setCellValue(passcount);
//		    row.getCell(7).setCellValue(failcount);
//		    row.getCell(8).setCellValue(cannotExecute);
//		    row.getCell(9).setCellValue(CommentForExcelReport);
//		    nextrow++;
//		}
//		// ================================
//		// 🔹 SECTION 3: TEST SCENARIOS
//		// ================================
//		XSSFSheet sheet2 = workbook.getSheetAt(2);
//		int testScenariosIndex = 2; // Row 3
//		Row scenarioRow = sheet2.getRow(testScenariosIndex);
//		if (scenarioRow != null) {
//			scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
//					.setCellValue(projectName);
//			scenarioRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(refNo);
//		}
//		testScenariosIndex = 3; // Row 4
//		scenarioRow = sheet2.getRow(testScenariosIndex);
//		if (scenarioRow != null) {
//			scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(moduleresult);
//			scenarioRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(versionName);
//		}
//		testScenariosIndex = 4; // Row 5
//		scenarioRow = sheet2.getRow(testScenariosIndex);
//		if (scenarioRow != null) {
//			scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(authorName);
//		}
//		testScenariosIndex = 5; // Row 6
//		scenarioRow = sheet2.getRow(testScenariosIndex);
//		if (scenarioRow != null) {
//			scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(DOC_No);
//		}
//		int scenarioRowIndex = 10;
//		Row templateScenarioRow = sheet2.getRow(scenarioRowIndex);
//		int nextScenarioRow = 0;
//		// ✅ Pass list
//		for (int i = 0; i < Testcases.passedDatasets.size(); i++) {
//		    Row row = sheet2.getRow(scenarioRowIndex + nextScenarioRow);
//		    if (row == null) {
//		        row = sheet2.createRow(scenarioRowIndex + nextScenarioRow);
//		        copyRowStyle(templateScenarioRow, row);
//		    }
//		    row.getCell(1).setCellValue(crNo);
//		    row.getCell(2).setCellValue(Testcases.passedDatasets.get(i));
//		    row.getCell(3).setCellValue(Testcases.Passed_Mail_Description.get(i));
//		    row.getCell(4).setCellValue("Pass");
//		    row.getCell(5).setCellValue(" ");
//		    nextScenarioRow++;
//		}
//		// ✅ Fail list
//		for (int i = 0; i < Testcases.failedDatasets.size(); i++) {
//		    Row row = sheet2.getRow(scenarioRowIndex + nextScenarioRow);
//		    if (row == null) {
//		        row = sheet2.createRow(scenarioRowIndex + nextScenarioRow);
//		        copyRowStyle(templateScenarioRow, row);
//		    }
//		    row.getCell(1).setCellValue(crNo);
//		    row.getCell(2).setCellValue(Testcases.failedDatasets.get(i));
//		    row.getCell(3).setCellValue(Testcases.failed_Mail_Description.get(i));
//		    row.getCell(4).setCellValue("Fail");
//		    row.getCell(5).setCellValue(CustomTestListener.failedreason.get(i));
//		    nextScenarioRow++;
//		}
//		// ================================
//		// 🔚 Save File
//		// ================================
//		String timestamp = new SimpleDateFormat("yyyy-MM-dd_HHmmss").format(new Date());
//		String outputPath = System.getProperty("user.dir") + "/Excel_Report1/";
//		Directory.mkDirs(outputPath);
//
//		FileOutputStream fos = new FileOutputStream(outputPath + "LRP_Test_Report_" + timestamp + ".xlsx");
//		workbook.write(fos);
//		workbook.close();
//		fis.close();
//		fos.close();
//	}

	private static List<TestCase> getMockData(List<ExtentTest> extentTests) {
		List<TestCase> cases = new ArrayList<>();

		int TC = 1;
		for (ExtentTest test : extentTests) {
			String name = test.getModel().getName();
			String status = test.getModel().getStatus().toString(); // status is an enum
			String rawDescription = Optional.ofNullable(test.getModel().getDescription()).orElse("");
			String description = Jsoup.parse(rawDescription).text();

			Date startTime = test.getModel().getStartTime();
			Date endTime = test.getModel().getEndTime();
			long duration = endTime.getTime() - startTime.getTime();
			String Timeduration = convertMillisToMinutesString(duration);
			String TC_No = String.valueOf(TC);

			TestCase tc = new TestCase(TC_No, name, status, description, Timeduration);

			// Steps
			List<Log> logs = test.getModel().getLogs();
			int Step = 1;
			for (Log log : logs) {
				String stepNo = String.valueOf(Step);
				String stepDetails = log.getDetails();
				String stepDescription = Jsoup.parse(stepDetails).text();
				String stepStatus = log.getStatus().toString();
				String stepTime = log.getTimestamp().toString();
				tc.steps.add(new TestStep(stepNo, stepDescription, stepStatus, stepTime));
				Step++;
			}
			cases.add(tc);
			TC++;
		}

		return cases;
	}

	private static void createSummarySheet(XSSFSheet sheet, List<TestCase> cases, XSSFWorkbook workbook) {
		int total = cases.size();
		int passed = (int) cases.stream().filter(tc -> tc.status.equalsIgnoreCase("Pass")).count();
		int failed = total - passed;

		Row row = sheet.createRow(0);
		Cell cell = row.createCell(0);
		cell.setCellValue("Total Test Cases");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(0);
		cell = row.createCell(1);
		cell.setCellValue(total);
		ExcelStyler.setHeaderCellStyle(workbook, cell);

		row = sheet.createRow(1);
		cell = row.createCell(0);
		cell.setCellValue("Test Cases Passed");
		ExcelStyler.setResultCellStyle(workbook, cell, 1);
		cell = row.createCell(1);
		cell.setCellValue(passed);
		ExcelStyler.setResultCellStyle(workbook, cell, 1);

		row = sheet.createRow(2);
		cell = row.createCell(0);
		cell.setCellValue("Test Cases Failed");
		ExcelStyler.setResultCellStyle(workbook, cell, 2);
		cell = row.createCell(1);
		cell.setCellValue(failed);
		ExcelStyler.setResultCellStyle(workbook, cell, 2);

		row = sheet.createRow(3);
		cell = row.createCell(0);
		cell.setCellValue("Test Cases Skipped");
		ExcelStyler.setResultCellStyle(workbook, cell, 3);
		cell = row.createCell(1);
		cell.setCellValue("0");
		ExcelStyler.setResultCellStyle(workbook, cell, 3);

		byte[] arrayOfByte = ExcelChart1.writeChartToExcel(passed, failed, 0);
		int i = workbook.addPicture(arrayOfByte, 6);
		CreationHelper localCreationHelper = workbook.getCreationHelper();
		Drawing localDrawing = sheet.createDrawingPatriarch();
		ClientAnchor localClientAnchor = localCreationHelper.createClientAnchor();
		localClientAnchor.setCol1(0);
		localClientAnchor.setRow1(6);
		Picture localPicture = localDrawing.createPicture(localClientAnchor, i);
		localPicture.resize();

	}

	private static void createTestCaseList(XSSFWorkbook workbook, XSSFSheet sheet, List<TestCase> cases,
			Map<String, String> testDataValues, Map<String, String> UrlValues) {
		Row header = sheet.createRow(0);
		Cell cell = header.createCell(0);
		cell.setCellValue("S_No");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(0);

		cell = header.createCell(1);
		cell.setCellValue("Test Case");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(1);

		cell = header.createCell(2);
		cell.setCellValue("Status");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(2);

		cell = header.createCell(3);
		cell.setCellValue("Description");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(3);

		cell = header.createCell(4);
		cell.setCellValue("Test Data Used");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(4);

		cell = header.createCell(5);
		cell.setCellValue("Environment");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(5);

		cell = header.createCell(6);
		cell.setCellValue("Time Taken");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(6);

		int rowIndex = 1;
		for (TestCase tc : cases) {
			Row row = sheet.createRow(rowIndex++);
			row.createCell(0).setCellValue(tc.S_No);
			row.createCell(1).setCellValue(tc.name);
			sheet.autoSizeColumn(1);
			Cell cel = row.createCell(2);
			cel.setCellValue(tc.status);
			int styleStatus = 1;
			if (tc.status.contains("Fail") || tc.status.contains("fail")) {
				styleStatus = 2;
			}
			ExcelStyler.setResultCellStyle(workbook, cel, styleStatus);
			row.createCell(3).setCellValue(tc.Description);

			String testdata = testDataValues.get(tc.name);
			String Url = UrlValues.get(tc.name);
			row.createCell(4).setCellValue(testdata);
			row.createCell(5).setCellValue(Url);
			row.createCell(6).setCellValue(tc.Duration);
		}
	}

	private static void createStepDescriptionSheet(XSSFWorkbook workbook, XSSFSheet sheet, TestCase testCase) {
		Row header = sheet.createRow(0);
		Cell cell = header.createCell(0);
		cell.setCellValue("S_No");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(0);

		cell = header.createCell(1);
		cell.setCellValue("Step Description");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(1);

		cell = header.createCell(2);
		cell.setCellValue("Status");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(2);

		cell = header.createCell(3);
		cell.setCellValue("Time Taken");
		ExcelStyler.setHeaderCellStyle(workbook, cell);
		sheet.autoSizeColumn(3);

		int rowIndex = 1;
		for (TestStep step : testCase.steps) {
			Row row = sheet.createRow(rowIndex++);
			row.createCell(0).setCellValue(step.S_No);
			row.createCell(1).setCellValue(step.description);
			row.createCell(2).setCellValue(step.status);
			row.createCell(3).setCellValue(step.time);
		}
	}

	public static String convertMillisToMinutesString(long millis) {
		double minutes = millis / 60000.0; // Convert to minutes with fraction
		return String.format("%.1f min", minutes); // One decimal place
	}

	public static String convertMillisToSecondsString(long millis) {
		double seconds = millis / 1000.0; // Convert to seconds
		return String.format("%.1f sec", seconds); // One decimal place
	}

}
