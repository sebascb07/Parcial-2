package decorators;

import reportes.Report;

public class HeaderDecorator extends decoratorReport {

    public HeaderDecorator(Report report) {
        super(report);
    }

    @Override
    public String generateContent() {
        return "Encabezado\n" + report.generateContent();
    }
}