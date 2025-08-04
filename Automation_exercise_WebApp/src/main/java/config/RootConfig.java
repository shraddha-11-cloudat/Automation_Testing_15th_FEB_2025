package config;

import java.util.Map;

public class RootConfig {
	
	private String activeEnviornment;
	
	private Map< String, EnviornmentConfig> enviornments;
	
	public String getActiveEnviornment()
	{
		return activeEnviornment;
	}
	
	public Map< String, EnviornmentConfig> getEnviornments()
	{
		return enviornments;
	}
}
