package br.senac.sp.games_pandora;

import br.senac.sp.games_pandora.ui.home.PainelHome;
import br.senac.sp.games_pandora.ui.jogos.PainelJogos;
import br.senac.sp.games_pandora.ui.plataformas.PainelPlataformas;
import br.senac.sp.games_pandora.ui.estudios.PainelEstudios;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaPrincipal extends Application {

    private static final String SIDEBAR_COLOR = "#2c2c2c";
    private static final String BACKGROUND_COLOR = "#f5f5f5";
    private static final String TEXT_COLOR = "#ffffff";
    private static final String HOVER_COLOR = "#444444";

    @Override
    public void start(Stage stage) {

        Image icone = new Image(
                getClass().getResourceAsStream("/imagens/game-development.png")
        );

        BorderPane raiz = new BorderPane();
        raiz.setStyle("-fx-background-color: " + BACKGROUND_COLOR + ";");

        VBox painelLateral = new VBox();
        painelLateral.setSpacing(10);
        painelLateral.setPrefWidth(200);
        painelLateral.setPadding(new Insets(15));
        painelLateral.setStyle("-fx-background-color: " + SIDEBAR_COLOR + ";");

        // BOTÕES
        Button btnHome = criarBotaoMenu("Home");
        Button btnJogos = criarBotaoMenu("Jogos");
        Button btnPlataformas = criarBotaoMenu("Plataformas");
        Button btnEstudios = criarBotaoMenu("Estudios");

        // AÇÕES DOS BOTÕES
        btnHome.setOnAction(e -> {
            PainelHome painelHome = new PainelHome();
            raiz.setCenter(painelHome.criarPainelHome());
        });

        btnJogos.setOnAction(e -> {
            PainelJogos painelJogos = new PainelJogos(stage);
            raiz.setCenter(painelJogos.criarPainelJogos());
        });

        btnPlataformas.setOnAction(e -> {
            PainelPlataformas painelPlataformas = new PainelPlataformas(stage);
            raiz.setCenter(painelPlataformas.criarPainelPlataformas());
        });

        // ✅ AQUI ESTÁ O QUE FALTAVA
        btnEstudios.setOnAction(e -> {
            PainelEstudios painelEstudios = new PainelEstudios(stage);
            raiz.setCenter(painelEstudios.criarPainelEstudios());
        });

        aplicarHover(btnHome, btnJogos, btnPlataformas, btnEstudios);

        painelLateral.getChildren().addAll(
                btnHome,
                btnJogos,
                btnPlataformas,
                btnEstudios
        );

        raiz.setLeft(painelLateral);

        // TELA INICIAL
        PainelHome painelHome = new PainelHome();
        raiz.setCenter(painelHome.criarPainelHome());

        Scene cena = new Scene(raiz, 900, 600);

        stage.setScene(cena);
        stage.setMaximized(true);
        stage.setTitle("Game Pandora");
        stage.getIcons().add(icone);
        stage.show();
    }

    private Button criarBotaoMenu(String texto) {
        Button button = new Button(texto);
        button.setPadding(new Insets(10));
        button.setPrefWidth(Double.MAX_VALUE);
        button.setStyle(estiloNormal());
        return button;
    }

    private void aplicarHover(Button... botoes) {
        for (Button button : botoes) {

            button.setOnMouseEntered(e -> {
                button.setStyle(estiloHover());
            });

            button.setOnMouseExited(e -> {
                button.setStyle(estiloNormal());
            });
        }
    }

    private String estiloNormal() {
        return "-fx-background-color: transparent;" +
                "-fx-text-fill: " + TEXT_COLOR + ";" +
                "-fx-alignment: center-left;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-cursor: hand;";
    }

    private String estiloHover() {
        return "-fx-background-color: " + HOVER_COLOR + ";" +
                "-fx-text-fill: " + TEXT_COLOR + ";" +
                "-fx-alignment: center-left;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-cursor: hand;";
    }
}