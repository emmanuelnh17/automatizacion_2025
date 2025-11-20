package co.edu.udea.certificacion.carros.tasks;

import co.edu.udea.certificacion.carros.interactions.LlenarCampo;
import co.edu.udea.certificacion.carros.userinterfaces.DetallesCarro;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.annotations.Step;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class DejarComentario implements Task {

    private final String comentario;

    private DejarComentario(String comentario) {
        this.comentario = comentario;
    }

    @Step("{0} deja un comentario: #comentario")
    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            Thread.sleep(2000);

            actor.attemptsTo(
                    WaitUntil.the(DetallesCarro.CAMPO_COMENTARIO, isVisible()).forNoMoreThan(15).seconds()
            );
            Thread.sleep(1000);

            actor.attemptsTo(
                    LlenarCampo.en(DetallesCarro.CAMPO_COMENTARIO, comentario)
            );
            Thread.sleep(2000);

            actor.attemptsTo(
                    WaitUntil.the(DetallesCarro.BOTON_VOTE, isVisible()).forNoMoreThan(10).seconds()
            );
            Thread.sleep(1000);

            actor.attemptsTo(
                    Click.on(DetallesCarro.BOTON_VOTE)
            );

            System.out.println("Voto enviado");
            Thread.sleep(3000);


        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static DejarComentario conTexto(String comentario) {
        return new DejarComentario(comentario);
    }
}
