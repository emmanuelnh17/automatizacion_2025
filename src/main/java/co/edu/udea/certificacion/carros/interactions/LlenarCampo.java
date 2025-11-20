package co.edu.udea.certificacion.carros.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.annotations.Step;

public class LlenarCampo implements Interaction {

    private final Target campo;
    private final String valor;

    private LlenarCampo(Target campo, String valor) {
        this.campo = campo;
        this.valor = valor;
    }

    @Step("{0} llena el campo {1} con el valor '{2}'")
    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            System.out.println("Llenando campo: " + campo.getName() + " = '" + valor + "'");
            Thread.sleep(500);
            actor.attemptsTo(
                    Enter.theValue(valor).into(campo)
            );
            Thread.sleep(500);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static LlenarCampo en(Target campo, String valor) {
        return new LlenarCampo(campo, valor);
    }
}
