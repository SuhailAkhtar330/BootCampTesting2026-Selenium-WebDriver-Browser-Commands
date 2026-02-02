package com.SeleniumWebDriverCommands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MultipleBrowserDemo {
	
	String ChromeBaseUrl = "https://www.selenium.dev/downloads/";
	String FirefoxBaseUrl = "https://www.hollandandbarrett.com/";
	String EdgeBaseUrl = "https://testng.org/";
	
   
   WebDriver driver;
   
   @Test (priority = 2)
   public void ChromeBrowserTest() {
	   driver = new ChromeDriver();
	   driver.get(ChromeBaseUrl);
	   driver.manage().window().maximize();
	   
	   String expectedTitle = "Downloads | Selenium";
	   //fetch data from title
	   String actualTitle = driver.getTitle();
	   String url = driver.getCurrentUrl();
	   
	   int urlLength = url.length();
	   
	   System.out.println("Current URL: "+ url);
	   System.out.println("URL length: "+ urlLength);
	   
	   //verify the results
	   if(actualTitle.equals(expectedTitle)) {
		   System.out.println("Title matched: Test Script Passed: Did a wonderful Job.....!");
	   } else {
		   System.out.println("Title mismatched...!");
	   }
	   
	   String actualUrl = ChromeBaseUrl;
	   String expectedUrl = driver.getCurrentUrl();
	   
	   if(actualUrl.equals(expectedUrl)) {
		   System.out.println("URL matched: Test Script Passed: Did a wonderful Job.....!");
	   } else {
		   System.out.println("URL mismatched...!");
	   }
	   
	   System.out.println("-----------Chrome Browser Done------------");
	   System.out.println("===========================================");
	   
	   driver.quit();
   }
   
   @Test (priority = 1)
   public void FirefoxBrowserTest() {
	   driver = new FirefoxDriver();
	   driver.get(FirefoxBaseUrl);
	   
	   String expectedTitle = "Holland & Barrett - The UK's Leading Health & Wellness Store";
	   //fetch data from title
	   String actualTitle = driver.getTitle();
	   String url = driver.getCurrentUrl();
	   
	   int urlLength = url.length();
	   
	   System.out.println("Current URL: "+ url);
	   System.out.println("URL length: "+ urlLength);
	   
	   //verify the results
	   if(actualTitle.equals(expectedTitle)) {
		   System.out.println("Title matched: Test Script Passed: Did a wonderful Job.....!");
	   } else {
		   System.out.println("Title mismatched...!");
	   }
	   
	   String actualUrl = FirefoxBaseUrl;
	   String expectedUrl = driver.getCurrentUrl();
	   
	   if(actualUrl.equals(expectedUrl)) {
		   System.out.println("URL matched: Test Script Passed: Did a wonderful Job.....!");
	   } else {
		   System.out.println("URL mismatched...!");
	   }
	   
	   System.out.println("-----------Firefox Browser Done------------");
	   System.out.println("===========================================");
	   
	   driver.quit();
   }
   
   @Test (priority = 0)
   public void EdgeBrowserTest() {
	   driver = new EdgeDriver();
	   driver.get(EdgeBaseUrl);
	   
	   String expectedTitle = "TestNG Documentation";
	   
	   String actualTitle = driver.getTitle();
	   
	   String url = driver.getCurrentUrl();
	   
	   int urlLength = url.length();
	   
	   System.out.println("Current URL: "+ url);
	   System.out.println("URL length: "+ urlLength);
	   
	   //verify the results
	   if(actualTitle.equals(expectedTitle)) {
		   System.out.println("Title matched: Test Script Passed: Did a wonderful Job.....!");
	   } else {
		   System.out.println("Title mismatched...!");
	   }
	   
	   String actualUrl = EdgeBaseUrl;
	   String expectedUrl = driver.getCurrentUrl();
	   
	   if(actualUrl.equals(expectedUrl)) {
		   System.out.println("URL matched: Test Script Passed: Did a wonderful Job.....!");
	   } else {
		   System.out.println("URL mismatched...!");
	   }
	   
	   System.out.println("-----------Edge Browser Done------------");
	   System.out.println("===========================================");
	   
	   driver.quit();
	   
   }
}
