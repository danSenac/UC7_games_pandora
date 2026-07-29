package br.senac.sp.games_pandora.ui.jogos;

import br.senac.sp.games_pandora.data.repository.EstudioRepository;
import br.senac.sp.games_pandora.data.repository.JogoRepository;
import br.senac.sp.games_pandora.data.repository.PlataformaRepository;
import br.senac.sp.games_pandora.model.Estudio;
import br.senac.sp.games_pandora.model.Jogo;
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

public class TelaJogo {

    private TextField tfId = new TextField();
    private TextField tfTitulo = new TextField();
    private TextField tfValor = new TextField();

    private ComboBox<String> comboCategoria = new ComboBox<>();
    private ComboBox<Plataforma> comboPlataforma = new ComboBox<>();
    private ComboBox<Estudio> comboEstudio = new ComboBox<>();

    private DatePicker dpDataLancamento = new DatePicker();
    private CheckBox cbFinalizado = new CheckBox("Finalizado");

    private Jogo jogoAtual;

    public TelaJogo(Jogo jogo){
        this.jogoAtual = jogo;
    }

    public TelaJogo(){}

    public void criarTela(Stage stagePai){

        Stage stage = new Stage();
        stage.initOwner(stagePai);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Cadastro de Jogo");

        BorderPane raiz = new BorderPane();

        raiz.setTop(criarPainelTitulo());
        raiz.setCenter(criarFormulario());
        raiz.setBottom(criarPainelBotoes(stage));

        stage.setScene(new Scene(raiz, 500, 500));
        stage.setResizable(false);
        stage.showAndWait();
    }

    private HBox criarPainelTitulo(){

        HBox h = new HBox(20);
        h.setPadding(new Insets(20));
        h.setStyle("-fx-background-color:#4A4C4F;");
        h.setAlignment(Pos.CENTER_LEFT);

        ImageView iv = new ImageView(new Image(getClass().getResourceAsStream("/imagens/icons/plus-solid.png")));
        iv.setFitWidth(40);
        iv.setFitHeight(40);

        Label lbl = new Label("Cadastro de Jogos");

        h.getChildren().addAll(iv, lbl);
        return h;
    }

    private VBox criarFormulario(){

        PlataformaRepository plRepo = new PlataformaRepository();
        EstudioRepository estRepo = new EstudioRepository();

        comboPlataforma.setItems(plRepo.getPlataformas());
        comboEstudio.setItems(estRepo.getEstudios());

        comboCategoria.getItems().addAll("Jogo", "Ação", "Aventura", "RPG");
        comboCategoria.setValue("Jogo");

        comboPlataforma.setCellFactory(lv -> new ListCell<Plataforma>() {
            protected void updateItem(Plataforma item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getNome());
            }
        });

        comboPlataforma.setButtonCell(new ListCell<Plataforma>() {
            protected void updateItem(Plataforma item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getNome());
            }
        });

        comboEstudio.setCellFactory(lv -> new ListCell<Estudio>() {
            protected void updateItem(Estudio item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getNome());
            }
        });

        comboEstudio.setButtonCell(new ListCell<Estudio>() {
            protected void updateItem(Estudio item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getNome());
            }
        });

        VBox v = new VBox();
        v.setPadding(new Insets(50));

        GridPane g = new GridPane(6,6);

        tfId.setDisable(true);

        g.add(new Label("ID"),0,0); g.add(tfId,1,0);
        g.add(new Label("Título"),0,1); g.add(tfTitulo,1,1);
        g.add(new Label("Categoria"),0,2); g.add(comboCategoria,1,2);
        g.add(new Label("Plataforma"),0,3); g.add(comboPlataforma,1,3);
        g.add(new Label("Estudio"),0,4); g.add(comboEstudio,1,4);
        g.add(new Label("Valor"),0,5); g.add(tfValor,1,5);
        g.add(new Label("Data"),0,6); g.add(dpDataLancamento,1,6);
        g.add(cbFinalizado,1,7);

        v.getChildren().add(g);

        if (jogoAtual != null){

            tfId.setText(String.valueOf(jogoAtual.getId()));
            tfTitulo.setText(jogoAtual.getTitulo());
            tfValor.setText(String.valueOf(jogoAtual.getPreco()));
            dpDataLancamento.setValue(jogoAtual.getDataLancamento());
            cbFinalizado.setSelected(jogoAtual.isFinalizado());
            comboCategoria.setValue(jogoAtual.getCategoria());

            for (Plataforma p : comboPlataforma.getItems()){
                if (p.getId() == jogoAtual.getIdPlataforma()){
                    comboPlataforma.setValue(p);
                    break;
                }
            }

            for (Estudio e : comboEstudio.getItems()){
                if (e.getId() == jogoAtual.getIdEstudio()){
                    comboEstudio.setValue(e);
                    break;
                }
            }
        }

        return v;
    }

    private HBox criarPainelBotoes(Stage stage){

        HBox h = new HBox(20);
        h.setAlignment(Pos.CENTER_RIGHT);
        h.setPadding(new Insets(10));
        h.setStyle("-fx-background-color:#4A4C4F;");

        Button salvar = new Button();
        salvar.setGraphic(new ImageView(new Image(getClass().getResourceAsStream("/imagens/save32.png"))));

        salvar.setOnAction(e -> {

            if (tfTitulo.getText().isEmpty() ||
                    comboCategoria.getValue() == null ||
                    comboPlataforma.getValue() == null ||
                    comboEstudio.getValue() == null ||
                    tfValor.getText().isEmpty() ||
                    dpDataLancamento.getValue() == null){

                new Alert(Alert.AlertType.WARNING, "Preencha todos os campos.").showAndWait();
                return;
            }

            Jogo j = new Jogo();

            j.setTitulo(tfTitulo.getText());
            j.setCategoria(comboCategoria.getValue());
            j.setDataLancamento(dpDataLancamento.getValue());
            j.setFinalizado(cbFinalizado.isSelected());

            try{
                j.setPreco(Double.parseDouble(tfValor.getText().replace(",", ".")));
            } catch(Exception ex){
                new Alert(Alert.AlertType.ERROR, "Valor inválido").showAndWait();
                return;
            }

            j.setIdPlataforma(comboPlataforma.getValue().getId());
            j.setIdEstudio(comboEstudio.getValue().getId());

            JogoRepository repo = new JogoRepository();

            if (tfId.getText().equals("")){
                repo.salvar(j);

                Alert c = new Alert(Alert.AlertType.CONFIRMATION);
                c.setHeaderText("Jogo cadastrado!");
                Optional<ButtonType> r = c.showAndWait();

                if(r.isPresent() && r.get()==ButtonType.OK){
                    limpar();
                } else stage.close();

            } else {
                j.setId(Integer.parseInt(tfId.getText()));
                repo.editar(j);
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
        tfTitulo.clear();
        tfValor.clear();
        comboCategoria.setValue("Jogo");
        comboPlataforma.setValue(null);
        comboEstudio.setValue(null);
        dpDataLancamento.setValue(LocalDate.now());
        cbFinalizado.setSelected(false);
    }
}