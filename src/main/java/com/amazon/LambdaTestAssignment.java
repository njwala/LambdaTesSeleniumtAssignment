package com.amazon;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LambdaTestAssignment {

	public static void main(String[] args) {
		ChromeOptions chromeOptions=new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		WebDriver driver= new ChromeDriver(chromeOptions);
		driver.get("https://www.amazon.com");
		
	
		By searchBoxLocator= By.id("twotabsearchtextbox");
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement dismiss=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-action-type='DISMISS']")));
		dismiss.click();
		WebElement searchTextBox=wait.until(ExpectedConditions.visibilityOfElementLocated(searchBoxLocator));
		searchTextBox.sendKeys("iPhone");
		
		By searchButtonLocator=By.id("nav-search-submit-button");
		WebElement searchButton=wait.until(ExpectedConditions.visibilityOfElementLocated(searchButtonLocator));
		searchButton.click();
		
		/**
		 * data-cy or just cy- is cypress- added for testing purpose
		 */
		
		//find all products
		By listContainerLocator=By.xpath("//div[@data-cy='asin-faceout-container']");
		List<WebElement> listContainer=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(listContainerLocator));
		System.out.println("total products:" + listContainer.size());
		
		List<ProductInformation> productPojoLists= new ArrayList<>();
		
		for(WebElement product:listContainer) {
			By productLocator=By.tagName("h2");
			WebElement productNameElement=product.findElement(productLocator);
			//System.out.println(productName.getText());
			String productName=productNameElement.getText();
			
			By productLinkLocator=By.xpath(".//a[contains(@class,'a-link-normal')]");
			WebElement productLink =product.findElement(productLinkLocator);
			//String productLink =product.findElement(productLinkLocator).getAttribute("href");
			
			By productPriceLocator=By.xpath(".//span[@class='a-price-whole']");
			List<WebElement> productPrice=product.findElements(productPriceLocator);
			String price=null;
			if(!productPrice.isEmpty())
			 price=productPrice.get(0).getText();
		
			
			By addtoCartButtonLocator=By.xpath(".//button[contains(text(),'Add to cart')]");
			List<WebElement> addToCartButtonList=product.findElements(addtoCartButtonLocator);
			WebElement addToCartButton=null;
			if(addToCartButtonList.size()>0)
				//addToCart.get(0).click();
				addToCartButton=addToCartButtonList.get(0);
				
			
			
			ProductInformation productInformation=new ProductInformation(productName, price, productLink, addToCartButton);
			productPojoLists.add(productInformation);
		}
		
		
		//listContainer.forEach(i -> System.out.println( i.getText())); // stream-terminal expression
		// the text for each product is printed, but there's no structure of the information, hence, pojo classess will be used
		// pojo class for- product name, product link, price, button,
		
		//step-4 when we do clicnk on a link, it willopen the product n new tab 
		//switch to different tab
		String parentWindow=driver.getWindowHandle();
		System.out.println("parent handle:" +parentWindow);
		
		
		//productPojoLists.get(1).getProductLink().click();
		WebElement url=productPojoLists.get(0).getProductLink();
		((JavascriptExecutor) driver).executeScript("window.open(arguments[0], '_blank');", url);
		productPojoLists.get(0).getProductLink().click();
		
	
		Set<String> childWindows=driver.getWindowHandles();
		System.out.println("all windows: " +childWindows);
		String childWindow=null;
		for(String handle: childWindows) {
			if(!handle.equalsIgnoreCase(parentWindow)) {
				childWindow=handle;
			}
		}
		driver.switchTo().window(childWindow);
		System.out.println("child windows: " +childWindow);		
		
		
		
		//apparently, the item description page opens up in the same window[ amazon's default behavoir] hence need to switch the tab explicitly
		By addtoCartButtonLocator=By.xpath("//input[@id='add-to-cart-button']");
		WebElement addToCardButton=wait.until(ExpectedConditions.visibilityOfElementLocated(addtoCartButtonLocator));
		addToCardButton.click();
		
	}

 }
