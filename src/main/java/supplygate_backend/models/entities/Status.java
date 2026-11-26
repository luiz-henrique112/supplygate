package supplygate_backend.models.entities;

public enum Status {
      OPEN("OPEN"),
      IN_PROGRESS("IN_PROGRESS"),
      COMPLETED("COMPLETED"),
      CANCELLED("CANCELLED");

      private final String status;

      Status(String status) {
         this.status = status;
      }

      public String getStatus() {
         return this.status;
      }
}
