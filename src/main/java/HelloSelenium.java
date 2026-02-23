import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.URL;
import java.time.Duration;

public class HelloSelenium {
    public static void main(String[] args) throws Exception {
        ChromeOptions options = new ChromeOptions();

        // 🔍 Modo visual activo (desactivar headless sino quiero ver)
        // options.addArguments("--headless=new");

        // 🔧 Recomendado para Docker
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new RemoteWebDriver(
            new URL("http://localhost:4444/wd/hub"),
            options
        );

        // 1️⃣ Navegar a Wikipedia
        driver.get("https://www.wikipedia.org");
        System.out.println("Página cargada: " + driver.getTitle());

        // 2️⃣ Esperar elemento y buscar input
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebElement searchInput = driver.findElement(By.id("searchInput"));

        // 3️⃣ Escribir y buscar "Selenium"
        searchInput.sendKeys("Selenium");
        searchInput.submit();

        // 4️⃣ Esperar el resultado y mostrar título
        Thread.sleep(3000);
        System.out.println("Página después de buscar: " + driver.getTitle());

        // 5️⃣ Cerrar
        driver.quit();
    }
}

