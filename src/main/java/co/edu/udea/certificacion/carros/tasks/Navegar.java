package co.edu.udea.certificacion.carros.tasks;

import co.edu.udea.certificacion.carros.userinterfaces.PaginaInicial;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.annotations.Step;

public class Navegar implements Task {

    @Step("{0} navega al sitio web")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.browserOn().the(PaginaInicial.class)
        );
    }

    public static Navegar alSitioWeb() {
        return new Navegar();
    }
}
