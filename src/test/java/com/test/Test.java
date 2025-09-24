package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com");
		
		System.out.println(driver.getClass());
		
		/* --------------------*-----------------------------
		This code is for verifying actual and expected url;
		 
		String expectedUrl = "https://www.google.com/";
		String actualUrl = driver.getCurrentUrl();
		
		System.out.println("actual Url: " + actualUrl);
		
		if(expectedUrl.equals(actualUrl)) {
			System.out.println("The page has been verified");
		} else {
			System.out.println("The page is not verified! ");
		}
		
		System.out.println(driver.getPageSource());*/
		
		/* --------------*-------------------------------------
		
		String expectedTitle = "Google!";
		String actualTitle = driver.getTitle();
		
		if(expectedTitle.equals(actualTitle)) {
			System.out.println("The title has been verified" );
		} else {
			System.out.println("The Title is not verified");
		} 
		----------------------*------------------------
		*/ 
		
		driver.findElement(By.xpath("//body/div[1]/div[2]/div[1]/img[1]")); 
		
		Thread.sleep(5000L);
		
		driver.close();
	}

}
