package StepDefinitions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
//import common.ExtentManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.messages.types.StepDefinition;
import io.qameta.allure.Allure;

import java.io.IOException;


public class Hooks {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Before
    public void beforeScenario(Scenario scenario) {
//        System.out.println("STARTING: " + scenario.getName());
//        extent = ExtentManager.getExtent();
//        ExtentTest extentTest =
//                extent.createTest(scenario.getName());
//        test.set(extentTest);
    }

    @Before("@tag2")
    public void beforeScenario() throws IOException {


        stepDefinition m = new stepDefinition();
        if (stepDefinition.bookId == null) {
            m.iWantToBuildTheRequestWith("Sonny", "isbn");
            m.userCallsWith("addBookAPi", "POST");
            System.out.println("Hook Intialized");
            m.verifyBookNameCreatedMatchesUsing("Sonny", "GetBookAPI");
        }


    }

}
