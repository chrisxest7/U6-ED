module com.crissystems.busquedamostrandopasos {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.busquedamostrandopasos to javafx.fxml;
    exports com.crissystems.busquedamostrandopasos;
}