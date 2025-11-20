package co.edu.udea.certificacion.carros.questions;

import co.edu.udea.certificacion.carros.userinterfaces.FormularioRegistro;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElError implements Question<Boolean> {

    private final String tipo;

    private ElError(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            if (tipo.equals("USUARIO_YA_EXISTE")) {
                actor.attemptsTo(
                        WaitUntil.the(FormularioRegistro.MENSAJE_USUARIO_YA_EXISTE, isVisible()).forNoMoreThan(5).seconds()
                );
                return Visibility.of(FormularioRegistro.MENSAJE_USUARIO_YA_EXISTE).answeredBy(actor);
            } else {
                actor.attemptsTo(
                        WaitUntil.the(FormularioRegistro.MENSAJE_ERROR, isVisible()).forNoMoreThan(5).seconds()
                );
                return Visibility.of(FormularioRegistro.MENSAJE_ERROR).answeredBy(actor);
            }
        } catch (Exception e) {
            return false;
        }
    }

    public static ElError deUsuarioYaExiste() {
        return new ElError("USUARIO_YA_EXISTE");
    }

    public static ElError esVisible() {
        return new ElError("GENERAL");
    }
}
