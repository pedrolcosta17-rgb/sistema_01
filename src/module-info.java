module sistema_01 {
	requires javafx.controls;
	requires javafx.graphics;
	requires javafx.fxml;
	requires jdk.jdi;
	requires java.sql;
	requires javafx.base;
	
	opens application to javafx.graphics, javafx.fxml;
	opens application.view to javafx.graphics, javafx.fxml;
}
