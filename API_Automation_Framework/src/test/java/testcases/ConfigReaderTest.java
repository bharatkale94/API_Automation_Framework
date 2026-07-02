package testcases;


import config.ConfigReader;
import org.testng.annotations.Test;

public class ConfigReaderTest {

@Test
    public void readConfigPropertiesClass(){

    System.out.println(ConfigReader.getProperty("baseURL"));


}


    }

