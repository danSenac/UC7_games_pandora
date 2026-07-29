package br.senac.sp.games_pandora.data.repository;

import br.senac.sp.games_pandora.data.ConexaoSQLite;
import br.senac.sp.games_pandora.model.Estudio;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.time.LocalDate;

public class EstudioRepository {

    public ObservableList<Estudio> getEstudios(){

        String sql = "SELECT * FROM tb_estudios";

        ObservableList<Estudio> lista = FXCollections.observableArrayList();

        try {
            PreparedStatement stm = ConexaoSQLite.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            while (rs.next()){

                Estudio e = new Estudio();

                e.setId(rs.getInt("id"));
                e.setNome(rs.getString("nome"));
                e.setFundador(rs.getString("fundador"));
                e.setPaisOrigem(rs.getString("pais_origem"));

                String data = rs.getString("ano_fundacao");

                if (data != null && !data.isEmpty()){
                    e.setDataFundacao(LocalDate.of(Integer.parseInt(data), 1, 1));
                }

                lista.add(e);
            }

            ConexaoSQLite.fecharConexao();
            return lista;

        } catch (SQLException e){
            e.printStackTrace();
            return FXCollections.observableArrayList();
        }
    }

    public void salvar(Estudio e){

        String sql = "INSERT INTO tb_estudios (nome, fundador, pais_origem, ano_fundacao) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement stm = ConexaoSQLite.getConexao().prepareStatement(sql);

            stm.setString(1, e.getNome());
            stm.setString(2, e.getFundador());
            stm.setString(3, e.getPaisOrigem());
            stm.setString(4, e.getDataFundacao().getYear()+"");

            stm.executeUpdate();
            ConexaoSQLite.fecharConexao();

        } catch (SQLException erro){
            erro.printStackTrace();
        }
    }

    public void editar(Estudio e){

        String sql = "UPDATE tb_estudios SET nome=?, fundador=?, pais_origem=?, ano_fundacao=? WHERE id=?";

        try {
            PreparedStatement stm = ConexaoSQLite.getConexao().prepareStatement(sql);

            stm.setString(1, e.getNome());
            stm.setString(2, e.getFundador());
            stm.setString(3, e.getPaisOrigem());
            stm.setString(4, e.getDataFundacao().getYear()+"");
            stm.setInt(5, e.getId());

            stm.executeUpdate();
            ConexaoSQLite.fecharConexao();

        } catch (SQLException erro){
            erro.printStackTrace();
        }
    }

    public int excluir(int id){

        String sql = "DELETE FROM tb_estudios WHERE id=?";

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