package Pages;

import org.openqa.selenium.By;

import Base.BaseClass;

public class HomePage extends BaseClass {
public MyLeadsPage clickLeadsLink(){
    driver.findElement(By.linkText("Leads")).click();
    captureStepScreenshot("leads-opened");
    return new MyLeadsPage();
}
}
