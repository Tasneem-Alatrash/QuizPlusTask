import java.util.Date;

public class Main {
    public static void main(String[] args) {

    }
    enum PositionEnum { QA, BE, FE, HR }
    static class Employee{
        private Long id;
        private String firstName;
        private String lastName;
        private PositionEnum position ;
        private Date dateOfBirth;

        public Employee(Long id, String firstName, String lastName, PositionEnum position, Date dateOfBirth) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.position = position;
            this.dateOfBirth = dateOfBirth;
        }
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public PositionEnum getPosition() {
            return position;
        }

        public void setPosition(PositionEnum position) {
            this.position = position;
        }

        public Date getDateOfBirth() {
            return dateOfBirth;
        }

        public void setDateOfBirth(Date dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
        }
        @Override
        public String toString() {
            return firstName + " " + lastName;
        }

    }
    static class Card {
        private String id;
        private String fingerprint ;
        private Date expiryDate;
        public Card (String id , String fingerprint , Date expiryDate){
            this.id = id;
            this.fingerprint = fingerprint;
            this.expiryDate = expiryDate;
        }
        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getFingerprint() {
            return fingerprint;
        }

        public void setFingerprint(String fingerprint) {
            this.fingerprint = fingerprint;
        }

        public Date getExpiryDate() {
            return expiryDate;
        }

        public void setExpiryDate(Date expiryDate) {
            this.expiryDate = expiryDate;
        }



    }

}