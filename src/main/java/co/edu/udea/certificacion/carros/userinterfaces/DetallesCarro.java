package co.edu.udea.certificacion.carros.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DetallesCarro {

    public static final Target CAMPO_COMENTARIO = Target.the("campo de comentario")
            .located(By.id("comment"));  // ← Exactamente como me compartiste

    public static final Target BOTON_VOTE = Target.the("boton vote")
            .located(By.xpath("//button[contains(@class, 'btn-success') and contains(text(), 'Vote!')]"));

    public static final Target MENSAJE_GRACIAS = Target.the("mensaje de agradecimiento")
            .located(By.xpath("//*[contains(text(), 'Thank you for your vote!')]"));

    public static Target comentarioPublicado(String textoComentario) {
        return Target.the("comentario publicado")
                .located(By.xpath("//tr//td[3][contains(text(), '" + textoComentario + "')]"));

    }

}
