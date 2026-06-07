package web.steps;

import static com.testing.pepsico.utils.Lazy.lazily;
import java.util.function.Supplier;
//import com.testing.pepsico.pages.*;
import web.pages.LoginPage;

public class BaseStep {

    private Supplier<LoginPage> loginPage = lazily(LoginPage::new);


    protected LoginPage loginPage() {
        return loginPage.get();
    }


}
