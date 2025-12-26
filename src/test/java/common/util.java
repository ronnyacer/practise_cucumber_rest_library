package common;

import groovy.util.logging.Log;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.Test;

import java.io.*;
import java.util.Properties;

import static io.restassured.RestAssured.given;

public class util {
    RequestSpecification req;
    private static final PrintStream log;
    JsonPath js;

    static {
        try {
            log = new PrintStream(
                    new FileOutputStream("logging.txt", true)

            );
            System.out.println(">>> Logging initialized");

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public RequestSpecification getUrl() throws IOException {
        System.out.println(">>> Building request spec");

        return given()   // 👈 given() is HERE
                .baseUri(getProperties("url"))
                .contentType("application/json")
                .filter(RequestLoggingFilter.logRequestTo(log))
                .filter(ResponseLoggingFilter.logResponseTo(log));
    }

    public static String getProperties(String key) throws IOException {
        Properties prop = new Properties();
        String path = System.getProperty("user.dir") + "\\src\\test\\resources\\config.properties";
        FileInputStream fis = new FileInputStream(path);
        prop.load(fis);
        return prop.getProperty(key);
    }
    public String getJsonPath(Response resp, String key){
        js= new JsonPath(resp.asString());
        return js.getString(key);
    }
    public String getPropertiess(String key) throws IOException {
        Properties props =  new Properties();
        String path = System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties";
        FileInputStream fis = new FileInputStream(path);
        props.load(fis);
        return props.getProperty(key);
    }
}
