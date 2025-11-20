package co.edu.udea.certificacion.carros.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class FormularioLogin {

    public static final Target CAMPO_LOGIN = Target.the("campo de login")
            .located(By.name("login"));

    public static final Target CAMPO_PASSWORD = Target.the("campo de password")
            .located(By.name("password"));

    public static final Target BOTON_LOGIN = Target.the("boton de login")
            .located(By.cssSelector("button[type='submit']"));

    public static final Target NOMBRE_USUARIO_MENU = Target.the("nombre de usuario en menu")
            .located(By.xpath("//*[contains(text(), 'Hi,')]"));
}
