package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private Properties prop;

    public Properties initProperties() {

        prop = new Properties();

        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("❌ Could not load config.properties file!");
        }

        return prop;
    }

    public String getPropertyValue(String key) {
        return prop.getProperty(key);
    }
}

