package JENKINSIND.JENKINSIND;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

public class TestRunner extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(TestRunner.class);
    @Test
    public void Form() {
    	  logger.info("Starting form test");
       
          logger.warn("This is just a warning example");
          logger.error("Simulated error for logging");
        Automation_Demo_Site ads = new Automation_Demo_Site(driver);
        logger.debug("Filling in test data...");
        ads.fillForm("karmjeet", "Mor", "gurugram", "test@gmail.com", "9729951696","123456789","123456789");
        ads.submitForm(); // Don't forget this
    }
}
