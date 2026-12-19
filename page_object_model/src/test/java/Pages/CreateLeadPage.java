package Pages;

import org.openqa.selenium.By;

import Base.BaseClass;

public class CreateLeadPage extends BaseClass{
public CreateLeadPage enterCompanyname(){
driver.findElement(By.id("createLeadForm_companyName")).sendKeys("Kumaran Systems");
captureStepScreenshot("company-entered");
return this;
}
public CreateLeadPage enterFirstname(){
driver.findElement(By.id("createLeadForm_firstName")).sendKeys("Abhinaya");
captureStepScreenshot("first-name-entered");
return this;
}

public CreateLeadPage enterLastname(){
driver.findElement(By.id("createLeadForm_lastName")).sendKeys("V");
captureStepScreenshot("last-name-entered");
return this;
		
}
public ViewLead clickCreateLeadButton(){
driver.findElement(By.name("submitButton")).click();
captureStepScreenshot("lead-created");
return new ViewLead();
}
}
