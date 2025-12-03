module com.crissystems.busquedabinaria {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.busquedabinaria to javafx.fxml;
    exports com.crissystems.busquedabinaria;
}