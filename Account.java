 abstract public class Account {
     private String id;
     private String name;
     private String phone;

     public Account() {
         this("UNKNOWN", "Unknown", "0000000000");
     }


     public Account(String id, String name, String phone) {
         this.id = id;
         this.name = name;
         this.phone = phone;
     }

     public String getId() {
         return id;
     }

     public void setId(String id) {
         this.id = id;
     }

     public String getName() {
         return name;
     }

     public void setName(String name) {
         this.name = name;
     }

     public String getPhone() {
         return phone;
     }

     public void setPhone(String phone) {
         this.phone = phone;
     }

     public abstract String describe();

     @Override
     public String toString() {
         return "ID: " + id +
                 "\nName: " + name +
                 "\nPhone: " + phone;
     }
}
