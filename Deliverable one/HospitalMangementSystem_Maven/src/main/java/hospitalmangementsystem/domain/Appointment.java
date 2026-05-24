package hospitalmangementsystem.domain;

public class Appointment {
    private String status;
    private final String appointmentId;
    private final String patientId;
    private final String startTime;

    public Appointment(String appointmentId, String patientId, String startTime, String status) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.startTime = startTime;
        this.status = status;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStartTime() {
        return startTime;
    }

    /**
     * Returns the type of appointment.
     * To be overridden by subclasses for Factory Method pattern.
     * @return appointment type identifier
     */
    public String getType() {
        return "GENERIC";
    }

    /**
     * Returns the duration in minutes for this appointment type.
     * To be overridden by subclasses for Factory Method pattern.
     * @return duration in minutes
     */
    public int getDurationMinutes() {
        return 30; // default duration
    }
}
