package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utilities.ConfigReader;
import utilities.DriverFactory;

public class Hooks 
{

    @Before
    public void setup() 
    {

        DriverFactory.initDriver();

        DriverFactory.getDriver()
                .get(ConfigReader.getProperty("url"));
    }

    @After
    public void tearDown() 
    {

        DriverFactory.quitDriver();
    }
}