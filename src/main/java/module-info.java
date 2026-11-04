module com.example.minesweeper {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.minesweeper to javafx.fxml;
    exports com.example.minesweeper;
    exports Minesweeper;
    opens Minesweeper to javafx.fxml;
}