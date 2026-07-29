package br.senac.sp.games_pandora.ui.plataformas;

import br.senac.sp.games_pandora.data.repository.PlataformaRepository;
import br.senac.sp.games_pandora.model.Plataforma;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Optional;

public class PainelPlataformas {

    private Stage stage;

    public PainelPlataformas(Stage stage){
        this.stage = stage;
    }

    public VBox criarPainelPlataformas(){

        VBox painel = new VBox();
        painel.setPadding(new Insets(5, 20, 20, 20));
        painel.setStyle("-fx-background-color: #0d253e");

        Label lblTitulo = new Label("Listagem de Plataformas");
        lblTitulo.setStyle("-fx-font-size: 24;-fx-text-fill: #ffffff;-fx-font-weight: bold");

        Separator linha = new Separator();

        TableView<Plataforma> tabela = new TableView<>();
        VBox.setVgrow(tabela, Priority.ALWAYS);

        TableColumn<Plataforma, Integer> colunaId = new TableColumn<>("ID");
        colunaId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colunaId.setPrefWidth(50);

        TableColumn<Plataforma, String> colunaNome = new TableColumn<>("NOME");
        colunaNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colunaNome.setPrefWidth(200);

        TableColumn<Plataforma, String> colunaFabricante = new TableColumn<>("FABRICANTE");
        colunaFabricante.setCellValueFactory(new PropertyValueFactory<>("fabricante"));
        colunaFabricante.setPrefWidth(200);

        TableColumn<Plataforma, String> colunaValor = new TableColumn<>("VALOR");
        colunaValor.setCellValueFactory(cellData -> {
            double valor = cellData.getValue().getValor();
            String valorFormatado = String.format("R$ %.2f", valor);
            return new SimpleStringProperty(valorFormatado);
        });
        colunaValor.setPrefWidth(120);

        tabela.getColumns().addAll(colunaId, colunaNome, colunaFabricante, colunaValor);

        PlataformaRepository repository = new PlataformaRepository();
        tabela.setItems(repository.getPlataformas());

        HBox painelBotoes = new HBox(30);
        painelBotoes.setPadding(new Insets(20, 0, 0, 0));
        painelBotoes.setAlignment(Pos.BASELINE_RIGHT);

        Button btnAdicionar = criarBotao("Adicionar", "/imagens/icons/plus-solid.png");
        btnAdicionar.setOnAction(e -> {
            TelaPlataforma tela = new TelaPlataforma();
            tela.criarTela(stage);
            tabela.setItems(repository.getPlataformas());
        });

        Button btnEditar = criarBotao("Editar", "/imagens/icons/pen-to-square-solid.png");
        btnEditar.setOnAction(e -> {

            Plataforma plataformaEditar = tabela.getSelectionModel().getSelectedItem();

            if (plataformaEditar == null){
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Edição");
                alerta.setHeaderText("Selecione uma plataforma para editar.");
                alerta.showAndWait();
                return;
            }

            TelaPlataforma tela = new TelaPlataforma(plataformaEditar);
            tela.criarTela(stage);

            tabela.setItems(repository.getPlataformas());
        });

        Button btnExibir = criarBotao("Exibir", "/imagens/icons/eye-solid.png");
        btnExibir.setOnAction(event -> {

            Plataforma visualizarPlataforma = tabela.getSelectionModel().getSelectedItem();

            if (visualizarPlataforma == null){
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Exibir");
                alerta.setHeaderText("Selecione uma plataforma para visualizar.");
                alerta.showAndWait();
                return;
            }

            TelaPlataforma tela = new TelaPlataforma(visualizarPlataforma);
            tela.criarTela(stage);
        });

        Button btnExcluir = criarBotao("Excluir", "/imagens/icons/trash-solid.png");
        btnExcluir.setOnAction(e -> {

            Plataforma plataformaExcluir = tabela.getSelectionModel().getSelectedItem();

            if (plataformaExcluir == null){
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Exclusão");
                alerta.setHeaderText("Selecione uma plataforma para excluir.");
                alerta.showAndWait();
                return;
            }

            Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacao.setTitle("Exclusão");
            confirmacao.setHeaderText("Você está prestes a excluir.");
            confirmacao.setContentText("Deseja continuar?");

            Optional<ButtonType> resposta = confirmacao.showAndWait();

            if (resposta.isPresent() && resposta.get() == ButtonType.OK){
                repository.excluir(plataformaExcluir.getId());
                tabela.setItems(repository.getPlataformas());
            }
        });

        painelBotoes.getChildren().addAll(btnAdicionar, btnEditar, btnExibir, btnExcluir);

        painel.getChildren().addAll(lblTitulo, linha, tabela, painelBotoes);

        return painel;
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