package co.edu.udea.certificacion.carros.tasks;

import co.edu.udea.certificacion.carros.interactions.LlenarCampo;
import co.edu.udea.certificacion.carros.userinterfaces.FormularioRegistro;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.annotations.Step;

public class CompletarFormulario implements Task {

    private final String usuario;
    private final String clave;
    private final String nombre;
    private final String apellido;

    private CompletarFormulario(String usuario, String clave, String nombre, String apellido) {
        this.usuario = usuario;
        this.clave = clave;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    @Step("{0} completa el formulario de registro")
    @Override
    public <T extends Actor> void performAs(T actor) {
        System.out.println("Empezando a completar el formulario para el registro");

        actor.attemptsTo(
                LlenarCampo.en(FormularioRegistro.CAMPO_USUARIO, usuario),
                LlenarCampo.en(FormularioRegistro.CAMPO_NOMBRE, nombre),
                LlenarCampo.en(FormularioRegistro.CAMPO_APELLIDO, apellido),
                LlenarCampo.en(FormularioRegistro.CAMPO_CLAVE, clave),
                LlenarCampo.en(FormularioRegistro.CAMPO_CONFIRMAR_CLAVE, clave),

                Click.on(FormularioRegistro.BOTON_REGISTRAR)
        );

        System.out.println("Se completo el formulario de registro");
    }

    public static CompletarFormulario deRegistro(String usuario, String clave, String nombre, String apellido) {
        return new CompletarFormulario(usuario, clave, nombre, apellido);
    }
}
