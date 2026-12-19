package com.peoplepulse.tests.ui;
import com.peoplepulse.driver.Driver;import org.openqa.selenium.WebDriver;import org.testng.annotations.*;
public class BaseUiTest {protected WebDriver driver;@BeforeMethod public void start(){Driver.start();driver=Driver.get();}@AfterMethod(alwaysRun=true) public void stop(){Driver.stop();}}