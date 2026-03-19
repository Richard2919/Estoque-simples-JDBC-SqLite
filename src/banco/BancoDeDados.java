package banco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class BancoDeDados {
    private static final String URL = "jdbc:sqlite:inventario.db";

    public static Connection getConexao() throws SQLException {
        Connection conn = DriverManager.getConnection(URL);

        try (Statement stmt = conn.createStatement()){
            stmt.execute("PRAGMA foreign_keys = ON;");
        }
        return conn;
    }

    public static void inicializarBanco(){
        String sqlProdutos = "CREATE TABLE IF NOT EXISTS produtos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT NOT NULL, " +
                "preco REAL NOT NULL, " +
                "quantidade_estoque INTEGER NOT NULL);";

        try (Connection conn = getConexao(); Statement stmt  = conn.createStatement()){
            stmt.execute(sqlProdutos);
            System.out.println("Banco iniciado com sucesso");
        }catch (SQLException e){
            System.out.println("Erro ao iniciar o banco de dados" + e.getMessage());
        }
    }
}




