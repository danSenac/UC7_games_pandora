package br.senac.sp.games_pandora.data.repository;

import br.senac.sp.games_pandora.data.ConexaoSQLite;
import br.senac.sp.games_pandora.model.Jogo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class JogoRepository {

    public ObservableList<Jogo> getJogos(){

        String sql = "SELECT * FROM tb_games";

        ObservableList<Jogo> listaJogos = FXCollections.observableArrayList();

        try {
            PreparedStatement stm = ConexaoSQLite.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            while (rs.next()){
                Jogo jogo = new Jogo();

                jogo.setId(rs.getInt("id"));
                jogo.setTitulo(rs.getString("titulo"));
                jogo.setCategoria(rs.getString("categoria"));
                jogo.setPreco(rs.getDouble("preco"));
                jogo.setDataLancamento(LocalDate.parse(rs.getString("data_lancamento")));
                jogo.setFinalizado(rs.getInt("finalizado") == 1);
                jogo.setIdEstudio(rs.getInt("id_estudio"));
                jogo.setIdPlataforma(rs.getInt("id_plataforma"));

                listaJogos.add(jogo);
            }

            ConexaoSQLite.fecharConexao();
            return listaJogos;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void salvar(Jogo jogo){

        String sql = "INSERT INTO tb_games (titulo, categoria, preco, data_lancamento, finalizado, id_estudio, id_plataforma) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement stm = ConexaoSQLite.getConexao().prepareStatement(sql);

            stm.setString(1, jogo.getTitulo());
            stm.setString(2, jogo.getCategoria());
            stm.setDouble(3, jogo.getPreco());
            stm.setString(4, jogo.getDataLancamento().toString());
            stm.setInt(5, jogo.isFinalizado() ? 1 : 0);
            stm.setInt(6, jogo.getIdEstudio());
            stm.setInt(7, jogo.getIdPlataforma());

            stm.executeUpdate();

            ConexaoSQLite.fecharConexao();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void editar(Jogo jogo) {

        String sql = "UPDATE tb_games SET titulo=?, categoria=?, preco=?, data_lancamento=?, finalizado=?, id_estudio=?, id_plataforma=? WHERE id=?";

        try {
            PreparedStatement stm = ConexaoSQLite.getConexao().prepareStatement(sql);

            stm.setString(1, jogo.getTitulo());
            stm.setString(2, jogo.getCategoria());
            stm.setDouble(3, jogo.getPreco());
            stm.setString(4, jogo.getDataLancamento().toString());
            stm.setInt(5, jogo.isFinalizado() ? 1 : 0);
            stm.setInt(6, jogo.getIdEstudio());
            stm.setInt(7, jogo.getIdPlataforma());
            stm.setInt(8, jogo.getId());

            stm.executeUpdate();
            ConexaoSQLite.fecharConexao();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int excluir(int id){

        String sql = "DELETE FROM tb_games WHERE id = ?";

        try {
            PreparedStatement stm = ConexaoSQLite.getConexao().prepareStatement(sql);

            stm.setInt(1, id);

            int resultado = stm.executeUpdate();

            ConexaoSQLite.fecharConexao();
            return resultado;

        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
}