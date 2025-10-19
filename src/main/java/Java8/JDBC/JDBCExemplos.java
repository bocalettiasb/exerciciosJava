package Java8.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCExemplos {

    // Mudanças do JDBC

    // Não existe mais suporte a JDBC-ODBC;
    // Class.forName("sun.jdbc.odbc.JdbcOdbcDriver"); Não existe mais
    //Connection con = DriverManager.getConnection("jdbc:odbc:MeuBanco"); Repare que aqui ele informava o odbc ao conectar no banco. Coisa que não se usa mais também

    // Agora tem que pegar o driver JDBC do proprio fornecedor do BD
    // Exemplo
    // Class.forName("com.mysql.jdbc.Driver").getInstance();
    // Connection con = DriverManager.getConnection("jdbc:mysql:MeuBanco");

}
