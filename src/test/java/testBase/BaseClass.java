package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	
public WebDriver driver;
  public Logger logger;
  public Properties p;
	
    
    @BeforeClass
    @Parameters({"os","browser"})
	public void setUp(String os,String br) throws IOException
		{
    	   FileReader file=new FileReader("./src/test/resources/config.properties");
    	   p=new Properties();
    	   p.load(file);
		   logger=LogManager.getLogger("BaseClass");
		   
		   switch(br.toLowerCase())
		   {
		     case "chrome":driver=new ChromeDriver();
		     break;
		     case "edge":driver=new EdgeDriver();
		     break;
		     default:System.out.println("invalid browser name...");
		     return;
		   }
		   
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		   driver.get(p.getProperty("appURL"));  //reding url from properties from properties file
		   driver.manage().window().maximize();
			
		}
	   
	   @AfterClass
	 public	void tearDown()
		{
			driver.quit();
		}
	   
	   
	   public String randomString()
		{
			String generateString=RandomStringUtils.randomAlphabetic(5);
			return generateString;
		}
		
		public String randomNumber()
		{
			String generatenumber=RandomStringUtils.randomNumeric(10);
			return generatenumber;
		}
		
		public String randomAlphaNumeric()
		{
			String generateString=RandomStringUtils.randomAlphabetic(5);
			String generatenumber=RandomStringUtils.randomNumeric(3);
			return (generateString+"@"+generatenumber);
		}
		public String captureScreen(String name) throws IOException{
			String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
			
			TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
			File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
			
			String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\" + name + "_" + timeStamp + ".png";
			File targetFile = new File(targetFilePath);
			
			sourceFile.renameTo(targetFile);
			
			return targetFilePath;
		}
}
