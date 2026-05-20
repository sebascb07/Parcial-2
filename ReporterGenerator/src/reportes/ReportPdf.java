package reportes;

public class ReportPdf implements Report{
	@Override
    public String generateContent() {
        return "Reporte en PDF";
    }

}
