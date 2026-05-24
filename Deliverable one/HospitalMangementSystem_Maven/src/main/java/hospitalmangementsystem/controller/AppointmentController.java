package hospitalmangementsystem.controller;

import hospitalmangementsystem.dao.AppointmentDAO;
import hospitalmangementsystem.domain.Appointment;
import hospitalmangementsystem.external.NotificationService;
import hospitalmangementsystem.patterns.factory.AppointmentFactory;

public class AppointmentController {
    private final AppointmentDAO appointmentDAO;
    private final NotificationService notificationService;
    private AppointmentFactory factory; // Factory Method pattern support

    public AppointmentController(AppointmentDAO appointmentDAO, NotificationService notificationService) {
        this.appointmentDAO = appointmentDAO;
        this.notificationService = notificationService;
    }

    /**
     * Sets the factory for creating appointments (Factory Method pattern).
     * @param factory the appointment factory to use
     */
    public void setAppointmentFactory(AppointmentFactory factory) {
        this.factory = factory;
    }

    /**
     * Schedules an appointment using the configured factory.
     * Demonstrates Factory Method pattern in action.
     */
    public Appointment scheduleAppointment(String appointmentId, String patientId, String startTime) {
        if (factory == null) {
            throw new IllegalStateException("AppointmentFactory not set. Call setAppointmentFactory() first.");
        }
        Appointment appointment = factory.bookAppointment(appointmentId, patientId, startTime);
        appointmentDAO.save(patientId, appointment);
        notificationService.sendConfirmation("Appointment scheduled: " + appointment.getType() +
                " (Duration: " + appointment.getDurationMinutes() + " mins)");
        return appointment;
    }

    public Appointment[] listUpcomingAppointments(String patientNationalId) {
        if (patientNationalId == null || patientNationalId.trim().isEmpty()) {
            return new Appointment[0];
        }
        return appointmentDAO.findUpcomingByPatientNationalId(patientNationalId.trim());
    }

    public String cancelAppointment(String appointmentId) {
        if (appointmentId == null || appointmentId.trim().isEmpty()) {
            return "ERROR: Appointment ID is required.";
        }

        Appointment appointment = appointmentDAO.findById(appointmentId.trim());
        if (appointment == null) {
            return "ERROR: Appointment not found.";
        }

        if ("CANCELLED".equalsIgnoreCase(appointment.getStatus())) {
            return "ERROR: Appointment already cancelled.";
        }

        appointmentDAO.updateStatus(appointment.getAppointmentId(), "CANCELLED");
        notificationService.sendCancellation(
                "Appointment cancelled: startTime=" + appointment.getStartTime() + " (appointmentId=" + appointment.getAppointmentId() + ")"
        );

        return "SUCCESS: Appointment cancelled (appointmentId=" + appointment.getAppointmentId() + ")";
    }
}
