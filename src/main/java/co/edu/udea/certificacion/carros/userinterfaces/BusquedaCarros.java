package co.edu.udea.certificacion.carros.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BusquedaCarros {

    public static final Target MARCA_LAMBORGHINI = Target.the("marca Lamborghini")
            .located(By.xpath("//a[.//img[@title='Lamborghini']]"));

    public static final Target MODELO_DIABLO = Target.the("modelo Diablo")
            .located(By.linkText("Diablo"));

}
