module com.crissystems.hashconfuncionhashsimple {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.hashconfuncionhashsimple to javafx.fxml;
    exports com.crissystems.hashconfuncionhashsimple;
}