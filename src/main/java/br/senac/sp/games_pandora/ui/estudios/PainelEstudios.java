package br.senac.sp.games_pandora.ui.estudios;

import br.senac.sp.games_pandora.data.repository.EstudioRepository;
import br.senac.sp.games_pandora.model.Estudio;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Optional;

public class PainelEstudios {

    private Stage stage;

    public PainelEstudios(Stage stage){
        this.stage = stage;
    }

    public VBox criarPainelEstudios(){

        VBox painel = new VBox();
        painel.setPadding(new Insets(5, 20, 20, 20));
        painel.setStyle("-fx-background-color: #0d253e");

        Label lblTitulo = new Label("Listagem de Estudios");
        lblTitulo.setStyle("-fx-font-size: 24;-fx-text-fill: #ffffff;-fx-font-weight: bold");

        Separator linha = new Separator();

        TableView<Estudio> tabela = new TableView<>();
        VBox.setVgrow(tabela, Priority.ALWAYS);

        TableColumn<Estudio, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setPrefWidth(50);

        TableColumn<Estudio, String> colNome = new TableColumn<>("NOME");
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colNome.setPrefWidth(200);

        TableColumn<Estudio, String> colFundador = new TableColumn<>("FUNDADOR");
        colFundador.setCellValueFactory(new PropertyValueFactory<>("fundador"));
        colFundador.setPrefWidth(200);

        TableColumn<Estudio, String> colData = new TableColumn<>("DATASSSSS");
        colData.setCellValueFactory(new PropertyValueFactory<>("dataFundacao"));
        colData.setPrefWidth(150);

        TableColumn<Estudio, String> colPais = new TableColumn<>("PAÍS");
        colPais.setCellValueFactory(new PropertyValueFactory<>("paisOrigem"));
        colPais.setPrefWidth(150);

        tabela.getColumns().addAll(colId, colNome, colFundador, colData, colPais);

        EstudioRepository repository = new EstudioRepository();
        tabela.setItems(repository.getEstudios());

        HBox painelBotoes = new HBox(30);
        painelBotoes.setPadding(new Insets(20, 0, 0, 0));
        painelBotoes.setAlignment(Pos.BASELINE_RIGHT);

        Button btnAdicionar = criarBotao("Adicionar", "/imagens/icons/plus-solid.png");
        btnAdicionar.setOnAction(e -> {
            TelaEstudios tela = new TelaEstudios();
            tela.criarTela(stage);
            tabela.setItems(repository.getEstudios());
        });

        Button btnEditar = criarBotao("Editar", "/imagens/icons/pen-to-square-solid.png");
        btnEditar.setOnAction(e -> {

            Estudio estudioEditar = tabela.getSelectionModel().getSelectedItem();

            if (estudioEditar == null){
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Edição");
                alerta.setHeaderText("Selecione um estúdio para editar.");
                alerta.showAndWait();
                return;
            }

            TelaEstudios tela = new TelaEstudios(estudioEditar);
            tela.criarTela(stage);

            tabela.setItems(repository.getEstudios());
        });

        Button btnExibir = criarBotao("Exibir", "/imagens/icons/eye-solid.png");
        btnExibir.setOnAction(event -> {

            Estudio visualizarEstudio = tabela.getSelectionModel().getSelectedItem();

            if (visualizarEstudio == null){
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Exibir");
                alerta.setHeaderText("Selecione um estúdio para visualizar.");
                alerta.showAndWait();
                return;
            }

            TelaEstudios tela = new TelaEstudios(visualizarEstudio);
            tela.criarTela(stage);
        });

        Button btnExcluir = criarBotao("Excluir", "/imagens/icons/trash-solid.png");
        btnExcluir.setOnAction(e -> {

            Estudio estudioExcluir = tabela.getSelectionModel().getSelectedItem();

            if (estudioExcluir == null){
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Exclusão");
                alerta.setHeaderText("Selecione um estúdio para excluir.");
                alerta.showAndWait();
                return;
            }

            Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacao.setTitle("Exclusão");
            confirmacao.setHeaderText("Você está prestes a excluir.");
            confirmacao.setContentText("Deseja continuar?");

            Optional<ButtonType> resposta = confirmacao.showAndWait();

            if (resposta.isPresent() && resposta.get() == ButtonType.OK){
                repository.excluir(estudioExcluir.getId());
                tabela.setItems(repository.getEstudios());
            }
        });

        painelBotoes.getChildren().addAll(btnAdicionar, btnEditar, btnExibir, btnExcluir);

        painel.getChildren().addAll(lblTitulo, linha, tabela, painelBotoes);

        return painel;
    }

    private Button criarBotao(String texto, String urlImagem){

        Image image = new Image(getClass().getResourceAsStream(urlImagem));
        ImageView imageView = new ImageView(image);

        imageView.setFitHeight(24);
        imageView.setFitWidth(24);

        Button button = new Button();
        button.setText(texto);
        button.setGraphic(imageView);
        button.setPrefWidth(100);
        button.setPrefHeight(50);
        button.setContentDisplay(ContentDisplay.TOP);

        return button;
    }
}