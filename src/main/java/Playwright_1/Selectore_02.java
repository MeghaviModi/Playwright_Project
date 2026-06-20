package Playwright_1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Selectore_02 {
    public static void main(String[] args) {
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new com.microsoft.playwright.BrowserType.LaunchOptions().setHeadless(false));

        Page page=browser.newPage();
        page.navigate("https://practice.expandtesting.com/shadowdom");
        // The button with id "my-btn" is inside a shadow root. Use a shadow-piercing selector.
        // Option A (recommended): use the "pierce" selector to find the element inside any shadow root:
        //page.locator("pierce=#my-btn").click();

        // Option B: explicitly pierce through a particular shadow host using the deep combinator (>>>):
         page.locator("#shadow-host-selector >>> #my-btn").click();
    }
}
