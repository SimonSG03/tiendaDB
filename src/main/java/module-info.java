module es.simonsg.tiendadb {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.persistence;
    requires org.hibernate.orm.core;

    opens es.simonsg.tiendadb to javafx.fxml;
    opens es.simonsg.tiendadb.model.entity to org.hibernate.orm.core;
    opens es.simonsg.tiendadb.controller to javafx.fxml;

    exports es.simonsg.tiendadb;
    exports es.simonsg.tiendadb.controller;
}