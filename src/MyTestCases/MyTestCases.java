package MyTestCases;

import java.io.File;
import java.io.IOException;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class MyTestCases {

	String MyWebsite="https://codenboxautomationlab.com/practice/";
	Random rand=new Random();
	WebDriver driver= new ChromeDriver();

	
	@BeforeTest
	public void MySetUP() {
		driver.get(MyWebsite);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
	
	@Test(enabled = false)
	public void RadioButtonTest() {
		
		
		WebElement RadioButtonDiv= driver.findElement(By.id("radio-btn-example"));
		
		RadioButtonDiv.findElements(By.tagName("input")).get(0).click();
		//Assertion 
		boolean ActualResult=RadioButtonDiv.findElements(By.tagName("input")).get(0).isSelected();
		boolean ExpectedResult =true;
		
		Assert.assertEquals(ActualResult, ExpectedResult);
		

	}
	
	@Test(enabled=false)
	public void DynamicDropDown() throws InterruptedException {
		String []countries = {"jo","sy","ir"};
		int randomIndex=rand.nextInt(countries.length);
		String country=countries[randomIndex];
		WebElement DynamicDropDownInput= driver.findElement(By.id("autocomplete"));
		DynamicDropDownInput.sendKeys(country);

		 Thread.sleep(1000);
		 
		 driver.findElement(By.id("autocomplete")).sendKeys(Keys.ARROW_DOWN,Keys.ENTER);
		 Thread.sleep(3000);
		 System.out.println(driver.findElement(By.id("autocomplete")).getText());

	}
	
	@Test(enabled=false)
	public void SelectTag() throws InterruptedException {
		
		WebElement SelectTag=driver.findElement(By.id("dropdown-class-example"));
		Select MySelector=new Select(SelectTag);
		MySelector.selectByIndex(0);//will choose select
		Thread.sleep(2000);
		MySelector.selectByVisibleText("Selenium");
		Thread.sleep(2000);

		MySelector.selectByValue("option2");
	}
	
	
	@Test(enabled=false)
	public void CheckBoxTag() {
		WebElement ChecBoxesDiv=driver.findElement(By.id("checkbox-example"));
		List<WebElement>AllCheckBoxes=ChecBoxesDiv.findElements(By.tagName("input"));
		//to select all items inside this list
		for(int i=0;i<AllCheckBoxes.size();i++) {
			
			AllCheckBoxes.get(i).click();
			
			//Assertion
			Assert.assertEquals(AllCheckBoxes.get(i).isSelected(), true);
			
		}
		
		
	}
	
	@Test(enabled = false)
	
	public void SwitchWindow() {
		
		WebElement OpenWindowButton=driver.findElement(By.id("openwindow"));
		OpenWindowButton.click();
		//handles=>the name of the set 
		
		Set<String>handles =driver.getWindowHandles();
		List<String>AllTabs=new ArrayList<>(handles);
		driver.switchTo().window(AllTabs.get(1));//get(1) for new window
		System.out.println(driver.getTitle());//to know i'm in which window
		driver.switchTo().window(AllTabs.get(0));
		System.out.println(driver.getTitle());
	}
	
	@Test(enabled = false)
	public void SwitchTab() throws InterruptedException {
		driver.findElement(By.id("opentab"));
		
		Set<String>handles =driver.getWindowHandles();
		List<String>AllTabs=new ArrayList<>(handles);
		driver.switchTo().window(AllTabs.get(1));
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		driver.switchTo().window(AllTabs.get(0));
	}

	@Test(enabled = false)
	public void SwitchToAlert() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,500)");
		String myName="bayan";
		driver.findElement(By.id("name")).sendKeys(myName);
		
//		driver.findElement(By.id("alertbtn")).click();
//		driver.switchTo().alert().accept();
		driver.findElement(By.id("confirmbtn")).click();
		System.out.println(driver.switchTo().alert().getText().contains(myName));//contains:for assertion
		boolean ActualValue=driver.switchTo().alert().getText().contains(myName);
		Assert.assertEquals(ActualValue, true);
		driver.switchTo().alert().dismiss();




	}
	@Test(enabled = false)
	public void TheTable() {
		WebElement TheTable=driver.findElement(By.id("product"));
		List<WebElement>AllData =TheTable.findElements(By.tagName("td"));
		for(int i=0;i<AllData.size();i++) {
			
			
			System.out.println(AllData.get(i).getText());
		}
		
		
	}
	@Test(enabled = false)
	public void HideAndShowButtons() {
		
		WebElement HideButton=driver.findElement(By.id("hide-textbox"));
		WebElement ShowButton=driver.findElement(By.id("show-textbox"));
		HideButton.click();//Now the Text Box hiddin
		WebElement TextBox=driver.findElement(By.id("displayed-text"));
		boolean ActualResult=TextBox.isDisplayed(); 
		boolean ExpectedResult=false; //because we are pressed on hide button ,but if we select the show button this will be true
		Assert.assertEquals(ActualResult, ExpectedResult);

	}
	
	@Test(enabled = false)
	public void EnableAndDisableButtons() {
		
		WebElement DisableButton=driver.findElement(By.id("disabled-button"));
		DisableButton.click();
		WebElement TextBox=driver.findElement(By.id("enabled-example-input"));
		boolean ActualResult=TextBox.isEnabled(); 
		boolean ExpectedResult=false;
		Assert.assertEquals(ActualResult, ExpectedResult);

	}
	
	@Test(enabled = false)
	public void MouseHover() throws InterruptedException {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,1700)");
		Thread.sleep(3000);
		WebElement HoverButton=driver.findElement(By.id("mousehover"));
		Actions action=new Actions(driver);
		action.moveToElement(HoverButton).build().perform();
		driver.findElement(By.linkText("Reload")).click();

	}
	@Test(enabled = false)
	public void Calendar() throws IOException, InterruptedException {
		Date myDate=new Date();
		String FileName=myDate.toString().replace(":", "-");
		
		driver.findElement(By.linkText("Booking Calendar")).click();
		Set<String>handles =driver.getWindowHandles();//these 3 rows to move to a new tab
		List<String>AllTabs=new ArrayList<>(handles);
		driver.switchTo().window(AllTabs.get(1));
		Thread.sleep(7000);
		TakesScreenshot ts=(TakesScreenshot)driver;
		File file=ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("./screenshot/"+FileName+".jpg"));

	}
	@Test(enabled = false)
	public void Iframe() {
		driver.switchTo().frame("iframe-name");
		driver.findElement(By.cssSelector(".ct-mobile-meta-item.btn-nav-mobile.open-menu")).click();
	}
	
	@Test
	public void DownloadLink() {
		driver.findElement(By.cssSelector(".wp-block-button__link.wp-element-button")).click();

	}
	
}
