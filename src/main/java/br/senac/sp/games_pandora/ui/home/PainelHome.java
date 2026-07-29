package br.senac.sp.games_pandora.ui.home;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class PainelHome {

    public VBox criarPainelHome(){

        // Painel principal
        VBox painelPrincipal = new VBox();
        painelPrincipal.setAlignment(Pos.TOP_CENTER);
        painelPrincipal.setStyle("-fx-background:#e1e1e1");
        painelPrincipal.setPadding(new Insets(5, 20, 20, 20));

        // Painel de título
        VBox painelTitulo = new VBox();
        painelTitulo.setStyle("-fx-background:#ececec");

        Label lblTitulo = new Label("Seja Bem-vindo!");
        lblTitulo.setStyle("-fx-font-size: 24;-fx-font-weight: bold");

        painelTitulo.getChildren().addAll(lblTitulo, new Separator());

        // Painel central (estrutura do GitHub)
        VBox painelLogo = new VBox();
        painelLogo.setAlignment(Pos.CENTER);
        painelLogo.setStyle("-fx-background-color: transparent");
        VBox.setVgrow(painelLogo, Priority.ALWAYS);

        // Imagem (mantendo a SUA)
        Image imgLogo = new Image(getClass().getResourceAsStream("/imagens/game.png"));
        ImageView ivLogo = new ImageView(imgLogo);

        // Nome (mantendo o SEU)
        Label lblNomeApp = new Label("Game Pandora");
        lblNomeApp.setStyle("-fx-font-size: 32;-fx-font-weight: bold");

        // Descrição (mantendo a SUA)
        Label lblDescApp = new Label("Software para Gestão de Jogos | Versão 1.0 (Build 37)");
        lblDescApp.setStyle("-fx-font-size: 18;");

        // Painel de contatos (estrutura do GitHub)
        VBox painelContatos = new VBox(5);
        painelContatos.setStyle("-fx-background-color: #ececec;-fx-border-width: 1;-fx-border-color: #ccc;-fx-border-radius: 10;-fx-background-radius: 10");
        painelContatos.setMaxWidth(600);
        painelContatos.setPadding(new Insets(20));
        VBox.setMargin(painelContatos, new Insets(30, 10, 30, 10));

        Label lblTituloEmail = new Label("E-mail para suporte:");
        lblTituloEmail.setStyle("-fx-font-size: 16;-fx-font-weight: bold");

        Label lblEmail = new Label("suporte@gamepandora.com");

        Label lblTituloTelefone = new Label("Telefone para suporte:");
        lblTituloTelefone.setStyle("-fx-font-size: 16;-fx-font-weight: bold");

        Label lblTelefone = new Label("(11)00000-0000");

        painelContatos.getChildren().addAll(
                lblTituloEmail,
                lblEmail,
                lblTituloTelefone,
                lblTelefone
        );

        Label lblRodape = new Label("Game Pandora - 2026");
        lblRodape.setStyle("-fx-font-weight: bold;-fx-font-size: 18;");

        // Montagem
        painelLogo.getChildren().addAll(
                ivLogo,
                lblNomeApp,
                lblDescApp,
                painelContatos,
                lblRodape
        );

        painelPrincipal.getChildren().addAll(
                painelTitulo,
                painelLogo
        );

        return painelPrincipal;
    }
}