package web.pages;

import com.testing.pepsico.context.TestContext;
import com.testing.pepsico.elements.WebOperations;
import org.openqa.selenium.support.PageFactory;
import java.util.function.Supplier;

import static com.testing.pepsico.utils.Lazy.lazily;

public class BasePage extends WebOperations {

    private Supplier<LoginPage> loginPage = lazily(LoginPage::new);


    protected BasePage() {

        PageFactory.initElements(TestContext.getDriver(), this);
    }

    protected LoginPage loginPage() {
        return loginPage.get();
    }


}
