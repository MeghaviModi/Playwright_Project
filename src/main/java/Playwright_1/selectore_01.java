package Playwright_1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import static java.awt.SystemColor.text;

public class selectore_01 {
    public static void main(String[] args) {
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new com.microsoft.playwright.BrowserType.LaunchOptions().setHeadless(false));
        //text locator
        Page page=browser.newPage();
        page.navigate("https://orangehrm.com/book-a-free-demo");
        page.locator("text=Allow all").click();
//        Locator links =page.locator("text= Privacy Policy. ");
//        System.out.printf("Current URL: %s%n", page.url());
//       for (int i=0; i<links.count(); i++){
//           String text=links.nth(i).textContent();
//           System.out.printf("Link %d: %s%n", i+1, text);
//           if (text.contains("withdraw")){
//               links.nth(i).click();
//               break;
//           }
       //}
        page.close();
       browser.close();
        }
}
