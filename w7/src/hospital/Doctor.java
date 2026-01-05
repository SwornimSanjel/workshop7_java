package hospital;

/**
 * Doctor class extends Person.
 */

public class Doctor extends Person {
    private String doctorID;
    private String department;

    public Doctor(String personID, String doctorID, String department, String name, int age, String gender, String address, String contactDetails) {
        
    	super(personID, name, age, gender, address, contactDetails);
        this.doctorID = doctorID;
        this.department = department;
    }

    public String seePatientDetails(Patient patient) {
        return patient.viewPersonalDetails() + ", PatientID: " + patient.getPatientID();
    }

    public void prescribeTreatment(Appointment appointment, Treatment treatment) {
        appointment.setTreatment(treatment);
    }
}
