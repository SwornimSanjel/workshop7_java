package hospital;

/**
 * Treatment class for patient treatment details.
 */

public class Treatment {
    private String treatmentID;
    private String type;
    private String description;

    public Treatment(String treatmentID, String type, String description) {
        this.treatmentID = treatmentID;
        this.type = type;
        this.description = description;
    }

    public void updateDescription(String newDescription) {
        this.description = newDescription;
    }

    public String viewTreatmentDetails() {
        return "TreatmentID: " + treatmentID + ", Type: " + type + ", Description: " + description;
    }
    
}
