package MasterExcelReport;

import java.io.*;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import atu.testng.reports.utils.Directory;
import commonMethods.Testcases;
import commonMethods.Utils;

public class FinalReportWriter {

    public static List<String> getDistinctModuleNames(List<String> moduleNames) {
        return new ArrayList<>(new LinkedHashSet<>(moduleNames));
    }

    public static void writeFinalExcelReport() throws Exception {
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
        String Excel_Report_Template_File_Path = Utils.getDataFromTestConfig("Excel_Report_Template_File_Path");

        // Load Template
        String templatePath = System.getProperty("user.dir") + Excel_Report_Template_File_Path + ".xlsx";
        List<String> actualModulenames = getDistinctModuleNames(ExcelReport.moduleNames);
        String moduleresult = String.join(", ", actualModulenames);

        FileInputStream fis = new FileInputStream(templatePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);        
        XSSFSheet sheet = workbook.getSheetAt(0);

        // SECTION 1: DESIGN REVISION HISTORY
        Row revisionRow;

        revisionRow = sheet.getRow(2);
        if (revisionRow != null) {
            revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(projectName);
            revisionRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(refNo);
        }

        revisionRow = sheet.getRow(3);
        if (revisionRow != null) {
            revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(moduleresult);
            revisionRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(versionName);
        }

        revisionRow = sheet.getRow(4);
        if (revisionRow != null) {
            revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(authorName);
        }

        revisionRow = sheet.getRow(5);
        if (revisionRow != null) {
            revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(DOC_No);
        }

        revisionRow = sheet.getRow(9);
        if (revisionRow != null) {
            revisionRow.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(revisionNo);
            revisionRow.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(currentDate);
            revisionRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(changeSummary);
            revisionRow.getCell(4, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(preparedBy);
            revisionRow.getCell(5, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(approvedBy);
            revisionRow.getCell(6, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(reviewedBy);
        }

        // SECTION 2: TEST EXECUTION HISTORY
        XSSFSheet executionSheet = workbook.getSheet("Test Execution History");
        if (executionSheet == null) {
            executionSheet = workbook.getSheetAt(1);
        }
        
        Row templateHeaderRow = executionSheet.getRow(8);
        Map<String, Integer> templateHeaderMap = new HashMap<>();

        for (Cell cell : templateHeaderRow) {
            if (cell == null || cell.getCellTypeEnum() == CellType.BLANK) continue;

            String header = cell.getStringCellValue().trim().toLowerCase();
            if (!header.isEmpty()) {
                int colIndex = cell.getColumnIndex();
                templateHeaderMap.put(header, colIndex);
            }
        }

        String mergedReportPath = FinalReport.mergedOutputPath;
        FileInputStream mergedFis = new FileInputStream(mergedReportPath);
        XSSFWorkbook mergedWorkbook = new XSSFWorkbook(mergedFis);
        XSSFSheet mergedSheet = mergedWorkbook.getSheetAt(0);

        Row mergedHeaderRow = mergedSheet.getRow(0);
        Map<String, Integer> mergedHeaderMap = new HashMap<>();

        for (Cell cell : mergedHeaderRow) {
            if (cell == null || cell.getCellTypeEnum() == CellType.BLANK) continue;

            String header = cell.getStringCellValue().trim().toLowerCase();
            if (!header.isEmpty()) {
                int colIndex = cell.getColumnIndex();
                mergedHeaderMap.put(header, colIndex);
            }
        }
        
        int executionRowIndex = 2; // Row 3
		Row execRow = executionSheet.getRow(executionRowIndex);
		if (execRow != null) {
			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
					.setCellValue(projectName);
			execRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(refNo);
		}
		executionRowIndex = 3; // Row 4
		execRow = executionSheet.getRow(executionRowIndex);
		if (execRow != null) {
			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(moduleresult);
			execRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(versionName);
		}
		executionRowIndex = 4; // Row 5
		execRow = executionSheet.getRow(executionRowIndex);
		if (execRow != null) {
			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(authorName);
		}
		executionRowIndex = 5; // Row 6
		execRow = executionSheet.getRow(executionRowIndex);
		if (execRow != null) {
			execRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(DOC_No);
		}

        int writeRowIndex = 9;
        for (int i = 1; i <= mergedSheet.getLastRowNum(); i++) {
            Row sourceRow = mergedSheet.getRow(i);
            if (sourceRow == null) continue;

            Row targetRow = executionSheet.createRow(writeRowIndex++);

            for (String header : mergedHeaderMap.keySet()) {
                Integer sourceCol = mergedHeaderMap.get(header);
                Integer targetCol = templateHeaderMap.get(header);

                if (targetCol != null) {
                    Cell sourceCell = sourceRow.getCell(sourceCol, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    Cell targetCell = targetRow.createCell(targetCol);

                    CellType cellType = sourceCell.getCellTypeEnum();
                    switch (cellType) {
                        case STRING:
                            targetCell.setCellValue(sourceCell.getStringCellValue());
                            break;
                        case NUMERIC:
                            targetCell.setCellValue(sourceCell.getNumericCellValue());
                            break;
                        case BOOLEAN:
                            targetCell.setCellValue(sourceCell.getBooleanCellValue());
                            break;
                        case FORMULA:
                            targetCell.setCellFormula(sourceCell.getCellFormula());
                            break;
                        case BLANK:
                            targetCell.setCellValue("");
                            break;
                        default:
                            targetCell.setCellValue(sourceCell.toString());
                            break;
                    }
                }
            }
        }

        mergedWorkbook.close();
        mergedFis.close();
        
     // SHEET 3: Test Scenarios
        XSSFSheet scenarioSheet = workbook.getSheet("Test Scenarios");
        if (scenarioSheet == null) {
            scenarioSheet = workbook.getSheetAt(2);
        }
        
        Row templateHeaderRow1 = scenarioSheet.getRow(9);
        Map<String, Integer> templateHeaderMap1 = new HashMap<>();

        for (Cell cell : templateHeaderRow1) {
            if (cell == null || cell.getCellTypeEnum() == CellType.BLANK) continue;

            String header = cell.getStringCellValue().trim().toLowerCase();
            if (!header.isEmpty()) {
                int colIndex = cell.getColumnIndex();
                templateHeaderMap1.put(header, colIndex);
            }
        }

        String mergedReportPath1 = FinalReport.mergedOutputPath;
        FileInputStream mergedFis1 = new FileInputStream(mergedReportPath1);
        XSSFWorkbook mergedWorkbook1 = new XSSFWorkbook(mergedFis1);
        XSSFSheet mergedSheet1 = mergedWorkbook1.getSheetAt(1);

        Row mergedHeaderRow1 = mergedSheet1.getRow(0);
        Map<String, Integer> mergedHeaderMap1 = new HashMap<>();

        for (Cell cell : mergedHeaderRow1) {
            if (cell == null || cell.getCellTypeEnum() == CellType.BLANK) continue;

            String header = cell.getStringCellValue().trim().toLowerCase();
            if (!header.isEmpty()) {
                int colIndex = cell.getColumnIndex();
                mergedHeaderMap1.put(header, colIndex);
            }
        }

        int testScenariosIndex = 2;
        Row scenarioRow = scenarioSheet.getRow(testScenariosIndex);
        if (scenarioRow != null) {
            scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(projectName);
            scenarioRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(refNo);
        }

        testScenariosIndex = 3;
        scenarioRow = scenarioSheet.getRow(testScenariosIndex);
        if (scenarioRow != null) {
            scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(moduleresult);
            scenarioRow.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(versionName);
        }

        testScenariosIndex = 4;
        scenarioRow = scenarioSheet.getRow(testScenariosIndex);
        if (scenarioRow != null) {
            scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(authorName);
        }

        testScenariosIndex = 5;
        scenarioRow = scenarioSheet.getRow(testScenariosIndex);
        if (scenarioRow != null) {
            scenarioRow.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).setCellValue(DOC_No);
        }

        int writeRowIndex1 = 10;
        for (int i = 1; i <= mergedSheet1.getLastRowNum(); i++) {
            Row sourceRow = mergedSheet1.getRow(i);
            if (sourceRow == null) continue;

            Row targetRow = scenarioSheet.createRow(writeRowIndex1++);

            for (String header : mergedHeaderMap1.keySet()) {
                Integer sourceCol = mergedHeaderMap1.get(header);
                Integer targetCol = templateHeaderMap1.get(header);

                if (targetCol != null) {
                    Cell sourceCell = sourceRow.getCell(sourceCol, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    Cell targetCell = targetRow.createCell(targetCol);

                    CellType cellType = sourceCell.getCellTypeEnum();
                    switch (cellType) {
                        case STRING:
                            targetCell.setCellValue(sourceCell.getStringCellValue());
                            break;
                        case NUMERIC:
                            targetCell.setCellValue(sourceCell.getNumericCellValue());
                            break;
                        case BOOLEAN:
                            targetCell.setCellValue(sourceCell.getBooleanCellValue());
                            break;
                        case FORMULA:
                            targetCell.setCellFormula(sourceCell.getCellFormula());
                            break;
                        case BLANK:
                            targetCell.setCellValue("");
                            break;
                        default:
                            targetCell.setCellValue(sourceCell.toString());
                            break;
                    }
                }
            }
        }

        mergedWorkbook1.close();
        mergedFis1.close();
        
        
        // Save Final Report
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HHmmss").format(new Date());
        String outputPath = System.getProperty("user.dir") + "/Excel_Report1/MasterExcel/Consolidated_ExcelReport/";
        Directory.mkDirs(outputPath);
        String Final_Report_Name = "Final_Excel_Report_" + timestamp + ".xlsx";

        FileOutputStream fos = new FileOutputStream(outputPath + Final_Report_Name);
        workbook.write(fos);
        workbook.close();
        fis.close();
        fos.close();

        System.out.println("Final report generated: " + Final_Report_Name);
    }
}
