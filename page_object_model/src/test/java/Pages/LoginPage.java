package Pages;

import org.openqa.selenium.By;

import Base.BaseClass;

public class LoginPage extends BaseClass{
public LoginPage enterUsername(){
driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
captureStepScreenshot("username-entered");
return this;
		
}
public LoginPage enterPassword(){
driver.findElement(By.id("password")).sendKeys("crmsfa");
captureStepScreenshot("password-entered");
return this;
		
}
public WelcomePage clickLoginButton(){
driver.findElement(By.className("decorativeSubmit")).click();
captureStepScreenshot("login-submitted");
WelcomePage wp = new WelcomePage();
return wp;
}
}
