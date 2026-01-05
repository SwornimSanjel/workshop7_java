package hospital;

/**
 * Demo class for Hospital system.
 */

public class HospitalDemo {
	
    public static void main(String[] args) {
    	
        Patient p = new Patient("P-001", "PAT-001", "Ram", 21, "Male", "Kathmandu", "9800000000");
        Doctor d = new Doctor("D-001", "DOC-001", "General", "Dr. Sita", 40, "Female", "Lalitpur", "9811111111");

        Appointment appt = p.bookAppointment(d, "2025-12-30", "10:30 AM");
        System.out.println(appt.viewAppointmentDetails());

        System.out.println(d.seePatientDetails(p));

        Treatment treatment = new Treatment("T-001", "Medication", "Paracetamol 500mg");
        d.prescribeTreatment(appt, treatment);

        System.out.println(appt.viewAppointmentDetails());

        appt.rescheduleAppointment("2026-01-02", "11:00 AM");
        System.out.println(appt.viewAppointmentDetails());

        appt.cancelAppointment();
        System.out.println(appt.viewAppointmentDetails());
        
    }
    
}


