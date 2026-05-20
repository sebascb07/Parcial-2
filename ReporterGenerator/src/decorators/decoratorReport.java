package decorators;

import reportes.Report;

public abstract class decoratorReport implements Report {

    protected Report report;

    public decoratorReport(Report report) {
        this.report = report;
    }
}