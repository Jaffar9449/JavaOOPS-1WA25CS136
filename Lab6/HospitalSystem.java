import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
// Generic class: T1 = Patient ID, T2 = Doctor Assigned
class PatientRecord < T1, T2 > {
	private ArrayList < T1 > patientIDs = new ArrayList < > ();
	private ArrayList < T2 > doctors = new ArrayList < > ();
	// Store patient details
	void addRecord(T1 patientID, T2 doctorAssigned) {
		patientIDs.add(patientID);
		doctors.add(doctorAssigned);
	}
	// Display all stored records
	void displayRecord() {
		if(patientIDs.isEmpty()) {
			System.out.println("No records found.");
			return;
		}
		for(int i = 0; i < patientIDs.size(); i++) {
			System.out.println("Patient ID: " + patientIDs.get(i) + " | Doctor Assigned: " + doctors.get(i));
		}
	}
}
public class HospitalSystem {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		// Object 1: alphanumeric Patient ID, Doctor Name
		PatientRecord < String, String > alphaRecords = new PatientRecord < > ();
		// Object 2: numeric Patient ID (entered as String), Doctor Name
		PatientRecord < String, String > numRecords = new PatientRecord < > ();
		System.out.print("Enter number of alphanumeric patient records: ");
		int n1 = Integer.parseInt(br.readLine().trim());
		for(int i = 1; i <= n1; i++) {
			System.out.println("--- Record " + i + " ---");
			System.out.print("Enter alphanumeric Patient ID (e.g. P101): ");
			String id = br.readLine().trim();
			System.out.print("Enter Doctor Name: ");
			String doc = br.readLine().trim();
			alphaRecords.addRecord(id, doc);
		}
		System.out.print("\nEnter number of numeric patient records: ");
		int n2 = Integer.parseInt(br.readLine().trim());
		for(int i = 1; i <= n2; i++) {
			System.out.println("--- Record " + i + " ---");
			System.out.print("Enter numeric Patient ID: ");
			String id = br.readLine().trim();
			System.out.print("Enter Doctor Name: ");
			String doc = br.readLine().trim();
			numRecords.addRecord(id, doc);
		}
		System.out.println("\n===== Alphanumeric Patient Records =====");
		alphaRecords.displayRecord();
		System.out.println("\n===== Numeric Patient Records =====");
		numRecords.displayRecord();
	}
}
