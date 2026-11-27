package logintestdetails.pkg;


import org.testng.annotations.Test;

import logintestenvdetails.pkg.LoginEnvDetails;
import logintestpagedetails.Loginpagedetails;

public class LoginTestDetails  extends LoginEnvDetails {
	

	 
	    @Test
	    public void login() {

	        Loginpagedetails lp = new Loginpagedetails(driver);

	        lp.setValues("student", "Password123");
	        lp.loginbtn();
	    }

}
