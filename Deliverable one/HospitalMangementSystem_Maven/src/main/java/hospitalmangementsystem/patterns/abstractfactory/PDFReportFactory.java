package hospitalmangementsystem.patterns.abstractfactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete Factory: PDF Report Family.
 * Creates PDF-compatible report components.
 */
public class PDFReportFactory implements ReportFactory {
    @Override
    public ReportDocument createReportDocument() {
        return new PDFReportDocument();
    }

    @Override
    public ReportHeader createReportHeader(String title) {
        return new PDFReportHeader(title);
    }

    @Override
    public ReportFooter createReportFooter(int pageNum) {
        return new PDFReportFooter(pageNum);
    }

    @Override
    public ChartComponent createChart(double[] data) {
        return new PDFChartComponent(data);
    }

    // ===== PDF Product Family implementations =====

    private static class PDFReportDocument implements ReportDocument {
        private final List<String> sections = new ArrayList<>();

        @Override
        public void addSection(String title, String content) {
            sections.add("## " + title + "\n" + content);
        }

        @Override
        public byte[] generate() {
            StringBuilder pdf = new StringBuilder();
            pdf.append("%PDF-1.4 (simulated)\n");
            pdf.append("1 0 obj << /Type /Catalog /Pages 2 0 R >> endobj\n");
            pdf.append("2 0 obj << /Type /Pages /Kids [3 0 R] /Count 1 >> endobj\n");
            pdf.append("3 0 obj << /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Contents 4 0 R >> endobj\n");
            pdf.append("4 0 obj << /Length 0 >> stream\n");
            for (String section : sections) {
                pdf.append(section).append("\n");
            }
            pdf.append("endstream endobj\n");
            pdf.append("xref\ntrailer << /Size 5 /Root 1 0 R >>\n%%EOF");
            return pdf.toString().getBytes();
        }

        @Override
        public String getContentType() {
            return "application/pdf";
        }
    }

    private static class PDFReportHeader implements ReportHeader {
        private String title;

        public PDFReportHeader(String title) {
            this.title = title;
        }

        @Override
        public void setTitle(String title) {
            this.title = title;
        }

        @Override
        public String render() {
            return "<HEADER> " + (title != null ? title : "Report") + " </HEADER>";
        }
    }

    private static class PDFReportFooter implements ReportFooter {
        private int pageNumber;

        public PDFReportFooter(int pageNumber) {
            this.pageNumber = pageNumber;
        }

        @Override
        public void setPageNumber(int n) {
            this.pageNumber = n;
        }

        @Override
        public String render() {
            return "<FOOTER> Page " + pageNumber + " </FOOTER>";
        }
    }

    private static class PDFChartComponent implements ChartComponent {
        private double[] data;

        public PDFChartComponent(double[] data) {
            this.data = data;
        }

        @Override
        public void setData(double[] values) {
            this.data = values;
        }

        @Override
        public String render() {
            if (data == null || data.length == 0) {
                return "[PDF Chart: No data]";
            }
            StringBuilder chart = new StringBuilder("[PDF Chart: ");
            for (double val : data) {
                chart.append(String.format("%.1f ", val));
            }
            chart.append("]");
            return chart.toString();
        }
    }
}
