import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownTest {
    public static void main(String[] args){
    WebDriver driver =new ChromeDriver();
    driver.get("https://the-internet.herokuapp.com/dropdown");
    Select select = new Select(driver.findElement(By.id("dropdown")));
    select.selectByIndex(2);
//        driver.close();
    }

}
