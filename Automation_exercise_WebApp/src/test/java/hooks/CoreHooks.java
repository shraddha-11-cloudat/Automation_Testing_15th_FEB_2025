package hooks;

import core.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utility.ScreenshotUtility;

public class CoreHooks extends DriverFactory{
	
	@Before
	public void launchBrowser()
	{
		super.setup();
	}
	
	@After
	public void endBrowser(Scenario scenario)
	{
		if(scenario.isFailed())
		{
			ScreenshotUtility.captureScreenhsot(driver, scenario.getName());
		}
		super.tearDown();
	}
}
