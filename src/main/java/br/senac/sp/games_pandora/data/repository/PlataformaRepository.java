package br.senac.sp.games_pandora.data.repository;

import br.senac.sp.games_pandora.data.ConexaoSQLite;
import br.senac.sp.games_pandora.model.Plataforma;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.time.LocalDate;

public class PlataformaRepository {

    public ObservableList<Plataforma> getPlataformas(){

        String sql = "SELECT * FROM tb_plataformas";

        ObservableList<Plataforma> lista = FXCollections.observableArrayList();

        try {
            PreparedStatement stm = ConexaoSQLite.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            while (rs.next()){

                Plataforma p = new Plataforma();

                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setFabricante(rs.getString("fabricante"));

                String data = rs.getString("ano_lancamento");

                if (data != null && !data.isEmpty()){
                    p.setDataLancamento(LocalDate.of(Integer.parseInt(data), 1, 1));
                }

                lista.add(p);
            }

            ConexaoSQLite.fecharConexao();
            return lista;

        } catch (SQLException e){
            e.printStackTrace();
            return FXCollections.observableArrayList();
        }
    }

    public void salvar(Plataforma p){

        String sql = "INSERT INTO tb_plataformas (nome, fabricante, ano_lancamento) VALUES (?, ?, ?)";

        try {
            PreparedStatement stm = ConexaoSQLite.getConexao().prepareStatement(sql);

            stm.setString(1, p.getNome());
            stm.setString(2, p.getFabricante());
            stm.setString(3, p.getDataLancamento().getYear()+"");

            stm.executeUpdate();
            ConexaoSQLite.fecharConexao();

        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void editar(Plataforma p){

        String sql = "UPDATE tb_plataformas SET nome=?, fabricante=?, ano_lancamento=? WHERE id=?";

        try {
            PreparedStatement stm = ConexaoSQLite.getConexao().prepareStatement(sql);

            stm.setString(1, p.getNome());
            stm.setString(2, p.getFabricante());
            stm.setString(3, p.getDataLancamento().getYear()+"");
            stm.setInt(4, p.getId());

            stm.executeUpdate();
            ConexaoSQLite.fecharConexao();

        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public int excluir(int id){

        String sql = "DELETE FROM tb_plataformas WHERE id=?";

        try {
            PreparedStatement stm = ConexaoSQLite.getConexao().prepareStatement(sql);

            stm.setInt(1, id);
            int result = stm.executeUpdate();

            ConexaoSQLite.fecharConexao();
            return result;

        } catch (SQLException e){
            e.printStackTrace();
            return 0;
        }
    }
}