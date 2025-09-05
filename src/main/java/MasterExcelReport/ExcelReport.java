package MasterExcelReport;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

public class ExcelReport {

	public static List<String> getReportNamesFromMetadata(String metadataPath) throws IOException {
		List<String> reportNames = new ArrayList<>();

		try (FileInputStream fis = new FileInputStream(metadataPath); XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

			XSSFSheet sheet = workbook.getSheetAt(0);

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				if (row != null) {
					Cell cell = row.getCell(0);
					if (cell != null) {
						String name = cell.getStringCellValue().trim();
						reportNames.add(name);
					}
				}
			}
		}

		System.out.println("Stored Report Names from Metadata:");
		reportNames.forEach(System.out::println);

		return reportNames;
	}
	
	static List<String> moduleNames = new ArrayList<>();
	
	public static List<List<String>> extractReportDataIfMatch(List<String> allReportNames, String reportFolderPath)
	        throws IOException {

	    List<List<String>> matchedReportData = new ArrayList<>();
	    File baseDir = new File(reportFolderPath);
	    boolean headerCaptured = false;

	    if (!baseDir.exists() || !baseDir.isDirectory()) {
	        System.out.println("Report folder path is invalid: " + reportFolderPath);
	        return matchedReportData;
	    }

	    for (String storedName : allReportNames) {
	        String expectedFileName = storedName.trim();
	        File reportFile = new File(baseDir, expectedFileName);

	        if (!reportFile.exists()) {
	            System.out.println("File not found: " + reportFile.getAbsolutePath());
	            continue;
	        }


	        try (FileInputStream fis = new FileInputStream(reportFile);
	             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

	            XSSFSheet sheet = workbook.getSheet("Test Execution History");
	            if (sheet == null) {
	                System.out.println("Sheet 'Test Execution History' not found in: " + expectedFileName);
	                continue;
	            }

	            int headerRowIndex = 8;
	            int startRowIndex = 9;
	            int lastRowIndex = sheet.getLastRowNum();

	            if (!headerCaptured) {
	                Row headerRow = sheet.getRow(headerRowIndex);
	                if (headerRow != null && !isRowEmpty(headerRow)) {
	                    List<String> headers = new ArrayList<>();
	                    for (Cell cell : headerRow) {
	                        cell.setCellType(CellType.STRING);
	                        headers.add(cell.getStringCellValue().trim());
	                    }
	                    matchedReportData.add(headers);
	                    headerCaptured = true;
	                }
	            }

	            for (int i = startRowIndex; i <= lastRowIndex; i++) {
	                Row row = sheet.getRow(i);
	                if (row == null || isRowEmpty(row)) {
	                    break;
	                }

	                List<String> rowData = new ArrayList<>();
	                for (Cell cell : row) {
	                    cell.setCellType(CellType.STRING);
	                    rowData.add(cell.getStringCellValue().trim());
	                }

	                matchedReportData.add(rowData);
	            }
	        }
	    }

	    return matchedReportData;
	}

    private static boolean isRowEmpty(Row row) {
        if (row == null) return true;

        for (Cell cell : row) {
            cell.setCellType(CellType.STRING);
            if (cell.getStringCellValue() != null && !cell.getStringCellValue().trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public static void writeToNewExcel(List<List<String>> mergedData, List<List<String>> scenarioData, String outputPath) throws IOException {
        if (mergedData == null || mergedData.isEmpty()) return;

        List<String> headers = mergedData.get(0);
        List<List<String>> rawData = mergedData.subList(1, mergedData.size());

        int moduleNameIdx = headers.indexOf("Module Name");
        int dateIdx = headers.indexOf("Testing Date");
        int tsIdx = headers.indexOf("Total No. of Test Scenarios / Cases Executed.");
        int tcIdx = tsIdx;
        int passIdx = headers.indexOf("Pass");
        int failIdx = headers.indexOf("Fail");
        int cannotExecIdx = headers.indexOf("Cannot Execute");

        Map<String, List<String>> mergedDataMap = new LinkedHashMap<>();

        for (List<String> row : rawData) {
            String moduleName = row.get(moduleNameIdx);

            if (!mergedDataMap.containsKey(moduleName)) {
                mergedDataMap.put(moduleName, new ArrayList<>(row));
            } else {
                List<String> existingRow = mergedDataMap.get(moduleName);

                String[] tsNew = row.get(tsIdx).split("TC")[0].trim().replace("TS -", "").trim().split("/");
                String[] tsOld = existingRow.get(tsIdx).split("TC")[0].trim().replace("TS -", "").trim().split("/");

                int tsNewNum = Integer.parseInt(tsNew[0].trim());
                int tsOldNum = Integer.parseInt(tsOld[0].trim());
                String tsDenominator = tsOld[1].trim();

                String[] tcNew = row.get(tcIdx).split("TC -")[1].trim().split("/");
                String[] tcOld = existingRow.get(tcIdx).split("TC -")[1].trim().split("/");

                int tcNewNum = Integer.parseInt(tcNew[0].trim());
                int tcOldNum = Integer.parseInt(tcOld[0].trim());
                int tcNewDen = Integer.parseInt(tcNew[1].trim());
                int tcOldDen = Integer.parseInt(tcOld[1].trim());

                String newTS = "TS - " + (tsOldNum + tsNewNum) + "/" + tsDenominator;
                String newTC = "TC - " + (tcOldNum + tcNewNum) + "/" + (tcOldDen + tcNewDen);
                existingRow.set(tsIdx, newTS + " \n " + newTC);

                double pass = Double.parseDouble(row.get(passIdx));
                double existingPass = Double.parseDouble(existingRow.get(passIdx));
                existingRow.set(passIdx, String.valueOf(pass + existingPass));

                double fail = Double.parseDouble(row.get(failIdx));
                double existingFail = Double.parseDouble(existingRow.get(failIdx));
                existingRow.set(failIdx, String.valueOf(fail + existingFail));

                double ce = Double.parseDouble(row.get(cannotExecIdx));
                double existingCE = Double.parseDouble(existingRow.get(cannotExecIdx));
                existingRow.set(cannotExecIdx, String.valueOf(ce + existingCE));

                String dateStr1 = existingRow.get(dateIdx);
                String dateStr2 = row.get(dateIdx);
                if (isDateAfter(dateStr2, dateStr1)) {
                    existingRow.set(dateIdx, dateStr2);
                }
            }
        }
        
        List<List<String>> writtenData = new ArrayList<>();

        try (XSSFWorkbook workbook = new XSSFWorkbook(); FileOutputStream fos = new FileOutputStream(outputPath)) {
            XSSFSheet mergedSheet = workbook.createSheet("Merged Report");
            int rowNum = 0;
            Row headerRow = mergedSheet.createRow(rowNum++);
            for (int i = 0; i < headers.size(); i++) {
                headerRow.createCell(i).setCellValue(headers.get(i));
            }

            for (List<String> rowData : mergedDataMap.values()) {
                Row row = mergedSheet.createRow(rowNum++);
                List<String> writtenRow = new ArrayList<>();
                for (int i = 0; i < rowData.size(); i++) {
                	String cellValue = rowData.get(i);
                    row.createCell(i).setCellValue(cellValue);
                    writtenRow.add(cellValue);
                }
                writtenData.add(writtenRow);
            }

            if (scenarioData != null && !scenarioData.isEmpty()) {
                XSSFSheet scenarioSheet = workbook.createSheet("Scenario Details");
                rowNum = 0;
                for (List<String> rowData : scenarioData) {
                    Row row = scenarioSheet.createRow(rowNum++);
                    for (int i = 0; i < rowData.size(); i++) {
                        row.createCell(i).setCellValue(rowData.get(i));
                    }
                }
            }

            workbook.write(fos);
            System.out.println("\nExcel written with both sheets: " + outputPath);
            int moduleNameIndex = headers.indexOf("Module Name");
            if (moduleNameIndex == -1) {
                System.out.println("Header 'Module Name' not found.");
            } else {
                System.out.println("Module Names:");
                for (List<String> row : writtenData) {
                    if (moduleNameIndex < row.size()) {
                        String moduleName = row.get(moduleNameIndex);
                        moduleNames.add(moduleName);
                    }
                }
            }
        }
    }
    private static boolean isDateAfter(String newDateStr, String oldDateStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss.SSS");
            LocalDateTime newDate = LocalDateTime.parse(newDateStr, formatter);
            LocalDateTime oldDate = LocalDateTime.parse(oldDateStr, formatter);
            return newDate.isAfter(oldDate);
        } catch (Exception e) {
            return false;
        }
    }
    
    public static List<List<String>> extractSecondSheetData(List<String> allReportNames, String reportFolderPath, String sheetName) throws IOException {
        List<List<String>> sheetData = new ArrayList<>();
        boolean headerCaptured = false;
        int headerRowIndex = 9;

        for (String storedName : allReportNames) {
            File file = new File(reportFolderPath, storedName);
            if (!file.exists()) continue;

            try (FileInputStream fis = new FileInputStream(file);
                 XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

                XSSFSheet sheet = workbook.getSheet(sheetName);
                if (sheet == null) continue;

                int lastRow = sheet.getLastRowNum();

                if (!headerCaptured) {
                    Row headerRow = sheet.getRow(headerRowIndex);
                    if (headerRow != null && !isRowEmpty(headerRow)) {
                        List<String> headerData = new ArrayList<>();
                        for (Cell cell : headerRow) {
                            cell.setCellType(CellType.STRING);
                            headerData.add(cell.getStringCellValue().trim());
                        }
                        sheetData.add(headerData);
                        headerCaptured = true;
                    }
                }

                for (int i = headerRowIndex + 1; i <= lastRow; i++) {
                    Row row = sheet.getRow(i);
                    if (row == null || isRowEmpty(row)) continue;

                    List<String> rowData = new ArrayList<>();
                    for (Cell cell : row) {
                        cell.setCellType(CellType.STRING);
                        rowData.add(cell.getStringCellValue().trim());
                    }

                    if (!rowData.isEmpty() && rowData.stream().anyMatch(s -> !s.isEmpty())) {
                        sheetData.add(rowData);
                    }
                }
            }
        }

        return sheetData;
    }


	public static void clearReportMetadataExcel() throws IOException {
		String outputPath = System.getProperty("user.dir") + "/Excel_Report1/MasterExcel/";
		String summaryPath = outputPath + "Report_Metadata.xlsx";

		File file = new File(summaryPath);
		if (!file.exists()) {
			System.out.println("Metadata file does not exist: " + summaryPath);
			return;
		}

		FileInputStream fis = new FileInputStream(file);
		Workbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheetAt(0);

		int lastRow = sheet.getLastRowNum();
		for (int i = lastRow; i > 0; i--) {
			Row row = sheet.getRow(i);
			if (row != null) {
				sheet.removeRow(row);
			}
		}

		fis.close();

		FileOutputStream fos = new FileOutputStream(file);
		workbook.write(fos);
		workbook.close();
		fos.close();

		System.out.println("Report_Metadata.xlsx cleared (header retained).");
	}
	
	
}
