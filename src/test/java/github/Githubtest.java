package github;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Githubtest {
	@Test
	public void Githubpractice() {
		Reporter.log("hi github",true);
		String BROWSER = System.getProperty("browser");
		System.out.println(BROWSER);
	}

}
