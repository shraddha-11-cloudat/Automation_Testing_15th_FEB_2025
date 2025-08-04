package config;

import java.io.InputStream;

import com.fasterxml.jackson.databind.DatabindException;
// this library is used to convert the json file to java file
import com.fasterxml.jackson.databind.ObjectMapper;

// json file reader
public class ConfigReader {
	
	public static RootConfig rootConfig;
	
	static {
		
		try {
			ObjectMapper mapper = new ObjectMapper();
			InputStream inputstream = ConfigReader.class.getClassLoader().getResourceAsStream("enviornment.json");
			//mapping json file to RootConfig class
			rootConfig = mapper.readValue(inputstream, RootConfig.class);
		}
		catch(Exception e)
		{
			System.err.println("Failed to load the enviornment config");
			e.printStackTrace();
		}
	}
	public static EnviornmentConfig getactiveEnviornment()
	{
		String  runtimeEnv =  System.getProperty("env");
		String selectedEnv =  (runtimeEnv);
		
		//Ternary operator
		//condition ? data if true : data if false ;
		
		selectedEnv = (runtimeEnv != null) ? runtimeEnv : rootConfig.getActiveEnviornment();
//		if(runtimeEnv != null)
//		{
//			selectedEnv = runtimeEnv;
//			System.out.println("Selected Env for Runtime");
//		}
//		else
//		{
//			selectedEnv = rootConfig.getActiveEnviornment();
//			System.out.println("Selected Env for Default");
//		}
		
		System.out.println("Selected Env is " + selectedEnv);
		return rootConfig.getEnviornments().get(selectedEnv);
	}
}
