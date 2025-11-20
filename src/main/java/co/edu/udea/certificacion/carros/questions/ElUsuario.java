package co.edu.udea.certificacion.carros.questions;

import co.edu.udea.certificacion.carros.userinterfaces.FormularioLogin;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElUsuario implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            actor.attemptsTo(
                    WaitUntil.the(FormularioLogin.NOMBRE_USUARIO_MENU, isVisible()).forNoMoreThan(10).seconds()
            );
            return Visibility.of(FormularioLogin.NOMBRE_USUARIO_MENU).answeredBy(actor);
        } catch (Exception e) {
            return false;
        }
    }

    public static ElUsuario estaAutenticado() {
        return new ElUsuario();
    }
}
