package genericUiKeywords;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class GenericUiKeyWords {

    /**
     * Author
     * Rim Gammoudi
     */

    protected WebDriver driver;
    public GenericUiKeyWords(WebDriver driver)
    {
        this.driver=driver;
    }


    //Generic methods useful to use in page classes

    //Method useful to find element in the DOM UI
    public WebElement findWebElement(By locator) {
    return driver.findElement(locator);

    }

    //Method useful to find elements in the DOM UI
    public List<WebElement> findWebElements(By locator) {
        return driver.findElements(locator);

    }

    //Method useful to click In WebElement
    public void clickInElement(By locator) {

        findWebElement(locator).click();
    }

    //Method useful to clear Text in webElement

    public void clearText(By locator) {

        findWebElement(locator).clear();
    }


    //Method useful to extract text of an input
    public String extractTextContentOfInput(By locator) {

        return findWebElement(locator).getText();
    }


    //Method useful to send text in webElement

    public void fillInWebElement(By locator, String valueToFill) {

        if (extractTextContentOfInput(locator).isEmpty()) {
            findWebElement(locator).sendKeys(valueToFill);
        } else {
            clearText(locator);
            findWebElement(locator).sendKeys(valueToFill);
        }


    }


    //Method useful to type in WebElement and press keys
    public void typeInElementWithKeysAction(By locator,String keyName,String valueToType)
    {
        WebElement webElement=findWebElement(locator);
         Actions action=new Actions(driver);
         action.sendKeys(webElement,valueToType);
         action.sendKeys(keyName).perform();

    }


    //Method useful to send text in webElement

    public void fillInWebElementAndPressEnter(By locator, String valueToFill,String keyboardAction) {
       WebElement webElement;
        if (extractTextContentOfInput(locator).isEmpty()) {
            findWebElement(locator).sendKeys(valueToFill);
        } else {
            clearText(locator);
            webElement=findWebElement(locator);
            Actions action=new Actions(driver);
            action.sendKeys(webElement,keyboardAction);
        }


    }



    //Method useful to hover In webElement
   /* public void hoverInWebElement(String locator, String attributeName) {

        page.locator(locator).getAttribute(attributeName);

    }*/

    //Method useful to extract the list of webElements
    public List<WebElement> extractTheWebElements(By locator,String tagName) {
        List<WebElement> dropDown;
        return dropDown=driver.findElement(locator).findElements(By.tagName(tagName));
    }

    //Method useful to click  in the right value of dropdown depending on the option given by user
    public void clickTheValueOfDropDown(By locator, String valueToSearch,String tagName) {
        List<WebElement> listOfDropDown;
        listOfDropDown = extractTheWebElements(locator,tagName);
        if (!listOfDropDown.isEmpty()) {
            for (WebElement element : listOfDropDown) {
                if (element.getText().equalsIgnoreCase(valueToSearch)) {
                    element.click();
                }
            }
        }
    }

    //Method useful to extract the actual webUrl
    public String extractWebUrl() {
        return driver.getCurrentUrl();

    }

    //Method useful to reload the page
    public void reloadThePage()
    {

        driver.navigate().refresh();

    }

    //Method useful to scroll into element
  /*  public void scrollIntoWebElement(Locator locator)
    {

        locator.scrollIntoViewIfNeeded();

    }

    //Method useful to verify if the web element is visible in DOM
    public boolean verifyIfWebElementIsVisibleInDom(Locator locator)
    {

        return findWebElement(locator).isVisible();
    }
     */
    //Method useful to verify if the web element is checked
    public boolean verifyIfWebElementIsSelected(By locator)
    {

        return findWebElement(locator).isSelected();
    }

    //Method useful to verify if the web element is displayed
    public boolean verifyIfWebElementIsDisplayed(By locator)
    {

        return findWebElement(locator).isDisplayed();
    }

    //Method useful to verify if the web element is enabled
    public boolean verifyIfWebElementIsEnabled(By locator)
    {

        return findWebElement(locator).isEnabled();
    }




}






