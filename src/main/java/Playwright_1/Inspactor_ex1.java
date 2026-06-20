package Playwright_1;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import java.util.*;

public class Inspactor_ex1 {

        public static void main(String[] args) {
            try (Playwright playwright = Playwright.create()) {
                Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                        .setHeadless(false));
                BrowserContext context = browser.newContext();
                Page page = context.newPage();
                page.navigate("https://www.amazon.ca/");
                page.getByRole(AriaRole.SEARCHBOX, new Page.GetByRoleOptions().setName("Search Amazon.ca")).click();
                page.getByRole(AriaRole.SEARCHBOX, new Page.GetByRoleOptions().setName("Search Amazon.ca")).fill("toy car");
                page.getByRole(AriaRole.SEARCHBOX, new Page.GetByRoleOptions().setName("Search Amazon.ca")).press("Enter");
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Sponsored Ad – Mattel Brick")).click();
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to cart").setExact(true)).click();
            }
        }

}
