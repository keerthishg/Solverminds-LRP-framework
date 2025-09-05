package MasterExcelReport;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import atu.testng.reports.utils.Directory;

public class FinalReport {
	
	static String mergedOutputPath;

    public static void generateReport() throws Exception {
        String basePath = System.getProperty("user.dir");
        String metadataPath = basePath + "/Excel_Report1/MasterExcel/Report_Metadata.xlsx";
        String reportFolderPath = basePath + "/Excel_Report1/";
        
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HHmmss").format(new Date());
		String outputPath = System.getProperty("user.dir") + "/Excel_Report1/MasterExcel/";
		Directory.mkDirs(outputPath);
		
        mergedOutputPath = outputPath + "Merged_Report_"+timestamp+".xlsx";

        List<String> reportNames = ExcelReport.getReportNamesFromMetadata(metadataPath);
        List<List<String>> reportData = ExcelReport.extractReportDataIfMatch(reportNames, reportFolderPath);
        List<List<String>> scenarioData = ExcelReport.extractSecondSheetData(reportNames, reportFolderPath, "Test Scenarios");

        if (!reportData.isEmpty()) {
            ExcelReport.writeToNewExcel(reportData, scenarioData, mergedOutputPath);
            System.out.println("Data extracted and written to merged report.");
        } else {
            System.out.println("No matching report name found in metadata.");
        }
    }
}
