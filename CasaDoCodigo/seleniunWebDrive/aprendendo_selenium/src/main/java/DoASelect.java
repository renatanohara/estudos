import java.util.List;

import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class DoASelect {
	
	static WebDriver driver; 
	
	@BeforeClass
	public static void preCondicao() {
		System.setProperty("webdriver.chrome.driver", "/home/nohara/Dropbox/Murah/chromedriver/137/chromedriver-linux64/chromedriver");
		driver = new ChromeDriver();
		
		driver.get("file:///home/nohara/git/hub/cursos/CasaDoCodigo/seleniunWebDrive/aprendendo_selenium/src/main/java/comboDia.html");
		driver.manage().window().maximize(); // maximiza a janela
	}
	
	@Test
	public void selecionarSelect() throws InterruptedException {
		WebElement comboDia = driver.findElement(By.id("day"));
		
		Select select = new Select(comboDia);
		
		// Select by Index - Lembrar que é zero based
		select.selectByIndex(4);
		Thread.sleep(2000);
		
		select.selectByValue("5");
		Thread.sleep(2000);
		
		select.selectByVisibleText("Dia");
	}
	
	public void selecionarCheckbox() throws InterruptedException {
		
		WebElement opcao1 = driver.findElement(By.name("check01"));
		//Verifica se a checkbox já está selecionada:
		boolean selecionado = opcao1.isSelected();
		System.out.println(selecionado);
		Thread.sleep(2000); 
		
		List<WebElement> checks = driver.findElements(By.name("veiculos"));
		for(WebElement check: checks) {
			if(check.getAttribute("value").equalsIgnoreCase("Carro")) {				
				System.out.println("Elemento é Carro");
				check.click();
			} else {
				System.out.println("Elemento é Moto");
			}
		}
	}
	
	public void selecionarRadio() throws InterruptedException {
		
		WebElement opcao1 = driver.findElement(By.id("masc"));
		//Verifica se a checkbox já está selecionada:
		opcao1.click();
		
		Thread.sleep(2000); 
		

	}


	
}



