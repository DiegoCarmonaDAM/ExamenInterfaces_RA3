module com.mycompany.ejemplosencillajavafx {
    requires javafx.controls;
    requires javafx.fxml;
    
    requires java.desktop;
    requires javafx.swing;
         

    opens Modelo to javafx.fxml;
    opens Controladores to javafx.fxml;
    exports Modelo;
    exports Controladores;
}
