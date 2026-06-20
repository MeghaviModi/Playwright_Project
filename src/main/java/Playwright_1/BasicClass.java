package Playwright_1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BasicClass {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://www.amazon.ca/");
        String title = page.title();
        System.out.printf("The title of the page is: %s%n", title);
        String url = page.url();
        System.out.printf("The URL of the page is: %s%n", url);

        //browser.close();
        //playwright.close();

    }
}
