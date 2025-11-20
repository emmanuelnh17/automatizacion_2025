package co.edu.udea.certificacion.carros.tasks;

import co.edu.udea.certificacion.carros.userinterfaces.BusquedaCarros;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.annotations.Step;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SeleccionarModelo implements Task {

    private final String modelo;

    private SeleccionarModelo(String modelo) {
        this.modelo = modelo;
    }

    @Step("{0} selecciona el modelo #modelo")
    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            if (modelo.equalsIgnoreCase("Diablo")) {
                Thread.sleep(1500);
                actor.attemptsTo(
                        WaitUntil.the(BusquedaCarros.MODELO_DIABLO, isVisible()).forNoMoreThan(10).seconds()
                );

                actor.attemptsTo(
                        Click.on(BusquedaCarros.MODELO_DIABLO)
                );

                Thread.sleep(4000);

                System.out.println("Se cargó la pagina del Lamborghini Diablo");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static SeleccionarModelo llamado(String modelo) {
        return new SeleccionarModelo(modelo);
    }
}
