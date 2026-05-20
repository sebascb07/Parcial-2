package decorators;

import reportes.Report;

public class WatermarkDecorator extends decoratorReport {

    public WatermarkDecorator(Report report) {
        super(report);
    }

    @Override
    public String generateContent() {
        return report.generateContent() + "\nMarca de agua";
    }
}