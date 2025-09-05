package MasterExcelReport;

public class FinalReportListener{
	
	public static void main(String[] args) {

		try {
            System.out.println("Consolidated excel report is generating...\n");
            FinalReport.generateReport();
            FinalReportWriter.writeFinalExcelReport();
            System.out.println("\nConsolidated excel report generated successfully.");
        } catch (Exception e) {
            System.err.println("Error while generating final report:");
            e.printStackTrace();
        }
	}
}
