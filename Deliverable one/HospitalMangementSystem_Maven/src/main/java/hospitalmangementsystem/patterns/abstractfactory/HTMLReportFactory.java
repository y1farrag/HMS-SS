package hospitalmangementsystem.patterns.abstractfactory;

/**
 * Concrete Factory: HTML Report Family.
 * Creates HTML-compatible report components.
 */
public class HTMLReportFactory implements ReportFactory {
    @Override
    public ReportDocument createReportDocument() {
        return new HTMLReportDocument();
    }

    @Override
    public ReportHeader createReportHeader(String title) {
        return new HTMLReportHeader(title);
    }

    @Override
    public ReportFooter createReportFooter(int pageNum) {
        return new HTMLReportFooter(pageNum);
    }

    @Override
    public ChartComponent createChart(double[] data) {
        return new HTMLChartComponent(data);
    }

    // ===== HTML Product Family implementations =====

    private static class HTMLReportDocument implements ReportDocument {
        private final StringBuilder html = new StringBuilder();

        public HTMLReportDocument() {
            html.append("<!DOCTYPE html>\n<html>\n<body>\n");
        }

        @Override
        public void addSection(String title, String content) {
            html.append("<section>\n");
            html.append("  <h2>").append(title).append("</h2>\n");
            html.append("  <p>").append(content).append("</p>\n");
            html.append("</section>\n");
        }

        @Override
        public byte[] generate() {
            html.append("</body>\n</html>");
            return html.toString().getBytes();
        }

        @Override
        public String getContentType() {
            return "text/html";
        }
    }

    private static class HTMLReportHeader implements ReportHeader {
        private String title;

        public HTMLReportHeader(String title) {
            this.title = title;
        }

        @Override
        public void setTitle(String title) {
            this.title = title;
        }

        @Override
        public String render() {
            return "<header><h1>" + (title != null ? title : "Report") + "</h1></header>";
        }
    }

    private static class HTMLReportFooter implements ReportFooter {
        private int pageNumber;

        public HTMLReportFooter(int pageNumber) {
            this.pageNumber = pageNumber;
        }

        @Override
        public void setPageNumber(int n) {
            this.pageNumber = n;
        }

        @Override
        public String render() {
            return "<footer><p>Page " + pageNumber + "</p></footer>";
        }
    }

    private static class HTMLChartComponent implements ChartComponent {
        private double[] data;

        public HTMLChartComponent(double[] data) {
            this.data = data;
        }

        @Override
        public void setData(double[] values) {
            this.data = values;
        }

        @Override
        public String render() {
            if (data == null || data.length == 0) {
                return "<div class=\"chart\">No data available</div>";
            }
            StringBuilder html = new StringBuilder("<div class=\"chart\">\n");
            html.append("  <table>\n    <tr><th>Index</th><th>Value</th></tr>\n");
            for (int i = 0; i < data.length; i++) {
                html.append("    <tr><td>").append(i).append("</td><td>").append(data[i]).append("</td></tr>\n");
            }
            html.append("  </table>\n</div>");
            return html.toString();
        }
    }
}
