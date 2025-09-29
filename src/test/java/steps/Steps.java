package steps;

import dto.Input;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.DriverManager;
import po.Homepage;

import java.util.Map;


public class Steps
{
    DriverManager driverManager;
    Homepage homepage = new Homepage();

    @DataTableType
    public Input decode(Map<String, String> row)
    {
        return Input.decode(row);
    }

    @Given("I have opened a browser")
    public void IHaveOpenedABrowser()
    {
        driverManager = new DriverManager();
        homepage = new Homepage();
    }

    @When("I navigate to the homepage")
    public void INavigateToTheHomepage()
    {
        homepage.go();
    }

    @And("I search for the following youtuber and extract their most recent videos:")
    public void iSearchForTheFollowingYoutuberAndExtractTheirMostRecentVideos(Input input)
    {
        homepage.search(input);
    }
    @And("I search for the following youtuber and extract their most recent videos and export to HTML:")
    public void iSearchForTheFollowingYoutuberAndExtractTheirMostRecentVideosAndExportToHTML(Input input)
    {
        homepage.searchToHTML(input);
    }

    @Then("I open the html page")
    public void iOpenTheHtmlPage()
    {
        homepage.openHTML();
    }
}










