package Playwright_1;

import com.microsoft.playwright.*;
import java.nio.file.Paths;

public class TestAIPage {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(false));
            Page page = browser.newPage();

            // Load the local HTML file
            String filePath = Paths.get("test_page.html").toAbsolutePath().toUri().toString();
            System.out.println("Loading page from: " + filePath);
            page.navigate(filePath);

            // Get page title
            String title = page.title();
            System.out.println("Page Title: " + title);

            // Get page URL
            String url = page.url();
            System.out.println("Page URL: " + url);

            // Wait for elements to load
            Thread.sleep(2000);

            // Test visible button (meghavi)
            System.out.println("\n--- Testing Visible Button (meghavi) ---");
            Locator visibleBtn = page.locator("#meghavi-btn");
            System.out.println("Visible button text: " + visibleBtn.textContent());
            System.out.println("Visible button is visible: " + visibleBtn.isVisible());
            System.out.println("Clicking visible button...");
            visibleBtn.click();

            Thread.sleep(1000);

            // Close the alert if it appears
            page.onceDialog(dialog -> {
                System.out.println("Alert message: " + dialog.message());
                dialog.dismiss();
            });

            Thread.sleep(1000);

            // Test invisible button (modi)
            System.out.println("\n--- Testing Invisible Button (modi) ---");
            Locator invisibleBtn = page.locator("#modi-btn");
            System.out.println("Invisible button text: " + invisibleBtn.textContent());
            System.out.println("Invisible button is visible: " + invisibleBtn.isVisible());

            // Try to find it using CSS selector
            System.out.println("Invisible button is hidden (display: none)");

            // You can still interact with hidden elements if needed
            System.out.println("Invisible button exists in DOM: " + invisibleBtn.count() + " element(s)");

            Thread.sleep(2000);
            System.out.println("\n✓ Test completed successfully!");

            browser.close();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

