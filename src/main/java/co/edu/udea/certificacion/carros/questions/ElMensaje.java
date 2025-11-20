package co.edu.udea.certificacion.carros.questions;

import co.edu.udea.certificacion.carros.userinterfaces.FormularioRegistro;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElMensaje implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            actor.attemptsTo(
                    WaitUntil.the(FormularioRegistro.MENSAJE_EXITOSO, isVisible()).forNoMoreThan(5).seconds()
            );
            return Visibility.of(FormularioRegistro.MENSAJE_EXITOSO).answeredBy(actor);
        } catch (Exception e) {
            return false;
        }
    }

    public static ElMensaje deExitoEsVisible() {
        return new ElMensaje();
    }
}
