package supplygate_backend.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import io.github.cdimascio.dotenv.Dotenv;


public class ConnectionDB {
   private static final Dotenv env = Dotenv.configure().directory("./.env").load();
   private static final String URL = env.get("URL");
   private static final String USER = env.get("USER");
   private static final String PASSWORD = env.get("PASSWORD");

   public static Connection connect() {
      try {
         return DriverManager.getConnection(URL, USER, PASSWORD);
      } catch (SQLException e) {
         e.printStackTrace();
         throw new RuntimeException("Erro ao conectar ao banco de dados", e);
      }
   }
}
