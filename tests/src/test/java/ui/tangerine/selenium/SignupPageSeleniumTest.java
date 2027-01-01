package ui.tangerine.selenium;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.testng.annotations.Test;
import core.GuiTestCase;
import core.TestGroups;
import webpages.selenium.SeleniumBasePage;
import webpages.selenium.tangerine.SigninPage;
import webpages.selenium.tangerine.SignupPage;

import static org.assertj.core.api.Assertions.assertThat;

public class SignupPageSeleniumTest extends GuiTestCase {
    protected final static Logger logger = LogManager.getLogger(SignupPageSeleniumTest.class.getName());
    SigninPage signinPage;
    SignupPage signupPage;

    // Verifies the Tangerine sign-up page title.
    @Test(groups = {TestGroups.SELENIUM})
    public void shouldDisplayTangerineSignupPageTitle() {
        test.setDescription("Verify title on Tangerine Register Page");
        logger.info("ui.web.tangerine.signup.verify_title.start");
        signinPage = (SigninPage) SeleniumBasePage.gotoHomePage("Tangerine").gotoSigninPage();
        signupPage = signinPage.gotoSignupPage();
        logger.info("ui.web.tangerine.signup.verify_title.state | title=" + driver.getTitle());
        assertThat(driver.getTitle()).as("Title verification failed").contains("Tangerine");
    }
}
