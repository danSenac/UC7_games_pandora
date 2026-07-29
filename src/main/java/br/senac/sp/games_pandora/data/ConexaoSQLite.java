package br.senac.sp.games_pandora.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoSQLite {
    private static Connection conexao;

    // Criando conexão
    public static Connection getConexao(){

        // String de conexão - URL do Banco de dados
        String url = "jdbc:sqlite:/C://Users//daniel.lsantos3/banco_de_dados/db_games.db";

        try {
            conexao = DriverManager.getConnection(url);
            System.out.println("Conexão com Sucesso"); // adicionado do arquivo 1
            return conexao;
        } catch (SQLException error) {
            System.out.println("Ocorreu um erro durante a conexão com o banco."); // atualizado
            error.printStackTrace();
            return null;
        }
    }


    public static void fecharConexao(){
        try {
            if (!conexao.isClosed()) {
                conexao.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}