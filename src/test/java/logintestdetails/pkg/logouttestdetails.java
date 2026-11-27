package logintestdetails.pkg;

import org.testng.annotations.Test;

import logintestenvdetails.pkg.LoginEnvDetails;
import logintestpagedetails.Loginpagedetails;

public class logouttestdetails {
	public class Logouttdetails  extends LoginEnvDetails {
		

		 
	    @Test
	    public void logout() {

	        Loginpagedetails lp = new Loginpagedetails(driver);
            lp.setValues("student", "Password123");
	        lp.loginbtn();
	        lp.logoutbtn();
	    }

}

}
