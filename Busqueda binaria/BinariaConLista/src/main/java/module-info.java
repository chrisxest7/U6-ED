module com.crissystems.binariaconlista {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.binariaconlista to javafx.fxml;
    exports com.crissystems.binariaconlista;
}