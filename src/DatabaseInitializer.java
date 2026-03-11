import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void createTables() throws SQLException {
        Connection connection=DBConnection.getConnecton();
        String createpatient="CREATE TABLE IF NOT EXISTS patients(" +
                "id SERIAL PRIMARY KEY ,"+
                "First_Name VARCHAR(40),"+
                "Last_Name VARCHAR(30),"+
                "Date_OF_Birth DATE,"+
                "Gender vARCHAR(10),"+
                "Phone_Number VARCHAR(30),"+
                "Email VARCHAR(20) UNIQUE,"+
                "Created_at DATE "+")";
        Statement statement1=connection.createStatement();
        statement1.executeUpdate(createpatient);
        //connection.close();
        String createDoctors="CREATE TABLE IF NOT EXISTS doctors (" +
                "id SERIAL PRIMARY KEY,"+
                "First_Name VARCHAR(30),"+
                "Last_Name VARCHAR(30),"+
                "Speciality VARCHAR(30),"+
                "Email VARCHAR(20) UNIQUE,"+
                "Phone_Number VARCHAR(30),"+
                "Created_at DATE "+")";
        Statement statement=connection.createStatement();
        statement.executeUpdate(createDoctors);
        System.out.println("doctor table created successfully");
        //connection.close();


        String createtableAppo="CREATE TABLE IF NOT EXISTS appointments(" +
                "id SERIAL PRIMARY KEY, "+
                "Doctor_id int,"+
                "Patient_id int,"+
                "AppointmentDate DATE,"+
                "status VARCHAR(20) CHECK (status IN ('pending','completed','cancelled')), " +
                "Created_at TIMESTAMP,"+
                "FOREIGN KEY(Doctor_id) REFERENCES doctors(id),"+
                "FOREIGN KEY(Patient_id) REFERENCES patients(id)"+")";
        Statement statement2=connection.createStatement();
        statement2.executeUpdate(createtableAppo);
String createMedical="CREATE TABLE IF NOT EXISTS medicalReport(" +
        "id SERIAL PRIMARY KEY,"+
        "Patient_id int,"+
        "FOREIGN KEY(Patient_id) REFERENCES patients(id),"+
        "Diagnosis TEXT,"+
        "Treatment TEXT,"+
        "Doctor_id int,"+
        "FOREIGN KEY(Doctor_id) REFERENCES doctors(id)"+")";
Statement statement3=connection.createStatement();
statement3.executeUpdate(createMedical);
String createdoctorPatient="CREATE TABLE doctor_patient (" +
        "doctor_id INT," +
        "patient_id INT," +
        " PRIMARY KEY (doctor_id, patient_id)," +
        "FOREIGN KEY (doctor_id) REFERENCES doctors(id)," +
        "FOREIGN KEY (patient_id) REFERENCES patients(id)" + ")";
Statement statement4=connection.createStatement();
statement4.executeUpdate(createdoctorPatient);
connection.close();
    }
}
