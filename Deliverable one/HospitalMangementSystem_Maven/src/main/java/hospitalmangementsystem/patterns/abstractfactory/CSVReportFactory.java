package hospitalmangementsystem.patterns.abstractfactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete Factory: CSV Report Family.
 * Creates CSV-compatible report components.
 */
public class CSVReportFactory implements ReportFactory {
    @Override
    public ReportDocument createReportDocument() {
        return new CSVReportDocument();
    }

    @Override
    public ReportHeader createReportHeader(String title) {
        return new CSVReportHeader(title);
    }

    @Override
    public ReportFooter createReportFooter(int pageNum) {
        return new CSVReportFooter(pageNum);
    }

    @Override
    public ChartComponent createChart(double[] data) {
        return new CSVChartComponent(data);
    }

    // ===== CSV Product Family implementations =====

    private static class CSVReportDocument implements ReportDocument {
        private final List<String[]> rows = new ArrayList<>();

        @Override
        public void addSection(String title, String content) {
            rows.add(new String[]{title, content.replace(",", ";")});
        }

        @Override
        public byte[] generate() {
            StringBuilder csv = new StringBuilder();
            csv.append("Title,Content\n");
            for (String[] row : rows) {
                csv.append(row[0]).append(",").append(row[1]).append("\n");
            }
            return csv.toString().getBytes();
        }

        @Override
        public String getContentType() {
            return "text/csv";
        }
    }

    private static class CSVReportHeader implements ReportHeader {
        private String title;

        public CSVReportHeader(String title) {
            this.title = title;
        }

        @Override
        public void setTitle(String title) {
            this.title = title;
        }

        @Override
        public String render() {
            return "# " + (title != null ? title : "Report");
        }
    }

    private static class CSVReportFooter implements ReportFooter {
        private int rowCount;

        public CSVReportFooter(int rowCount) {
            this.rowCount = rowCount;
        }

        @Override
        public void setPageNumber(int n) {
            this.rowCount = n;
        }

        @Override
        public String render() {
            return "# Total rows: " + rowCount;
        }
    }

    private static class CSVChartComponent implements ChartComponent {
        private double[] data;

        public CSVChartComponent(double[] data) {
            this.data = data;
        }

        @Override
        public void setData(double[] values) {
            this.data = values;
        }

        @Override
        public String render() {
            if (data == null || data.length == 0) {
                return "chart,data";
            }
            StringBuilder csv = new StringBuilder("chart,value\n");
            for (int i = 0; i < data.length; i++) {
                csv.append(i).append(",").append(data[i]).append("\n");
            }
            return csv.toString();
        }
    }
}
