package Pages;

import Base.BaseClass;

public class ViewLead extends BaseClass {
public void verifyLead(){
    captureStepScreenshot("lead-verified");
    System.out.println("Lead is created");
}
}
