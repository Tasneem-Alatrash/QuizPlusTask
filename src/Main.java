import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1L, "Ali",   "Yousef",  PositionEnum.QA, new Date()),
                new Employee(2L, "Sara",  "Khaled",  PositionEnum.BE, new Date()),
                new Employee(3L, "Omar",  "Nabil",   PositionEnum.FE, new Date()),
                new Employee(4L, "Lina",  "Fadi",    PositionEnum.BE, new Date()),
                new Employee(5L, "Nour",  "Sami",    PositionEnum.HR, new Date())
        );


        String Ids = employees.stream()
                .map(emp -> emp.getId().toString())
                .collect(Collectors.joining(","));
        System.out.println(Ids);

        Map<Long, Employee> employeeMap = employees.stream().
                collect(Collectors.toMap(
                        emp -> emp.getId(),
                        emp -> emp
                ));
        System.out.println(employeeMap);

        Map<PositionEnum , List<Employee>> position = employees.stream()
                .collect(Collectors.groupingBy(emp -> emp.getPosition()));
        System.out.println(position);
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