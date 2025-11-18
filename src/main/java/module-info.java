module es.simonsg.tiendadb {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens es.simonsg.tiendadb to javafx.fxml;
    exports es.simonsg.tiendadb;
    exports es.simonsg.tiendadb.controller;
    opens es.simonsg.tiendadb.controller to javafx.fxml;
}