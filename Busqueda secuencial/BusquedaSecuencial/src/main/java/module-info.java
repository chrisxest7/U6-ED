module com.crissystems.busquedasecuencial {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.busquedasecuencial to javafx.fxml;
    exports com.crissystems.busquedasecuencial;
}