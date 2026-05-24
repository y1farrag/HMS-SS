package hospitalmangementsystem.patterns.abstractfactory;

/**
 * Abstract Factory for creating families of related report components.
 * Part of Abstract Factory Pattern Case #1: ReportAbstractFactory.
 *
 * Why this pattern is used:
 *   Report generation requires multiple cooperating components (document,
 *   header, footer, chart) that must be format-consistent. Abstract Factory
 *   ensures a PDF factory only produces PDF-compatible parts, CSV factory
 *   only CSV-compatible parts, etc. This prevents mixing incompatible formats
 *   and allows the same report logic to output different formats simply by
 *   swapping the factory at runtime.
 */
public interface ReportFactory {
    ReportDocument createReportDocument();
    ReportHeader createReportHeader(String title);
    ReportFooter createReportFooter(int pageNum);
    ChartComponent createChart(double[] data);
}
