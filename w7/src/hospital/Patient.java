package hospital;

/**
 * Patient class extends Person.
 */

public class Patient extends Person {
	
    private String patientID;

    public Patient(String personID, String patientID, String name, int age, String gender, String address, String contactDetails) {
        super(personID, name, age, gender, address, contactDetails);
        this.patientID = patientID;
        
    }

    public Appointment bookAppointment(Doctor doctor, String date, String time) {
        String appointmentID = "APT-001";
        return new Appointment(appointmentID, date, time, this, doctor);
    }

    public String getPatientID() {
        return patientID;
        
    }

}

