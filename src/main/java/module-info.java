module cn.edu.xjtu.novelreader {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires static lombok;
    requires java.desktop;
    requires java.sql;

    opens cn.edu.xjtu.novelreader to javafx.fxml;
    exports cn.edu.xjtu.novelreader;
    exports cn.edu.xjtu.novelreader.controller;
    opens cn.edu.xjtu.novelreader.controller to javafx.fxml;
    opens cn.edu.xjtu.novelreader.model.domain to javafx.base;
}