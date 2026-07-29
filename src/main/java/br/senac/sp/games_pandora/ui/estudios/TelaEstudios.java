package br.senac.sp.games_pandora.ui.estudios;

import br.senac.sp.games_pandora.data.repository.EstudioRepository;
import br.senac.sp.games_pandora.model.Estudio;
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

public class TelaEstudios {

    private TextField tfId = new TextField();
    private TextField tfNome = new TextField();
    private TextField tfFundador = new TextField();
    private DatePicker dpDataFundacao = new DatePicker();
    private TextField tfPais = new TextField();

    public TelaEstudios(Estudio est){
        if (est != null){
            tfId.setText(String.valueOf(est.getId()));
            tfNome.setText(est.getNome());
            tfFundador.setText(est.getFundador());
            dpDataFundacao.setValue(est.getDataFundacao());
            tfPais.setText(est.getPaisOrigem());
        }
    }

    public TelaEstudios(){}

    public void criarTela(Stage stagePai){

        Stage stage = new Stage();
        stage.initOwner(stagePai);
        stage.initModality(Modality.APPLICATION_MODAL);

        BorderPane raiz = new BorderPane();

        raiz.setTop(criarTitulo());
        raiz.setCenter(criarFormulario());
        raiz.setBottom(criarBotoes(stage));

        stage.setScene(new Scene(raiz, 500, 500)); // ✅ corrigido
        stage.showAndWait();
    }

    private HBox criarTitulo(){

        HBox h = new HBox(20);
        h.setPadding(new Insets(20));
        h.setStyle("-fx-background-color:#4A4C4F;");
        h.setAlignment(Pos.CENTER_LEFT);

        ImageView iv = new ImageView(new Image(getClass().getResourceAsStream("/imagens/icons/plus-solid.png")));
        iv.setFitWidth(40);
        iv.setFitHeight(40);

        Label lbl = new Label("Cadastro de Estudios");
        lbl.setStyle("-fx-font-size: 28;-fx-font-weight: bold;-fx-text-fill:#C2B98A;");

        h.getChildren().addAll(iv, lbl);

        return h;
    }

    private VBox criarFormulario(){

        VBox v = new VBox();
        v.setPadding(new Insets(30)); // ✅ corrigido

        GridPane g = new GridPane(6,6);

        tfId.setDisable(true);

        g.add(new Label("ID"),0,0); g.add(tfId,1,0);
        g.add(new Label("Nome"),0,1); g.add(tfNome,1,1);
        g.add(new Label("Fundador"),0,2); g.add(tfFundador,1,2);
        g.add(new Label("Data"),0,3); g.add(dpDataFundacao,1,3);
        g.add(new Label("País"),0,4); g.add(tfPais,1,4);

        v.getChildren().add(g);
        return v;
    }

    private HBox criarBotoes(Stage stage){

        HBox h = new HBox(20);
        h.setAlignment(Pos.CENTER_RIGHT);
        h.setPadding(new Insets(10));
        h.setStyle("-fx-background-color:#4A4C4F;");
        h.setPrefHeight(70); // ✅ ESSENCIAL

        Button salvar = new Button();
        salvar.setGraphic(new ImageView(new Image(getClass().getResourceAsStream("/imagens/save32.png"))));

        salvar.setOnAction(e -> {

            Estudio est = new Estudio();

            est.setNome(tfNome.getText());
            est.setFundador(tfFundador.getText());
            est.setPaisOrigem(tfPais.getText());
            est.setDataFundacao(dpDataFundacao.getValue());

            EstudioRepository repo = new EstudioRepository();

            if(tfId.getText().equals("")){
                repo.salvar(est);

                Alert c = new Alert(Alert.AlertType.CONFIRMATION);
                c.setHeaderText("Estudio cadastrado!");
                c.setContentText("Deseja cadastrar outro?");
                Optional<ButtonType> r = c.showAndWait();

                if(r.isPresent() && r.get()==ButtonType.OK){
                    limpar();
                } else {
                    stage.close();
                }
            } else {
                est.setId(Integer.parseInt(tfId.getText()));
                repo.editar(est);
                stage.close();
            }
        });

        Button cancelar = new Button();
        cancelar.setGraphic(new ImageView(new Image(getClass().getResourceAsStream("/imagens/cancel32.png"))));
        cancelar.setOnAction(e -> stage.close());

        h.getChildren().addAll(salvar, cancelar);

        return h;
    }

    private void limpar(){
        tfId.clear();
        tfNome.clear();
        tfFundador.clear();
        tfPais.clear();
        dpDataFundacao.setValue(LocalDate.now());
    }
}