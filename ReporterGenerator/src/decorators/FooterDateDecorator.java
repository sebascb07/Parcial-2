package decorators;

import java.time.LocalDate;

import reportes.Report;

public class FooterDateDecorator extends decoratorReport {

    public FooterDateDecorator(Report report) {
        super(report);
    }

    @Override
    public String generateContent() {
    		return report.generateContent() + "\nFecha: " + LocalDate.now();
    }
}