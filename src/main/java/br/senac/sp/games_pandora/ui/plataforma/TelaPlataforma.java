package br.senac.sp.games_pandora.ui.plataformas;

import br.senac.sp.games_pandora.data.repository.PlataformaRepository;
import br.senac.sp.games_pandora.model.Plataforma;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.Optional;

public class TelaPlataforma {

    private TextField tfId = new TextField();
    private TextField tfNome = new TextField();
    private TextField tfFabricante = new TextField();
    private TextField tfValor = new TextField();
    private DatePicker dpDataLancamento = new DatePicker();

    public TelaPlataforma(Plataforma plataforma){
        if (plataforma != null){
            tfId.setText(String.valueOf(plataforma.getId()));
            tfNome.setText(plataforma.getNome());
            tfFabricante.setText(plataforma.getFabricante());
            tfValor.setText(String.valueOf(plataforma.getValor()));
            dpDataLancamento.setValue(plataforma.getDataLancamento());
        }
    }

    public TelaPlataforma(){}

    public void criarTela(Stage stagePai){

        Stage stage = new Stage();
        stage.initOwner(stagePai);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Cadastro de Plataforma");

        BorderPane raiz = new BorderPane();

        raiz.setTop(criarPainelTitulo());
        raiz.setCenter(criarFormulario());
        raiz.setBottom(criarPainelBotoes(stage));

        Scene cena = new Scene(raiz, 500, 500); // ✅ altura corrigida
        stage.setScene(cena);
        stage.setResizable(false);
        stage.showAndWait();
    }

    private HBox criarPainelTitulo(){

        HBox painelTitulo = new HBox(20);
        painelTitulo.setPadding(new Insets(20,0,20,20));
        painelTitulo.setStyle("-fx-background-color:#4A4C4F;");
        painelTitulo.setAlignment(Pos.CENTER_LEFT);

        ImageView iv = new ImageView(new Image(getClass().getResourceAsStream("/imagens/icons/plus-solid.png")));
        iv.setFitWidth(40);
        iv.setFitHeight(40);

        Label lblTitulo = new Label("Cadastro de Plataforma");
        lblTitulo.setStyle("-fx-font-size: 28;-fx-font-weight: bold;-fx-text-fill:#C2B98A;");

        painelTitulo.getChildren().addAll(iv, lblTitulo);

        return painelTitulo;
    }

    private VBox criarFormulario(){

        VBox formulario = new VBox();
        formulario.setPadding(new Insets(30)); // ✅ padding corrigido

        GridPane grid = new GridPane(6,6);
        grid.setPadding(new Insets(30));
        grid.setStyle("-fx-border-width: 2; -fx-border-color: #1b3f4c; -fx-border-radius: 8");

        tfId.setDisable(true);

        grid.add(new Label("ID:"),0,0); grid.add(tfId,1,0);
        grid.add(new Label("Nome:"),0,1); grid.add(tfNome,1,1);
        grid.add(new Label("Fabricante:"),0,2); grid.add(tfFabricante,1,2);
        grid.add(new Label("Valor:"),0,3); grid.add(tfValor,1,3);
        grid.add(new Label("Data lançamento:"),0,4); grid.add(dpDataLancamento,1,4);

        formulario.getChildren().add(grid);

        return formulario;
    }

    private HBox criarPainelBotoes(Stage stage){

        HBox painelBotoes = new HBox(20);
        painelBotoes.setStyle("-fx-background-color:#4A4C4F;");
        painelBotoes.setPadding(new Insets(10));
        painelBotoes.setAlignment(Pos.CENTER_RIGHT);
        painelBotoes.setPrefHeight(70); // ✅ garante visibilidade

        Button btnSalvar = new Button();
        btnSalvar.setGraphic(new ImageView(new Image(getClass().getResourceAsStream("/imagens/save32.png"))));

        btnSalvar.setOnAction(evento -> {

            Plataforma plataforma = new Plataforma();

            plataforma.setNome(tfNome.getText());
            plataforma.setFabricante(tfFabricante.getText());

            try{
                plataforma.setValor(Double.parseDouble(tfValor.getText().replace(",", ".")));
            } catch (Exception erro){
                new Alert(Alert.AlertType.ERROR).showAndWait();
                return;
            }

            plataforma.setDataLancamento(dpDataLancamento.getValue());

            PlataformaRepository repository = new PlataformaRepository();

            if (tfId.getText().equals("")){

                repository.salvar(plataforma);

                Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
                confirmacao.setHeaderText("Plataforma cadastrada!");
                confirmacao.setContentText("Deseja cadastrar outra?");
                Optional<ButtonType> resposta = confirmacao.showAndWait();

                if (resposta.isPresent() && resposta.get() == ButtonType.OK){
                    limparCampos();
                } else {
                    stage.close();
                }

            } else {

                plataforma.setId(Integer.parseInt(tfId.getText()));
                repository.editar(plataforma);
                stage.close();
            }
        });

        Button btnCancelar = new Button();
        btnCancelar.setGraphic(new ImageView(new Image(getClass().getResourceAsStream("/imagens/cancel32.png"))));
        btnCancelar.setOnAction(e -> stage.close());

        painelBotoes.getChildren().addAll(btnSalvar, btnCancelar);

        return painelBotoes;
    }

    private void limparCampos(){
        tfId.clear();
        tfNome.clear();
        tfFabricante.clear();
        tfValor.clear();
        dpDataLancamento.setValue(LocalDate.now());
    }
}