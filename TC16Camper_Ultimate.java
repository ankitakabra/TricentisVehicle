package com.TricentisVehicleProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC16Camper_Ultimate {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.get("https://sampleapp.tricentis.com/101/index.php");
		
		//ClickAutomobile
		driver.findElement(By.partialLinkText("Camp")).click();
		
		//Enter Vehicle Data
		Select make = new Select(driver.findElement(By.id("make")));
		make.selectByVisibleText("Audi");
		driver.findElement(By.id("engineperformance")).sendKeys("1000");
		driver.findElement(By.id("dateofmanufacture")).sendKeys("08/15/2025");
		new Select(driver.findElement(By.id("numberofseats"))).selectByVisibleText("2");
		driver.findElement(By.xpath("//*[@id=\"insurance-form\"]/div/section[1]/div[5]/p/label[1]")).click();		
		new Select(driver.findElement(By.id("fuel"))).selectByVisibleText("Petrol");
		driver.findElement(By.id("payload")).sendKeys("1000");
		driver.findElement(By.id("totalweight")).sendKeys("1000");
		driver.findElement(By.id("listprice")).sendKeys("1000");
		driver.findElement(By.id("licenseplatenumber")).sendKeys("RJ063318");
		driver.findElement(By.id("annualmileage")).sendKeys("100");
		driver.findElement(By.id("nextenterinsurantdata")).click();
		
		//Enter Insurant Data
		driver.findElement(By.id("firstname")).sendKeys("Ankita");
		driver.findElement(By.id("lastname")).sendKeys("Kabra");
		driver.findElement(By.id("birthdate")).sendKeys("03/17/1990");		
		driver.findElement(By.xpath("//*[@id=\"insurance-form\"]/div/section[2]/div[4]/p/label[2]")).click();
		driver.findElement(By.id("streetaddress")).sendKeys("1-A-7");
		new Select(driver.findElement(By.id("country"))).selectByVisibleText("India");
		driver.findElement(By.id("zipcode")).sendKeys("311001");
		driver.findElement(By.id("city")).sendKeys("Bhilwara");
		new Select(driver.findElement(By.id("occupation"))).selectByVisibleText("Selfemployed");
		driver.findElement(By.xpath("//*[@id=\"insurance-form\"]/div/section[2]/div[10]/p/label[1]")).click();
		driver.findElement(By.id("nextenterproductdata")).click();

		//Enter Product Data
		driver.findElement(By.id("startdate")).sendKeys("10/15/2025");
		new Select(driver.findElement(By.id("insurancesum"))).selectByVisibleText("3.000.000,00");
		new Select(driver.findElement(By.id("damageinsurance"))).selectByVisibleText("No Coverage");
		driver.findElement(By.xpath("//*[@id=\"insurance-form\"]/div/section[3]/div[4]/p/label[1]")).click();
		driver.findElement(By.id("nextselectpriceoption")).click();

		//Compare Plan
		
		List<WebElement> silver_plan = driver.findElements(By.xpath("//*[@id=\"priceTable\"]/tbody/tr/td[5]"));
		String expectedPrice = "2,903.00";
		String actualPrice = silver_plan.get(0).getText();
		String expectedClaim = "Submit";
		String actualClaim = silver_plan.get(1).getText();
		String expectedDiscount = "10";
		String actualDiscount = silver_plan.get(2).getText();
		String expectedCover = "Unlimited";
		String actualcover = silver_plan.get(3).getText();
		if(expectedPrice.equals(actualPrice) && expectedClaim.equals(actualClaim) && expectedDiscount.equals(actualDiscount) && expectedCover.equals(actualcover) ) {
			System.out.println("TestCase Passed");
			driver.findElement(By.xpath("//*[@id=\"priceTable\"]/tfoot/tr/th[2]/label[4]")).click();
		}
		else {
			System.out.println("TestCase Failed");
			driver.close();
		}
		//Send Quote
		driver.findElement(By.id("nextsendquote")).click();
		driver.findElement(By.id("email")).sendKeys("ankitakabra18@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("9024595961");
		driver.findElement(By.id("username")).sendKeys("ankita");
		driver.findElement(By.id("password")).sendKeys("qwER1234!");
		driver.findElement(By.id("confirmpassword")).sendKeys("qwER1234!");
		driver.findElement(By.id("Comments")).sendKeys("Nothing");
		driver.findElement(By.id("sendemail")).click();
		System.out.println(driver.findElement(By.xpath("/html/body/div[4]/h2")).getText());
		driver.findElement(By.className("confirm")).click();
		driver.close();
	}
}
