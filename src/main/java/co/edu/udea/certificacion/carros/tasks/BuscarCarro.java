package co.edu.udea.certificacion.carros.tasks;

import co.edu.udea.certificacion.carros.userinterfaces.BusquedaCarros;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.annotations.Step;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class BuscarCarro implements Task {

    private final String marca;

    private BuscarCarro(String marca) {
        this.marca = marca;
    }

    @Step("{0} busca carros de la marca #marca")
    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            if (marca.equalsIgnoreCase("Lamborghini")) {
                Thread.sleep(1000);
                actor.attemptsTo(
                        WaitUntil.the(BusquedaCarros.MARCA_LAMBORGHINI, isVisible()).forNoMoreThan(10).seconds()
                );

                actor.attemptsTo(
                        Click.on(BusquedaCarros.MARCA_LAMBORGHINI)
                );

                Thread.sleep(3000);

                System.out.println("Página de los carros Lamborghini cargada");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static BuscarCarro porMarca(String marca) {
        return new BuscarCarro(marca);
    }
}
