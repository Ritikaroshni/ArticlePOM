package testscripts;

import org.testng.annotations.*;
import base.TestBase;
import pages.LogPage;
import pages.NewPage;
import pages.ArticleDetailsPage;

public class ConduitTest extends TestBase {

    LogPage loginPage;
    NewPage newArticlePage;
    ArticleDetailsPage articleDetailsPage;

    @BeforeMethod
    public void setup() {

        launchBrowser();
        openUrl("https://conduit-realworld-example-app.fly.dev/#/login");

        loginPage = new LogPage(driver);
        newArticlePage = new NewPage(driver);
        articleDetailsPage = new ArticleDetailsPage(driver);
    }

    @Test(description = "Create and update Delete Article Flow")
    public void conduitFlowTest() {

    	loginPage.login("ritika45@gmail.com","r@123");

    	newArticlePage.createArticle(
    	        "My name is Ritika Roshni",
    	        "Currently working in TCS",
    	        "This article created"
    	);

    	// UPDATE ARTICLE
    	articleDetailsPage.updateArticle("This article updated by Ritika");
    	articleDetailsPage.updateArticle("Updated text");

    	articleDetailsPage.deleteArticle();
    }

    @AfterMethod
    public void tearDown() {
        quitBrowser();
    }
}