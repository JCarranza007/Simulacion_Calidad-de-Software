package Test;

import static org.junit.Assert.assertTrue;
import java.time.Duration;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticaSimulacion {
	
    private WebDriverWait wait;
	private WebDriver driver;
	
	@Before
	public void Setup() {
		ChromeOptions co = new ChromeOptions();
		co.addArguments("remote-allow-origins=*");
		System.getProperty("webdriver.chrome.driver", "./srt/test/resources/Driver/chromedriver.exe");
		driver = new ChromeDriver(co);
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com/");
		
		
		 wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	
	
	@Test
    public void testLoginExitoso() throws InterruptedException {
       
        driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
       
        WebElement email = driver.findElement(By.xpath("//input[@data-qa='login-email']"));
        WebElement password = driver.findElement(By.xpath("//input[@data-qa='login-password']"));
        WebElement loginButton = driver.findElement(By.xpath("//button[@data-qa='login-button']"));

        email.sendKeys("juanjo07@gmail.com");
        password.sendKeys("123");
        loginButton.click();

        Thread.sleep(2000); 
       
        WebElement loggedUser = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]"));
        assertTrue("El usuario no inició sesión correctamente.", loggedUser.isDisplayed());

        System.out.println("Caso de prueba exitoso: El usuario ha iniciado sesión correctamente.");
    }
	
	
	
	@Test
	public void testCategoriaHombresCamisetas() throws InterruptedException {
	    driver.get("https://automationexercise.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/products']")));
	    driver.findElement(By.xpath("//a[@href='/products']")).click();
	  
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'All Products')]")));
	   
	    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300);");
	    Thread.sleep(1000);
	    
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='accordian']/div[2]/div[1]/h4/a")));
	    driver.findElement(By.xpath("//*[@id='accordian']/div[2]/div[1]/h4/a")).click();
	    
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='Men']/div/ul/li/a")));
	    driver.findElement(By.xpath("//*[@id='Men']/div/ul/li/a")).click();

	    Thread.sleep(2000); 
	}

	
	
	@Test
	public void testAgregarProductoAlCarrito() {
	   
	    driver.get("https://automationexercise.com/products");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'All Products')]")));
	 
	    ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 400);");
	 
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[contains(text(),'Add to cart')])[1]")));
	   
	    driver.findElement(By.xpath("(//a[contains(text(),'Add to cart')])[1]")).click();
	  
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Continue Shopping')]")));
	    
	    driver.findElement(By.xpath("//button[contains(text(),'Continue Shopping')]")).click();

	    System.out.println("Producto agregado correctamente al carrito.");
	}

	
	
	@Test
	public void testVerCarritoYVerificarProducto() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	   
	    driver.get("https://automationexercise.com/view_cart");
	   
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cart_info")));
	   
	    try {
	        Thread.sleep(2000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	   
	    boolean hayProductos = driver.findElements(By.cssSelector(".cart_description")).size() > 0;

	    if (hayProductos) {
	        System.out.println("El producto se muestra correctamente en el carrito.");
	    } else {
	        System.out.println("No se encontro ningun producto en el carrito.");
	    }    	    	    	   	  
	}

	
	
	@Test
	public void testBuscarProducto() {

	    
	    WebElement productsBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/products']")));
	    productsBtn.click();
	
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'All Products')]")));
	 
	    WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
	    searchBox.sendKeys("shirt");
	   
	    WebElement searchBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("submit_search")));
	    searchBtn.click();
	
	    WebElement resultsHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h2[contains(text(),'Searched Products')]")));

	    assertTrue(resultsHeader.isDisplayed());
	   
	    List<WebElement> products = driver.findElements(By.xpath("//div[@class='productinfo text-center']"));
	    assertTrue("No se encontraron productos en la búsqueda.", products.size() > 0);
	}

	
	@Test
	public void testContactUs() {
		
	    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    
	    WebElement contactUsBtn = wait.until(
	        ExpectedConditions.elementToBeClickable(By.xpath("//a[text()=' Contact us']"))
	    );
	    contactUsBtn.click();
    
	    WebElement nameField = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(By.name("name"))
	    );
	    nameField.sendKeys("Juan Carranza");

	    WebElement emailField = driver.findElement(By.name("email"));
	    emailField.sendKeys("juanjo07@gmail.com");

	    WebElement subjectField = driver.findElement(By.name("subject"));
	    subjectField.sendKeys("Prueba automatizada");

	    WebElement messageField = driver.findElement(By.name("message"));
	    messageField.sendKeys("Este es un mensaje de prueba enviado con Selenium automatizado.");

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,300);");  

	    WebElement submitBtn = driver.findElement(By.name("submit"));
	    submitBtn.click();

	    driver.switchTo().alert().accept();

	    WebElement successMsg = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//div[contains(text(),'Success! Your details have been submitted successfully.')]")
	        )
	    );

	    assertTrue(successMsg.isDisplayed());
	}


	
	
	
	@After 
	public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
	
	
	
	
	
	
	

}
