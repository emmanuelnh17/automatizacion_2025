package co.edu.udea.certificacion.carros.tasks;

import co.edu.udea.certificacion.carros.interactions.LlenarCampo;
import co.edu.udea.certificacion.carros.userinterfaces.FormularioLogin;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.annotations.Step;

public class IniciarSesion implements Task {

    private final String usuario;
    private final String clave;

    private IniciarSesion(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    @Step("{0} inicia sesion con usuario #usuario")
    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            Thread.sleep(1000);

            actor.attemptsTo(
                    LlenarCampo.en(FormularioLogin.CAMPO_LOGIN, usuario),
                    LlenarCampo.en(FormularioLogin.CAMPO_PASSWORD, clave),
                    Click.on(FormularioLogin.BOTON_LOGIN)
            );

            Thread.sleep(3000);
            System.out.println("Sesión iniciada");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static IniciarSesion conCredenciales(String usuario, String clave) {
        return new IniciarSesion(usuario, clave);
    }
}
