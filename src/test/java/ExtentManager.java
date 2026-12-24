
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports createReport() {

        // Define report location
        String reportPath = "test-output/SauceDemoReport.html";

        // Create Spark Reporter
        ExtentSparkReporter spark =
                new ExtentSparkReporter(reportPath);

        // Configure report
        spark.config().setDocumentTitle("SauceDemo Automation Report");
        spark.config().setReportName("Login Test Results");

        // Create ExtentReports object
        ExtentReports extent = new ExtentReports();

        // Attach Spark Reporter
        extent.attachReporter(spark);

        // Return report object
        return extent;

    }
}
