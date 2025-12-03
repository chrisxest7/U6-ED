module com.crissystems.busquedaconfuncionhash {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.busquedaconfuncionhash to javafx.fxml;
    exports com.crissystems.busquedaconfuncionhash;
}