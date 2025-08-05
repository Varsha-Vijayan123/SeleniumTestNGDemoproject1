package demopackage1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class LoginPage1 extends Base {
	@Test
	public void loginBothCorrect() {
		WebElement user1=driver.findElement(By.xpath("//input[@id='user-name']"));
		String user="problem_user";
		user1.sendKeys("problem_user");
		WebElement pass1=driver.findElement(By.xpath("//input[@id='password']"));
		String pass="secret_sauce";
		pass1.click();
		WebElement login=driver.findElement(By.xpath("//input[@id='login-button']"));
		login.click();
	}
	@Test
	public void loginBothIncorrect() {
		WebElement user2=driver.findElement(By.xpath("//input[@id='user-name']"));
		String user="chinnu";
		user2.sendKeys("chinnu");
		WebElement pass2=driver.findElement(By.xpath("//input[@id='password']"));
		String pass="chinnu";
		pass2.click();
		WebElement login=driver.findElement(By.xpath("//input[@id='login-button']"));
		login.click();
	}
	@Test
	public void loginUserCorrect() {
		WebElement user3=driver.findElement(By.xpath("//input[@id='user-name']"));
		String user="problem_user";
		user3.sendKeys("problem_user");
		WebElement pass3=driver.findElement(By.xpath("//input[@id='password']"));
		String pass="chinnu";
		pass3.click();
		WebElement login=driver.findElement(By.xpath("//input[@id='login-button']"));
		login.click();

	}
	@Test
	public void loginPasscorrect() {
		WebElement user4=driver.findElement(By.xpath("//input[@id='user-name']"));
		String user="chinnu";
		user4.sendKeys("chinnu");
		WebElement pass4=driver.findElement(By.xpath("//input[@id='password']"));
		String pass="secret_sauce";
		pass4.click();
		WebElement login=driver.findElement(By.xpath("//input[@id='login-button']"));
		login.click();
	}
	public void loginwithNocredentials() {
		WebElement login=driver.findElement(By.xpath("//input[@id='login-button']"));
		login.click();
		
	}
}
