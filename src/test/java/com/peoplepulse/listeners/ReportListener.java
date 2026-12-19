package com.peoplepulse.listeners;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.peoplepulse.driver.Driver;
import org.openqa.selenium.*;
import org.testng.*;
import java.nio.file.*;
public class ReportListener implements ITestListener,ISuiteListener {
    private static ExtentReports report;
    private static final ThreadLocal<ExtentTest> test=new ThreadLocal<>();
    public void onStart(ISuite s){
        try{Files.createDirectories(Paths.get("reports"));
        ExtentSparkReporter spark=new ExtentSparkReporter("reports/PeoplePulse-Report.html");
        spark.config().setDocumentTitle("PeoplePulse HR Results");
        spark.config().setReportName("UI and API Regression");
        report=new ExtentReports();
        report.attachReporter(spark);
        report.setSystemInfo("Framework","Selenium-TestNG + REST Assured");
    }
    catch(Exception e){
        throw new RuntimeException(e);
    }
}
public void onTestStart(ITestResult r){
    test.set(report.createTest(r.getMethod().getDescription()==null?r.getName():r.getMethod().getDescription()));
}
public void onTestSuccess(ITestResult r){
    test.get().pass("Passed");
}
public void onTestFailure(ITestResult r){
    test.get().fail(r.getThrowable());
    try{
        if(Driver.get()!=null){
            String shot=((TakesScreenshot)Driver.get()).getScreenshotAs(OutputType.BASE64);
            test.get().addScreenCaptureFromBase64String(shot,"Failure screenshot");
        }
    }
    catch(Exception ignored){}
}
public void onTestSkipped(ITestResult r){
    test.get().skip(r.getThrowable());
}
public void onFinish(ISuite s){if(report!=null)report.flush();}}