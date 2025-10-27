package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass 
{
	public Properties p;
	public Logger logger;
	public WebDriver d;
	@BeforeClass(groups= {"sanity","regression","master"})
	@Parameters({"browser","os"})
	public void setUp(String browser, String os) throws IOException, URISyntaxException
	{
		p=new Properties();
		FileReader file=new FileReader("./src//test//resources//config.properties");
		p.load(file);
		logger=LogManager.getLogger(this.getClass());
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
				DesiredCapabilities cap=new DesiredCapabilities();
				
				switch(os)
				{
					case "windows": cap.setPlatform(Platform.WIN11); break;
					case "mac": cap.setPlatform(Platform.MAC); break;
					default: System.out.println("Invalid os");
				}
				
				switch (browser)
				{
					case "chrome": cap.setBrowserName("chrome"); break;
					case "internet explorer": cap.setBrowserName("internet explorer"); break;
					case "edge": cap.setBrowserName("MicrosoftEdge"); break;
					case "firefox": cap.setBrowserName("firefox"); break;
					default: System.out.println("Invalid browser");
				}
				URI u=new URI("http://192.168.1.5:4444"); //Selenium grid Uri
				URL url=u.toURL();
				d=new RemoteWebDriver(url,cap);
				ChromeOptions op=new ChromeOptions();
				op.merge(cap);
				
		}
			else if(p.getProperty("execution_env").equalsIgnoreCase("local"))
			{
				switch(browser)
				{
					case "chrome": d=new ChromeDriver(); break;
					case "edge": d=new EdgeDriver(); break;
					case "firefox": d=new FirefoxDriver(); break;
				}
			}
		
		d.manage().deleteAllCookies();
		d.manage().window().maximize();
		d.get(p.getProperty("url"));
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@AfterClass(groups= {"sanity","regression","master"})
	public void tearDown()
	{
		d.quit();
	}
	
	public String getRandomString()
	{
		String str=RandomStringUtils.randomAlphabetic(5);
		return str;
	}
	
	public String getRandomNumbers()
	{
		String str=RandomStringUtils.randomNumeric(10);
		return str;
	}
	
	

}
