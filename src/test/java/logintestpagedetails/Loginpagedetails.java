package logintestpagedetails;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpagedetails {
WebDriver driver;
	
	
	@FindBy(name="username")
	WebElement username;
	@FindBy(name="password")
	WebElement password;
	@FindBy(id="submit")
	WebElement login;
	@FindBy(xpath="//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")
	WebElement logout;
	 public  Loginpagedetails(WebDriver driver) {
		 this.driver=driver;
		PageFactory.initElements(driver,this);
		

}
	 public void setValues(String UN,String PSWD) {
			username.sendKeys(UN);
			password.sendKeys(PSWD);
		}
		public void loginbtn() {
			login.click();
			
			
}
		public void logoutbtn() {
			logout.click();
		}
}
