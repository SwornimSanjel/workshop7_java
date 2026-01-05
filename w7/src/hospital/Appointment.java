package hospital;

/**
 * Appointment class between a patient and doctor.
 */

public class Appointment {
    private String appointmentID;
    private String appointmentDate;
    private String appointmentTime;
    private boolean cancelled;

    private Patient patient;
    private Doctor doctor;
    private Treatment treatment;

    public Appointment(String appointmentID, String appointmentDate, String appointmentTime, Patient patient, Doctor doctor) {
        this.appointmentID = appointmentID;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.patient = patient;
        this.doctor = doctor;
        this.cancelled = false;
    }

    public void rescheduleAppointment(String newDate, String newTime) {
    	
        if (!cancelled) {
            this.appointmentDate = newDate;
            this.appointmentTime = newTime;
            
        }
        
    }

    public void cancelAppointment() {
        this.cancelled = true;
    }

    public String viewAppointmentDetails() {
        String t;
        
        if (treatment == null) {
            t = "None";
        } else {
            t = treatment.viewTreatmentDetails();
        }

        return "AppointmentID: " + appointmentID + ", Date: " + appointmentDate + ", Time: " + appointmentTime +
                ", Cancelled: " + cancelled + ", Patient: " + patient.getName() + ", Doctor: " + doctor.getName() +
                ", Treatment: " + t;
    	}

    public void setTreatment(Treatment treatment) {
        if (!cancelled) {
            this.treatment = treatment;
        }
    }
}
