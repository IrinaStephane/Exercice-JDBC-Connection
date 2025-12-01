package exo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionPostgres {

    public static Connection getConnexion() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/exercicejdcb";
        String utilisateur = "postgres";
        String motDePasse = "irina";

        return DriverManager.getConnection(url, utilisateur, motDePasse);
    }
}
