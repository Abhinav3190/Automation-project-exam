package page;


import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Pagess {
	ChromeDriver driver;
	
	@FindBy(xpath="/html/body/header/nav/div/div/div[3]/div/div[1]/ul/li[3]/a")
	WebElement tab;
	@FindBy(xpath="/html/body/div[1]/div[4]/div/div[1]/div[1]/div[4]/div/a")
	WebElement enroll;
	
	@FindBy(xpath="//*[@id=\"first-name\"]")
	WebElement fname;
	
	@FindBy(xpath="//*[@id=\"last-name\"]")
	WebElement lname;
	
	@FindBy(xpath="//*[@id=\"email\"]")
	WebElement email;

	@FindBy(xpath="//*[@id=\"mobile\"]")
	WebElement mobile;
	
	@FindBy(xpath="//*[@id=\"country\"]")
	WebElement drop;
	
	@FindBy(xpath="//*[@id=\"city\"]")
	WebElement city;
	
	@FindBy(xpath="//*[@id=\"message\"]")
	WebElement messaage;
	
	
	public Pagess(ChromeDriver driver) {
       this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void title() {
		String exptitl ="Tools QA - Selenium Training";
		String act=driver.getTitle();
		System.out.println(act);
//		Assert.assertEquals(act, exptitl);
		if(exptitl.equals(act))
		{
			System.out.println("title ---"+act);
		}
		else {			
			System.out.println("fail");
		}
		
		
	}
	
	
	
	
//	public void tab() {
//		tab.click();
//		
//	driver.switchTo().window("https://www.toolsqa.com/selenium-training?q=headers");
//		
	//}
	
	public void enroll() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)");
		
		
		
		enroll.click();
	}
	
	public void fill(String name,String Lname,String Email,String Mobil,String City,String Message) {
		fname.sendKeys(name);
		lname.sendKeys(Lname);
		email.sendKeys(Email);
		mobile.sendKeys(Email);
		city.sendKeys(City);
		messaage.sendKeys(Message);
		
	}
	public void drop() {
		Select ob=new Select(drop);
		ob.selectByValue("194");
		
		
		
	}
	
	public void url() {
		String expurl="https://www.toolsqa.com/selenium-training?q=headers#enroll-form";
	String act=driver.getCurrentUrl();
		System.out.println(act);
		Assert.assertEquals(act, expurl);
		
	}
	public void screen() throws IOException {
		File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("D:\\SOFTWARE TESTING\\Screenshot\\exam.png"));		
}
	
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

}
