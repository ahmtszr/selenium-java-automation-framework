import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FirstTest {

    WebDriver driver;

    @BeforeTest
    void setup() {
        System.out.println("=== @BeforeTest başlıyor ===");

        // WebDriverManager ile ChromeDriver kurulumu
        WebDriverManager.chromedriver().setup();
        System.out.println("ChromeDriver setup tamamlandı");

        // ChromeOptions ekleyelim
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        // Driver'ı başlat
        driver = new ChromeDriver(options);
        System.out.println("ChromeDriver başlatıldı");

        driver.manage().window().maximize();
        System.out.println("=== @BeforeTest tamamlandı ===");
    }

    @Test
    void googleTitleTest() {
        System.out.println("=== Test başlıyor ===");

        // Driver kontrolü
        if (driver == null) {
            throw new RuntimeException("Driver başlatılamadı!");
        }

        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Sayfa başlığı: " + title);

        assert title != null && title.contains("Google") : "Başlık Google içermiyor!";

        System.out.println("=== Test tamamlandı ===");
    }

    @AfterTest
    void tearDown() {
        System.out.println("=== @AfterTest başlıyor ===");
        if (driver != null) {
            driver.quit();
            System.out.println("Driver kapatıldı");
        }
        System.out.println("=== @AfterTest tamamlandı ===");
    }
}