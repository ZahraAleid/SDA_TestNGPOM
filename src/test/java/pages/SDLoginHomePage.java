package pages;

import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class SDLoginHomePage {

    public SDLoginHomePage(){
        PageFactory.initElements(Driver.getDriver(),this);
    }
}
