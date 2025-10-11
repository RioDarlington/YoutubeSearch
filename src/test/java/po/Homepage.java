package po;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import utils.DriverManager;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import static java.lang.Math.subtractExact;
import static utils.Print.print;
import static utils.StringUtils.getCurrentDirectory;
import static utils.Time.sleep;



public class Homepage extends DriverManager
{
    private final String HTML_URL = getCurrentDirectory()+"\\Links.html";
    private final String URL = "https://www.youtube.com/";
    private final By COOKIES = By.cssSelector("[aria-label='Reject the use of cookies and other data for the purposes described']");
    private final By SEARCHBOX = By.cssSelector("[placeholder='Search']");
    private final By FILTERS = By.cssSelector("[aria-label='Search filters']");
    private final By CHANNELS_BUTTON = By.cssSelector("[title='Search for Channel']");
    private final By CHANNELS = By.id("content-section");
    private final By VIDEOS = By.cssSelector("[tab-title='Videos']");
    private final By VIDEO_SELECTOR = By.id("video-title-link");


    public void go()
    {
        webDriver.get(URL);
    }

    public void openHTML()
    {
        webDriver.get(HTML_URL);
    }

    public void search(dto.Input input) {
        webDriver.findElement(COOKIES).click();
        sleep(2);
        webDriver.findElement(SEARCHBOX).click();
        webDriver.findElement(SEARCHBOX).sendKeys(input.getYoutuber());
        webDriver.findElement(SEARCHBOX).sendKeys(Keys.ENTER);
        webDriver.findElement(FILTERS).click();
        sleep(1);
        webDriver.findElement(CHANNELS_BUTTON).click();
        sleep(1);
        webDriver.findElement(CHANNELS).click();
        sleep(2);
        webDriver.findElement(VIDEOS).click();

        List<WebElement> webElementsVideos = webDriver.findElements(VIDEO_SELECTOR);
        int amount = Integer.parseInt(input.getAmount());
        try
        {
            FileWriter file = new FileWriter("Links.txt");
            int total = 0;
            for (WebElement linkList: webElementsVideos)
            {
                String title = linkList.getAttribute("title");
                String link = linkList.getAttribute("href");
                file.write(title);
                if (title.length() < 60)
                {
                    int l = subtractExact(60, title.length());
                    for (int count = 0; count != l; count++)
                    {
                        file.write("-");
                    }
                }
                file.write("----------> ");
                file.write(link);
                file.write(System.lineSeparator());
                file.flush();
                sleep(1);
                if (total++ == amount)
                {
                    break;
                }
            }
            file.close();
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }

    public void searchToHTML(dto.Input input)
    {
        String content ="<!DOCTYPE html> <html lang=\"en\"> <head> <meta charset=\"UTF-8\"> <meta name=\"Generator\" content=\"EditPlus®\"> <meta name=\"Author\" content=\"\"> <meta name=\"Keywords\" content=\"\"> <meta name=\"Description\" content=\"\"> <title>Document</title> </head> <body> <table>";


        webDriver.findElement(COOKIES).click();
        sleep(2);
        webDriver.findElement(SEARCHBOX).click();
        webDriver.findElement(SEARCHBOX).sendKeys(input.getYoutuber());
        webDriver.findElement(SEARCHBOX).sendKeys(Keys.ENTER);
        webDriver.findElement(FILTERS).click();
        sleep(1);
        webDriver.findElement(CHANNELS_BUTTON).click();
        sleep(1);
        webDriver.findElement(CHANNELS).click();
        sleep(2);
        webDriver.findElement(VIDEOS).click();

        List<WebElement> webElementsVideos = webDriver.findElements(VIDEO_SELECTOR);
        int amount = Integer.parseInt(input.getAmount());
        try
        {
            FileWriter file = new FileWriter("Links.html");
            file.write(content);
            int total = 0;
            for (WebElement linkList: webElementsVideos)
            {
                String title = linkList.getAttribute("title");
                String link = linkList.getAttribute("href");
                file.write("<tr> <td><a target = '_blank' href ='"+link+"'>"+title+"</a></td> </tr>");

                file.flush();
                sleep(1);
                if (total++ == amount)
                {
                    break;
                }
            }
            file.write("</table> </body> </html>");
            file.close();
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }
}
















//List<WebElement> webElementsVideos = webDriver.findElements(VIDEO_SELECTOR);
//int amount = Integer.parseInt(input.getAmount());
//        try
//                {
//FileWriter file = new FileWriter("Links.txt");
//            for (int i = 1; i < amount + 1; i++)
//        {
//String title = webElementsVideos.get(i).getAttribute("title");
//String link = webElementsVideos.get(i).getAttribute("href");
//                file.write(title);
//                if (title.length() < 60)
//        {
//int l = subtractExact(60, title.length());
//                    for (int count = 0; count != l; count++)
//        {
//        file.write("-");
//                    }
//                            }
//                            file.write("----------> ");
//                file.write(link);
//                file.write(System.lineSeparator());
//        file.flush();
//sleep(1);
//                file.close();
//            }
//                    }
//                    catch (IOException e)
//        {
//        throw new RuntimeException(e);
//        }