package supplygate_backend.repository;

public class TestConnection {
	 public static void main(String[] args) {
		  try (var conn = ConnectionDB.connect()) {
				System.out.println("Conectado com sucesso!");
		  } catch (Exception e) {
				e.printStackTrace();
		  }
	 }
}
