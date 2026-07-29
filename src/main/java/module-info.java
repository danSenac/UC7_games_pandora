module br.senac.sp.games_pandora {
        requires javafx.controls;
        requires javafx.fxml;

        requires org.controlsfx.controls;
        requires java.desktop;
        requires java.sql;
        requires org.xerial.sqlitejdbc;

        opens br.senac.sp.games_pandora to javafx.fxml;
        opens br.senac.sp.games_pandora.model to javafx.base;
        exports br.senac.sp.games_pandora;
}