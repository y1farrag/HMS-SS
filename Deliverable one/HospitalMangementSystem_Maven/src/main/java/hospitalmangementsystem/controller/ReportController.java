package hospitalmangementsystem.controller;

import hospitalmangementsystem.patterns.abstractfactory.*;

/**
 * Controller for generating reports using Abstract Factory pattern.
 * Demonstrates ReportAbstractFactory Case #1.
 *
 * The controller depends only on abstract ReportFactory and products,
 * allowing the same report logic to output PDF, CSV, or HTML simply by
 * swapping the factory at construction time.
 */
public class ReportController {
    private final ReportFactory factory;

    public ReportController(ReportFactory factory) {
        if (factory == null) {
            throw new IllegalArgumentException("ReportFactory is required");
        }
        this.factory = factory;
    }

    /**
     * Generates a patient registration report.
     * Uses the factory to create all report components.
     */
    public byte[] generatePatientReport(String patientId, String patientName, String registrationDate) {
        ReportHeader header = factory.createReportHeader("Patient Registration Report");
        ReportDocument document = factory.createReportDocument();
        ReportFooter footer = factory.createReportFooter(1);

        // Build report content using factory-created components
        String content = String.format(
            "Patient ID: %s%nName: %s%nRegistration Date: %s",
            patientId, patientName, registrationDate
        );
        document.addSection("Patient Details", content);

        // Generate output
        return buildOutput(header, document, footer);
    }

    /**
     * Generates an appointment summary report.
     */
    public byte[] generateAppointmentReport(String appointmentId, String patientId,
                                            String date, String status) {
        ReportHeader header = factory.createReportHeader("Appointment Summary");
        ReportDocument document = factory.createReportDocument();
        ReportFooter footer = factory.createReportFooter(1);

        String content = String.format(
            "Appointment ID: %s%nPatient ID: %s%nDate/Time: %s%nStatus: %s",
            appointmentId, patientId, date, status
        );
        document.addSection("Appointment Details", content);

        return buildOutput(header, document, footer);
    }

    /**
     * Generates a report with chart visualization.
     */
    public byte[] generateStatisticsReport(double[] patientStats, double[] appointmentStats) {
        ReportHeader header = factory.createReportHeader("Hospital Statistics");
        ReportDocument document = factory.createReportDocument();
        ReportFooter footer = factory.createReportFooter(1);
        ChartComponent chart = factory.createChart(patientStats);

        document.addSection("Patient Statistics", chart.render());
        document.addSection("Raw Data", formatData(patientStats));

        return buildOutput(header, document, footer);
    }

    /**
     * Helper method to combine all report components.
     */
    private byte[] buildOutput(ReportHeader header, ReportDocument document, ReportFooter footer) {
        byte[] docBytes = document.generate();
        String fullReport = header.render() + "\n" +
                           new String(docBytes) + "\n" +
                           footer.render();
        return fullReport.getBytes();
    }

    private String formatData(double[] data) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            sb.append(String.format("Data point %d: %.2f%n", i, data[i]));
        }
        return sb.toString();
    }

    /**
     * Returns the content type based on factory type.
     */
    public String getContentType() {
        ReportDocument doc = factory.createReportDocument();
        return doc.getContentType();
    }
}
