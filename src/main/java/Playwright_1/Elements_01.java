package Playwright_1;

import com.microsoft.playwright.*;

import java.util.List;

public class Elements_01 {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        //locator
        BrowserContext context=browser.newContext();
        Page page=context.newPage();
        page.navigate("https://orangehrm.com/book-a-free-demo");
        //single element
//        page.locator("#twotabsearchtextbox").click();
//        page.locator("#twotabsearchtextbox").fill("toy car");
//        page.locator("#twotabsearchtextbox").press("Enter");
       //multiple element
//        Locator loginbtn=page.locator("text=Login");
//        System.out.println("Number of login buttons: " + loginbtn.count());
//        page.close();
        //county count
     Locator countryOption=page.locator("select#Form_getForm_Country option");
        int optionCount=countryOption.count();
        System.out.println("Number of country options: " + optionCount);
//        for (int i = 0; i < optionCount; i++) {
//            String optionText = countryOption.nth(i).textContent();
//            System.out.println("Option " + (i + 1) + ": " + optionText);
//        }
//using list
    List<String> optList=countryOption.allTextContents();
//       for (String e: optList){
//           System.out.printf("Option: %s%n",e);
//       }

       //using lamda
        optList.forEach(e-> System.out.printf("Option: %s%n",e));
    }
}
