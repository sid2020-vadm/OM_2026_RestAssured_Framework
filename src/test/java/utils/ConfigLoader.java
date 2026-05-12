package utils;

import java.io.IOException;
import java.util.Properties;

public class  ConfigLoader {
    private Properties properties;
    private static ConfigLoader configLoader;

    private ConfigLoader() throws IOException {
        properties = PropertyUtils.propertyLoader("src/test/resources/config.properties");
    }

    public static ConfigLoader getInstance() throws IOException {
        if(configLoader == null){
            configLoader = new ConfigLoader();
        }
        return configLoader;
    }

    public  String getClientId(){
        String prop = properties.getProperty("client_id");
        if(prop!= null) return prop;
        else throw new RuntimeException("property client_id is not specified.");
    }

    public  String getClientSecret(){
        String prop = properties.getProperty("client_secret");
        if(prop!= null) return prop;
        else throw new RuntimeException("property client_secret is not specified.");
    }
    public  String getRefreshToken(){
        String prop = properties.getProperty("refresh_token");
        if(prop!= null) return prop;
        else throw new RuntimeException("property refresh_token is not specified.");
    }
    public  String getGrantType(){
        String prop = properties.getProperty("grant_type");
        if(prop!= null) return prop;
        else throw new RuntimeException("property grant_type is not specified.");
    }

    public  String getUserId(){
        String prop = properties.getProperty("user_id");
        if(prop!= null) return prop;
        else throw new RuntimeException("property user_id is not specified.");
    }
}
