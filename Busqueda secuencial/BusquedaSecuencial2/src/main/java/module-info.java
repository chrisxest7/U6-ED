module com.crissystems.busquedasecuencial2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.busquedasecuencial2 to javafx.fxml;
    exports com.crissystems.busquedasecuencial2;
}