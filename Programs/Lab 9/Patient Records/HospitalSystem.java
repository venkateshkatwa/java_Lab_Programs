// Reference adaptation from Java-main.zip. See SOURCE_AUDIT.md.
import java.io.*;

class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor Assigned: " + doctorAssigned);
    }
}

public class HospitalSystem {
    public static void main(String args[]) throws IOException {
        System.out.println("NAME : Venkatesh Katwa");
        System.out.println("USN : 1BM26CS436T");
        System.out.println();
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        PatientRecord<String, String> record1 =
            new PatientRecord<String, String>();

        System.out.println("Enter Alphanumeric Patient ID:");
        String alphaID = br.readLine();

        System.out.println("Enter Doctor Name:");
        String doctor1 = br.readLine();

        record1.addRecord(alphaID, doctor1);

        PatientRecord<String, String> record2 =
            new PatientRecord<String, String>();

        System.out.println("Enter Numeric Patient ID:");
        String numericID = br.readLine();

        System.out.println("Enter Doctor Name:");
        String doctor2 = br.readLine();

        record2.addRecord(numericID, doctor2);

        System.out.println("Patient Records");

        record1.displayRecord();
        System.out.println();

        record2.displayRecord();
    }
}
