package co.com.trainingSelenium.steps;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Open;

import co.com.trainingSelenium.userinterface.LoginPage;

public class LoginSteps {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("que el usuario abre el navegador")
    public void abreElNavegador() {
        OnStage.theActorCalled("User")
                .wasAbleTo(Open.browserOn().the(LoginPage.class));
    }
}
