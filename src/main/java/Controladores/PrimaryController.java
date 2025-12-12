package Controladores;

import Componente_Visual.Reloj;
import javafx.embed.swing.SwingNode;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javax.swing.SwingUtilities;

public class PrimaryController {

    @FXML
    private TextField tfNombre;
    @FXML
    private TextField tfTelefono;
    @FXML
    private TextField tfEmail;
    @FXML
    private Button bEnviar;
    @FXML
    private ImageView img;
    @FXML
    private Button bCancelar;
    @FXML
    private SwingNode sn;
 
    private boolean nombreValido = false;
    private boolean telefonoValido = false;
    private boolean emailValido = false;   

    private Reloj reloj;
    
    
    public void initialize() {

        bEnviar.setDisable(true); // Desactivado al iniciar

        // Validación del Nombre
        tfNombre.textProperty().addListener((obs, oldText, newText) -> {
            if (newText.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                tfNombre.setStyle("-fx-border-color: green; -fx-border-width: 2;");
                nombreValido = true;
            } else {
                tfNombre.setStyle("-fx-border-color: red; -fx-border-width: 2;");
                nombreValido = false;
            }
            validarFormulario();
        });

        // Validación del Teléfono
        tfTelefono.textProperty().addListener((obs, oldText, newText) -> {
            if (newText.matches("\\d{9}")) {
                tfTelefono.setStyle("-fx-border-color: green; -fx-border-width: 2;");
                telefonoValido = true;

                // Mostrar imagen check
                Image check = new Image(getClass().getResourceAsStream("/images/check.png"));
                img.setImage(check);

            } else {
                tfTelefono.setStyle("-fx-border-color: red; -fx-border-width: 2;");
                telefonoValido = false;
                img.setImage(null);
            }
            validarFormulario();
        });

        // Validación del Email
        tfEmail.textProperty().addListener((obs, oldText, newText) -> {
            if (newText.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$")) {
                tfEmail.setStyle("-fx-border-color: green; -fx-border-width: 2;");
                emailValido = true;
            } else {
                tfEmail.setStyle("-fx-border-color: red; -fx-border-width: 2;");
                emailValido = false;
            }
            validarFormulario();
        });
        crearSwing();
    }

    private void validarFormulario() {
        bEnviar.setDisable(!(nombreValido && telefonoValido && emailValido));
    }
    
    private void crearSwing() {
        // Insertarlo en el SwingNode
        SwingUtilities.invokeLater(() -> {
            Reloj relojdigital = new Reloj();
            sn.setContent(relojdigital);
        });
    }

}
