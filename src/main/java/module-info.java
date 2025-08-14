module projetjava.netflix {
    requires javafx.controls;
    requires javafx.fxml;
	requires java.sql;
	requires javafx.graphics;
	 exports entities;
    opens projetjava.netflix to javafx.fxml;
    exports projetjava.netflix;
}
