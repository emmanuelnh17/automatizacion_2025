package co.edu.udea.certificacion.carros.questions;

import co.edu.udea.certificacion.carros.userinterfaces.DetallesCarro;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElComentario implements Question<Boolean> {

    private final String textoComentario;
    private final String tipoVerificacion;

    private ElComentario(String textoComentario, String tipoVerificacion) {
        this.textoComentario = textoComentario;
        this.tipoVerificacion = tipoVerificacion;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            if (tipoVerificacion.equals("MENSAJE_GRACIAS")) {
                Thread.sleep(1000);

                actor.attemptsTo(
                        WaitUntil.the(DetallesCarro.MENSAJE_GRACIAS, isVisible()).forNoMoreThan(10).seconds()
                );

                boolean visible = Visibility.of(DetallesCarro.MENSAJE_GRACIAS).answeredBy(actor);

                if (visible) {
                    System.out.println("Mensaje de agradecimiento visible");
                    Thread.sleep(2000);
                }
                return visible;

            } else {
                Thread.sleep(8000);
                actor.attemptsTo(
                        WaitUntil.the(DetallesCarro.comentarioPublicado(textoComentario), isVisible()).forNoMoreThan(25).seconds()
                );
                boolean visible = Visibility.of(DetallesCarro.comentarioPublicado(textoComentario)).answeredBy(actor);

                if (visible) {
                    System.out.println("Texto: '" + textoComentario + "'");
                    Thread.sleep(3000);
                } else {
                    System.out.println("Comentario NO encontrado después de esperar");
                }

                return visible;
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            System.out.println("Error al verificar: " + e.getMessage());
            return false;
        }
    }

    public static ElComentario fuePublicado(String textoComentario) {
        return new ElComentario(textoComentario, "COMENTARIO");
    }

    public static ElComentario muestraAgradecimiento() {
        return new ElComentario(null, "MENSAJE_GRACIAS");
    }
}
