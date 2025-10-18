import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
public class javasteat extends DataTest {
	WebDriver driver=new EdgeDriver();
	String MyWebSite="https://automationteststore.com/";
	String SignUp="https://automationteststore.com/index.php?rt=account/create";

	@BeforeTest
	public void mysetup()
	{
		driver.get(MyWebSite);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

	}

	@Test (priority = 1)
	public void mytestcases() throws InterruptedException
	{
		driver.navigate().to(SignUp);
		WebElement FirstName=driver.findElement(By.id("AccountFrm_firstname"));
		WebElement LastName=driver.findElement(By.id("AccountFrm_lastname"));
		WebElement Email=driver.findElement(By.id("AccountFrm_email")); 
		WebElement Telephone=driver.findElement(By.id("AccountFrm_telephone")); 
		WebElement TheFax = driver.findElement(By.id("AccountFrm_fax"));
		WebElement AddressOne = driver.findElement(By.id("AccountFrm_address_1"));
		WebElement City=driver.findElement(By.id("AccountFrm_city"));
		WebElement Thecountry = driver.findElement(By.id("AccountFrm_country_id"));
        WebElement TheState = driver.findElement(By.id("AccountFrm_zone_id"));
        WebElement ThePostalCode = driver.findElement(By.id("AccountFrm_postcode"));
        
		Select mySelectElementForcountry = new Select(Thecountry);
		Select mySelectElementForState = new Select(TheState);
		mySelectElementForcountry.selectByIndex(108);
		Thread.sleep(2000);
		mySelectElementForState.selectByIndex(theSelectStateIndex);
		List<WebElement> AlltheStates = TheState.findElements(By.tagName("option"));
		String theCity = AlltheStates.get(theSelectStateIndex).getText();
		FirstName.sendKeys(FirstNames[RandomFirstNames]);;
		LastName.sendKeys(LastNames[RandomLastNames]);
		Email.sendKeys(TheEmail);
		Telephone.sendKeys(phoneNumber);
		TheFax.sendKeys(FaxNo);
		AddressOne.sendKeys(TheAddressOne);
		City.sendKeys(TheCity);
		ThePostalCode.sendKeys(postalCode);
		
	
	}
	@Test (priority = 2)
	public void LogInTest() throws InterruptedException {
		WebElement LoginName = driver.findElement(By.id("AccountFrm_loginname"));

		WebElement ThePassword = driver.findElement(By.id("AccountFrm_password"));
		WebElement TheConfirmPassword = driver.findElement(By.id("AccountFrm_confirm"));

		WebElement AgreeCheckBox = driver.findElement(By.id("AccountFrm_agree"));

		WebElement CountinueButton = driver.findElement(By.xpath("//button[@title='Continue']"));
		WebElement continuee=driver.findElement(By.className("btn"));
		LoginName.sendKeys(LOGINAME);
		ThePassword.sendKeys(Password);
		TheConfirmPassword.sendKeys(Password);
		AgreeCheckBox.click();
		CountinueButton.click();
		continuee.click();
		Thread.sleep(5000);
		String ActualSignUpMessage = driver.findElement(By.className("maintext")).getText();

		// test case ( بتقارن القيمة الحقيقة بالمتوقعة وبتشتغل زي ال if )
		Assert.assertEquals(ActualSignUpMessage, ExpectedTextForTheSignUp);

	}

}