public class Vehicle extends Account implements Trackable {


        private String vehicleNumber;
        private String vehicleType;
        private String currentLocation;
        private String destination;

        public Vehicle() {
            this("V000", "Unknown", "0000000000",
                    "UNKNOWN", "Car", "Unknown", "Unknown");
        }

        public Vehicle(String id, String name, String phone,
                       String vehicleNumber, String vehicleType,
                       String currentLocation, String destination) {

            super(id, name, phone);

            this.vehicleNumber = vehicleNumber;
            this.vehicleType = vehicleType;
            this.currentLocation = currentLocation;
            this.destination = destination;
        }

        public String getVehicleNumber() {
            return vehicleNumber;
        }

        public void setVehicleNumber(String vehicleNumber) {
            this.vehicleNumber = vehicleNumber;
        }

        public String getVehicleType() {
            return vehicleType;
        }

        public void setVehicleType(String vehicleType) {
            this.vehicleType = vehicleType;
        }

        @Override
        public String getLocation() {
            return currentLocation;
        }

        @Override
        public void updateLocation(String location) {
            this.currentLocation = location;
        }

        public String getDestination() {
            return destination;
        }

        public void setDestination(String destination) {
            this.destination = destination;
        }

        // Method overloading
        public void setDestination(String destination, String estimatedTime) {
            this.destination = destination;
            System.out.println("Estimated Time: " + estimatedTime);
        }

        @Override
        public String describe() {
            return "Vehicle: " + vehicleNumber +
                    " | Type: " + vehicleType +
                    " | Location: " + currentLocation;
        }

        @Override
        public String toString() {
            return super.toString() +
                    "\nVehicle Number: " + vehicleNumber +
                    "\nVehicle Type: " + vehicleType +
                    "\nCurrent Location: " + currentLocation +
                    "\nDestination: " + destination;
        }
    }

