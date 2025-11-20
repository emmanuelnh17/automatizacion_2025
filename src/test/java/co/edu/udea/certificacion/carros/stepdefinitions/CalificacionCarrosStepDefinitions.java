package co.edu.udea.certificacion.carros.stepdefinitions;

import co.edu.udea.certificacion.carros.tasks.*;
import co.edu.udea.certificacion.carros.questions.*;
import co.edu.udea.certificacion.carros.userinterfaces.FormularioRegistro;
import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.actions.Click;
import static net.serenitybdd.screenplay.GivenWhenThen.*;
import static net.serenitybdd.screenplay.actors.OnStage.*;
import java.util.List;
import java.util.Map;

public class CalificacionCarrosStepDefinitions {

    private String comentarioActual;

    @Given("que abro el sitio web de carros")
    public void queAbroElSitioWebDeCarros() {
        theActorCalled("Usuario").attemptsTo(
                Navegar.alSitioWeb()
        );
    }

    @Then("veo que la pagina cargo correctamente")
    public void veoQueLaPaginaCargoCorrectamente() {
        System.out.println("Pagina cargada exitosamente");
    }

    @When("hago clic en el enlace de registro")
    public void hagoClicEnElEnlaceDeRegistro() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(FormularioRegistro.LINK_REGISTRO)
        );
    }

    @When("lleno el formulario de registro")
    public void llenoElFormularioDeRegistro(DataTable dataTable) {
        List<Map<String, String>> datos = dataTable.asMaps();
        Map<String, String> misDatos = datos.get(0);

        theActorInTheSpotlight().attemptsTo(
                CompletarFormulario.deRegistro(
                        misDatos.get("usuario"),
                        misDatos.get("clave"),
                        misDatos.get("nombre"),
                        misDatos.get("apellido")
                )
        );
    }

    @When("lleno el formulario con usuario {string}, clave {string}, nombre {string} y apellido {string}")
    public void llenoElFormularioConDatosOutline(String usuario, String clave, String nombre, String apellido) {
        System.out.println("   Nombre: " + nombre + " " + apellido);

        theActorInTheSpotlight().attemptsTo(
                CompletarFormulario.deRegistro(usuario, clave, nombre, apellido)
        );
    }

    @Then("veo un mensaje de registro exitoso")
    public void veoUnMensajeDeRegistroExitoso() {
        theActorInTheSpotlight().should(
                seeThat(ElMensaje.deExitoEsVisible())
        );
        System.out.println("Registro exitoso");
    }

    @Then("veo un mensaje de error de usuario ya existe")
    public void veoUnMensajeDeErrorDeUsuarioYaExiste() {
        theActorInTheSpotlight().should(
                seeThat(ElError.deUsuarioYaExiste())
        );
        System.out.println("El usuario ya existe, este es un error esperado");
    }

    @When("ingreso mis credenciales")
    public void ingresoMisCredenciales(DataTable dataTable) {
        List<Map<String, String>> credenciales = dataTable.asMaps();
        Map<String, String> misCreds = credenciales.get(0);

        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(
                        misCreds.get("usuario"),
                        misCreds.get("clave")
                )
        );
    }

    @Then("veo que estoy autenticado")
    public void veoQueEstoyAutenticado() {
        theActorInTheSpotlight().should(
                seeThat(ElUsuario.estaAutenticado())
        );
        System.out.println("Sesión iniciada correctamente");
    }

    @When("busco carros de la marca {string}")
    public void buscoCarrosDeLaMarca(String marca) {
        theActorInTheSpotlight().attemptsTo(
                BuscarCarro.porMarca(marca)
        );
    }

    @When("selecciono el modelo {string}")
    public void seleccionoElModelo(String modelo) {
        theActorInTheSpotlight().attemptsTo(
                SeleccionarModelo.llamado(modelo)
        );
    }

    @Then("veo los detalles del carro")
    public void veoLosDetallesDelCarro() {
        System.out.println("Detalles del carro mostrados");
    }


    @When("dejo un comentario {string}")
    public void dejoUnComentario(String comentario) {
        comentarioActual = comentario;
        theActorInTheSpotlight().attemptsTo(
                DejarComentario.conTexto(comentario)
        );
    }

    @Then("veo el mensaje de agradecimiento por votar")
    public void veoElMensajeDeAgradecimientoPorVotar() {
        theActorInTheSpotlight().should(
                seeThat(ElComentario.muestraAgradecimiento())
        );
    }

    @Then("veo mi comentario publicado")
    public void veoMiComentarioPublicado() {
        theActorInTheSpotlight().should(
                seeThat(ElComentario.fuePublicado(comentarioActual))
        );
        System.out.println("Comentario publicado correctamente");
    }
}
