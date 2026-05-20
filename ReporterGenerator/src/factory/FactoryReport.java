package factory;

import reportes.Report;
import reportes.ReportExcel;
import reportes.ReportHTML;
import reportes.ReportPdf;

public class FactoryReport {

    public static Report createReport(String tipo) {

        if (tipo.equalsIgnoreCase("pdf")) {
            return new ReportPdf();
        }

        if (tipo.equalsIgnoreCase("excel")) {
            return new ReportExcel();
        }

        if (tipo.equalsIgnoreCase("html")) {
            return new ReportHTML();
        }

        return null;
    }
}
