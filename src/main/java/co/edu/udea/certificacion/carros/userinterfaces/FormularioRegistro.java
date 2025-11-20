package co.edu.udea.certificacion.carros.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class FormularioRegistro {

    public static final Target LINK_REGISTRO = Target.the("enlace de registro")
            .located(By.linkText("Register"));

    public static final Target CAMPO_USUARIO = Target.the("campo usuario")
            .located(By.id("username"));

    public static final Target CAMPO_NOMBRE = Target.the("campo nombre")
            .located(By.id("firstName"));

    public static final Target CAMPO_APELLIDO = Target.the("campo apellido")
            .located(By.id("lastName"));

    public static final Target CAMPO_CLAVE = Target.the("campo clave")
            .located(By.id("password"));

    public static final Target CAMPO_CONFIRMAR_CLAVE = Target.the("campo confirmar clave")
            .located(By.id("confirmPassword"));

    public static final Target BOTON_REGISTRAR = Target.the("boton registrar")
            .located(By.cssSelector("button.btn-default"));

    public static final Target MENSAJE_EXITOSO = Target.the("mensaje de exito")
            .located(By.cssSelector(".alert.alert-success"));

    public static final Target MENSAJE_ERROR = Target.the("mensaje de error")
            .located(By.cssSelector(".alert.alert-danger"));

    public static final Target MENSAJE_USUARIO_YA_EXISTE = Target.the("mensaje usuario ya existe")
            .located(By.xpath("//*[contains(text(), 'already exist') or contains(text(), 'ya existe') or contains(text(), 'taken')]"));
}
