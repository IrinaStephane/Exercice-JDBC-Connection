package exo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestRequete {

    public static void tester() {
        try (Connection connexion = ConnexionPostgres.getConnexion()) {

            String sql = "SELECT 'Bonjour PostgreSQL !'";
            Statement requete = connexion.createStatement();
            ResultSet resultat = requete.executeQuery(sql);

            if (resultat.next()) {
                System.out.println(resultat.getString(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
