module com.example.calculadoraboton {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.calculadoraboton to javafx.fxml;
    exports com.example.calculadoraboton;
}