package Playwright_1;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.nio.file.Paths;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class TraceView01 {

        public static void main(String[] args) {
            try (Playwright playwright = Playwright.create()) {
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                        .setHeadless(false));
                BrowserContext context = browser.newContext();

                // Start tracing before creating / navigating a page.
                context.tracing().start(new Tracing.StartOptions()
                        .setScreenshots(true)
                        .setSnapshots(true)
                        .setSources(true));

                Page page = context.newPage();

                // Set increased timeout for all operations (60 seconds)
                page.setDefaultTimeout(60000);
                page.setDefaultNavigationTimeout(60000);

                try {
                    System.out.println("Navigating to Amazon.ca...");
                    page.navigate("https://www.amazon.ca/");

                    // Add delay to allow page to load
                    Thread.sleep(3000);

                    System.out.println("Clicking on registration link...");
                    try {
                        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("New to Amazon? Start here to")).click();
                    } catch (PlaywrightException e) {
                        System.out.println("Registration link not found, trying alternative...");
                        page.click("a:has-text('New to Amazon')");
                    }

                    Thread.sleep(2000);

                    System.out.println("Filling email input field...");
                    try {
                        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter mobile number or email")).click();
                        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter mobile number or email")).fill("meghavimodi1701@gmail.com");
                    } catch (PlaywrightException e) {
                        System.out.println("Email field not found with role, trying CSS selector...");
                        page.fill("input[type='email'], input[name='email']", "meghavimodi1701@gmail.com");
                    }

                    Thread.sleep(1000);

                    System.out.println("Clicking Continue button...");
                    try {
                        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Continue")).click();
                    } catch (PlaywrightException e) {
                        System.out.println("Continue button not found with role, trying alternative...");
                        page.click("button:has-text('Continue')");
                    }

                    Thread.sleep(2000);

                    System.out.println("Clicking Forgot Password link...");
                    try {
                        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Forgot password?")).click();
                    } catch (PlaywrightException e) {
                        System.out.println("Forgot password link not found with role, trying alternative...");
                        page.click("a:has-text('Forgot password')");
                    }

                    System.out.println("Actions completed successfully!");

                } catch (InterruptedException | PlaywrightException e) {
                    System.err.println("Error: " + e.getMessage());
                    e.printStackTrace();
                }

                // Stop tracing and export it into a zip archive with date/time stamp in Trace folder
                try {
                    // Use existing Trace folder - no folder creation
                    Path traceFolder = Paths.get("Trace");

                    // Generate filename with date and time
                    LocalDateTime now = LocalDateTime.now();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS");
                    String timestamp = now.format(formatter);
                    String traceFileName = "trace_" + timestamp + ".zip";
                    Path tracePath = traceFolder.resolve(traceFileName);

                    // Stop tracing and save to the dated file
                    context.tracing().stop(new Tracing.StopOptions()
                            .setPath(tracePath));

                    System.out.println("Trace exported to: " + tracePath.toAbsolutePath());
                } catch (Exception e) {
                    System.err.println("Error saving trace file: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }

}
