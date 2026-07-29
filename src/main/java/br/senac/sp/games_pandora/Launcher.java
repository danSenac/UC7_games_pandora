package br.senac.sp.games_pandora;

import br.senac.sp.games_pandora.data.repository.JogoRepository;
import br.senac.sp.games_pandora.model.Jogo;
import javafx.application.Application;

import java.time.LocalDate;

public class Launcher {
    public static void main(String[] args) {

        Application.launch(TelaPrincipal.class, args);
    }
}
//import br.senac.sp.games_pandora.data.repository.JogoRepository;
//import br.senac.sp.games_pandora.model.Jogo;
//import javafx.application.Application;

//import java.time.LocalDate;
//
//public class Launcher {
//    public static void main(String[] args) {
//        //Application.launch(TelaPrincipal.class, args);
//
//
//        Jogo jogo = new Jogo(0,"Teste","teste plataform");
//        jogo.setEstudio("Estudio Teste");
//        jogo.setCategoria("category");
//        jogo.setPreco(9.99);
//        jogo.setDataLancamento(LocalDate.now());
//        jogo.setFinalizado(true);
//
//        JogoRepository repository = new JogoRepository();
//        repository.salvar(jogo);
//    }
//}

