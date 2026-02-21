package base;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

public class Bases {
	public static ChromeDriver driver;
	@BeforeClass
	public void st() {
		driver=new ChromeDriver();
		driver.get("https://www.toolsqa.com/selenium-training?q=headers");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	

}}
