module com.example.botonesespecial {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.botonesespecial to javafx.fxml;
    exports com.example.botonesespecial;
}