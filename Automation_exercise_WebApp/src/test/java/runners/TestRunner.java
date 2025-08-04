package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@CucumberOptions(
//		features = "/Demo_Blaze_WebApp/src/test/resources/FeatureFiles", // folder path of feature file
//		glue = "step_defination" , // without hooks - we have only step defination and no hooks classes
//		plugin = { "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" },
//		monochrome = true )
		

@CucumberOptions(
		features = "src/test/resources/FeatureFiles", // folder path of feature file
		glue = {"step_defination" , "hooks"} , // with step_defination and hooks
		plugin = { "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" },
		monochrome = true )

public class TestRunner extends AbstractTestNGCucumberTests{
// connection of AbstractTestNGCucumberTests to testRunner to execute the tests cases
	// all the methods 
	//maven is a build automation tool 
	// right click on this class-> run as option --> run as testNG test
}
