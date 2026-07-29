package br.senac.sp.games_pandora.ui.jogos;

import br.senac.sp.games_pandora.data.repository.JogoRepository;
import br.senac.sp.games_pandora.data.repository.PlataformaRepository;
import br.senac.sp.games_pandora.model.Jogo;
import br.senac.sp.games_pandora.model.Plataforma;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Optional;

public class PainelJogos {

    private Stage stage;

    public PainelJogos(Stage stage){
        this.stage = stage;
    }

    public VBox criarPainelJogos(){

        VBox painelJogos = new VBox();
        painelJogos.setPadding(new Insets(5, 20, 20, 20));
        painelJogos.setStyle("-fx-background-color: #0d253e");

        Label lblTitulo = new Label("Listagem de Jogos");
        lblTitulo.setStyle("-fx-font-size: 24;-fx-text-fill: #ffffff;-fx-font-weight: bold");

        Separator linha = new Separator();

        TableView<Jogo> tabelaJogos = new TableView<>();
        VBox.setVgrow(tabelaJogos, Priority.ALWAYS);

        TableColumn<Jogo, Integer> colunaId = new TableColumn<>("ID");
        colunaId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colunaId.setPrefWidth(50);

        TableColumn<Jogo, String> colunaTitulo = new TableColumn<>("TÍTULO");
        colunaTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colunaTitulo.setPrefWidth(400);

        TableColumn<Jogo, String> colunaPlataforma = new TableColumn<>("PLATAFORMA");

        colunaPlataforma.setCellValueFactory(cellData -> {

            int id = cellData.getValue().getIdPlataforma();

            PlataformaRepository repo = new PlataformaRepository();

            if (repo.getPlataformas() != null) {
                for (Plataforma p : repo.getPlataformas()){
                    if (p.getId() == id){
                        return new SimpleStringProperty(p.getNome());
                    }
                }
            }

            return new SimpleStringProperty("");
        });

        colunaPlataforma.setPrefWidth(200);

        tabelaJogos.getColumns().addAll(colunaId, colunaTitulo, colunaPlataforma);

        JogoRepository repository = new JogoRepository();
        tabelaJogos.setItems(repository.getJogos());

        HBox painelBotoes = new HBox(30);
        painelBotoes.setPadding(new Insets(20, 0, 0, 0));
        painelBotoes.setAlignment(Pos.BASELINE_RIGHT);


        Button btnAdicionar = criarBotao("Adicionar", "/imagens/icons/plus-solid.png");
        btnAdicionar.setOnAction(e -> {
            TelaJogo telaJogo = new TelaJogo();
            telaJogo.criarTela(stage);
            tabelaJogos.setItems(repository.getJogos());
        });


        Button btnEditar = criarBotao("Editar", "/imagens/icons/pen-to-square-solid.png");
        btnEditar.setOnAction(e -> {

            Jogo jogoEditar = tabelaJogos.getSelectionModel().getSelectedItem();

            if (jogoEditar == null){
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Edição");
                alerta.setHeaderText("Selecione um jogo para editar.");
                alerta.showAndWait();
                return;
            }

            TelaJogo telaJogo = new TelaJogo(jogoEditar);
            telaJogo.criarTela(stage);

            tabelaJogos.setItems(repository.getJogos());
        });


        Button btnExibir = criarBotao("Exibir", "/imagens/icons/eye-solid.png");
        btnExibir.setOnAction(event -> {

            Jogo visualizarJogo = tabelaJogos.getSelectionModel().getSelectedItem();

            if (visualizarJogo == null){
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Exibir");
                alerta.setHeaderText("Selecione um jogo para visualizar.");
                alerta.showAndWait();
                return;
            }

            TelaJogo telaJogo = new TelaJogo(visualizarJogo);
            telaJogo.criarTela(stage);
        });


        Button btnExcluir = criarBotao("Excluir", "/imagens/icons/trash-solid.png");
        btnExcluir.setOnAction(e -> {

            Jogo jogoExcluir = tabelaJogos.getSelectionModel().getSelectedItem();

            if (jogoExcluir == null){
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Exclusão");
                alerta.setHeaderText("Selecione um jogo para excluir.");
                alerta.showAndWait();
                return;
            }

            Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacao.setTitle("Exclusão");
            confirmacao.setHeaderText("Você está prestes a excluir.");
            confirmacao.setContentText("Deseja continuar?");

            Optional<ButtonType> resposta = confirmacao.showAndWait();

            if (resposta.isPresent() && resposta.get() == ButtonType.OK){
                repository.excluir(jogoExcluir.getId());
                tabelaJogos.setItems(repository.getJogos());
            }
        });

        painelBotoes.getChildren().addAll(btnAdicionar, btnEditar, btnExibir, btnExcluir);

        painelJogos.getChildren().addAll(lblTitulo, linha, tabelaJogos, painelBotoes);

        return painelJogos;
    }

    private Button criarBotao(String textoBotao, String urlImagem){

        Image image = new Image(getClass().getResourceAsStream(urlImagem));
        ImageView imageView = new ImageView(image);

        imageView.setFitHeight(24);
        imageView.setFitWidth(24);

        Button button = new Button();
        button.setText(textoBotao);
        button.setGraphic(imageView);
        button.setPrefWidth(100);
        button.setPrefHeight(50);
        button.setContentDisplay(ContentDisplay.TOP);

        return button;
    }
}
