package utils;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Pool de conexões com o banco (HikariCP).
 * Um único pool é criado ao carregar a classe e reutilizado por toda a
 * aplicação: cada getConnection() empresta uma conexão do pool e o close()
 * (via try-with-resources) devolve a conexão em vez de fechá-la de verdade.
 */
public class Conexao {

    private static final HikariDataSource dataSource;

    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/tomcat_database");
        config.setUsername("root");
        config.setPassword(""); // ajuste conforme o seu MySQL
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
        config.setMaximumPoolSize(10);
        config.setPoolName("tomcatDbPool");
        // Não derruba a aplicação se o MySQL estiver fora no boot; conecta sob demanda.
        config.setInitializationFailTimeout(-1);
        dataSource = new HikariDataSource(config);
    }

    private Conexao() {
        // classe utilitária: não deve ser instanciada
    }

    /** Empresta uma conexão do pool. Feche-a com try-with-resources. */
    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
