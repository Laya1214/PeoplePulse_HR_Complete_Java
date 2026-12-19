package com.peoplepulse.driver;
import com.peoplepulse.config.Config;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.firefox.*;
import java.time.*;
public final class Driver {
    private static final ThreadLocal<WebDriver> TL=new ThreadLocal<>();
    private Driver(){} 
    public static void start(){
        String b=Config.get("browser");
        WebDriver d;
        if("firefox".equalsIgnoreCase(b)){
            FirefoxOptions o=new FirefoxOptions();
            if(Config.headless())o.addArguments("-headless");
            d=new FirefoxDriver(o);
        }else{ChromeOptions o=new ChromeOptions();o.addArguments("--start-maximized","--disable-notifications");if(Config.headless())o.addArguments("--headless=new","--window-size=1440,1000");d=new ChromeDriver(o);}d.manage().timeouts().implicitlyWait(Duration.ZERO);d.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));TL.set(d);}public static WebDriver get(){return TL.get();}public static void stop(){if(TL.get()!=null){TL.get().quit();TL.remove();}}}