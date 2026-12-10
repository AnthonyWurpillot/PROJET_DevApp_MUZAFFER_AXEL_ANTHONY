module org.example.projet_sae301 {
    requires javafx.controls;
    requires javafx.fxml;
    opens org.example.projet_sae301 to javafx.fxml;
    exports org.example.projet_sae301;
}
