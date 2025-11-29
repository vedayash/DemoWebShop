package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Listeners;

import generic.BaseClass;
import pom.CellPhonesPage;
import pom.ElectronicsPage;
import pom.HomePage;

@Listeners(generic.ListenerImplementation.class)
public class WishListModule extends BaseClass {
	public void wishList() throws InterruptedException {
		HomePage h=new HomePage(driver);
		h.setElectronics();
		//driver.findElement(By.xpath("//ul[@class='list']//a[contains(text(),'Electronics')]")).click();
		
		ElectronicsPage e=new ElectronicsPage(driver);
		e.setCellPhone();
		//driver.findElement(By.xpath("//img[contains(@title,'category Cell phones')]")).click();
		
		CellPhonesPage cp=new CellPhonesPage(driver);
		cp.setPhoneCover();
		//driver.findElement(By.xpath("//a[text()='Phone Cover']/../..//input[@value='Add to wishlist']")).click();
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,-100)");Thread.sleep(2000);
		
		cp.setAddToWishList();
		//driver.findElement(By.xpath("//input[@id='add-to-wishlist-button-80']")).click();
		
	}

}
